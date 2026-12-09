package co.commet.resources;

import co.commet.Commet;
import co.commet.CommetApiException;
import co.commet.CommetException;
import co.commet.models.FeatureAccess;
import co.commet.models.FeatureAccessFallback;
import co.commet.models.FeatureAccessVariant1;
import co.commet.models.UsageCheck;
import co.commet.models.UsageCheckFallback;
import co.commet.params.CheckUsageAvailabilityParams;
import co.commet.params.GetFeatureAccessParams;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import okhttp3.mockwebserver.SocketPolicy;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

class AccessCheckFallbackTest {

    private MockWebServer server;

    @BeforeEach
    void setUp() throws IOException {
        server = new MockWebServer();
        server.start();
    }

    @AfterEach
    void tearDown() throws IOException {
        server.shutdown();
    }

    private Commet clientAt(String baseUrl, int retries) {
        return Commet.builder()
                .apiKey("ck_test_123")
                .baseUrl(baseUrl)
                .retries(retries)
                .timeout(Duration.ofMillis(500))
                .telemetry(false)
                .build();
    }

    private Commet clientWithoutRetries() {
        return clientAt(server.url("/").toString(), 0);
    }

    private static MockResponse jsonResponse(int status, String body) {
        return new MockResponse()
                .setResponseCode(status)
                .setHeader("Content-Type", "application/json")
                .setBody(body);
    }

    @Test
    void usageCheckGrantsAccessWithTheDefaultQuantityOnA5xx() {
        server.enqueue(jsonResponse(503,
                "{\"error\":{\"type\":\"internal_error\",\"code\":\"service_unavailable\"}}"));

        try (Commet commet = clientWithoutRetries()) {
            UsageCheck check = commet.usage().check(
                    CheckUsageAvailabilityParams.builder("cus_1", "api_calls").build());

            assertEquals(new UsageCheckFallback(true, true, "api_calls", 1L), check);
        }
    }

    @Test
    void usageCheckKeepsTheQuantitySentWhenTheNetworkFails() throws IOException {
        String unreachableBaseUrl = server.url("/").toString();
        server.shutdown();

        try (Commet commet = clientAt(unreachableBaseUrl, 0)) {
            UsageCheck check = commet.usage().check(
                    CheckUsageAvailabilityParams.builder("cus_1", "api_calls").quantity(5L).build());

            assertEquals(new UsageCheckFallback(true, true, "api_calls", 5L), check);
        }
    }

    @Test
    void featureAccessGetGrantsAccessOnATimeoutAndOnA5xxWithoutJson() {
        server.enqueue(new MockResponse().setSocketPolicy(SocketPolicy.NO_RESPONSE));
        server.enqueue(new MockResponse().setResponseCode(502).setBody("<html>Bad gateway</html>"));

        try (Commet commet = clientWithoutRetries()) {
            GetFeatureAccessParams params = GetFeatureAccessParams.builder("cus_1").build();

            FeatureAccess afterTimeout = commet.featureAccess().get("seats", params);
            FeatureAccess afterBadGateway = commet.featureAccess().get("seats", params);

            FeatureAccessFallback expected = new FeatureAccessFallback(true, true, "seats");
            assertEquals(expected, afterTimeout);
            assertEquals(expected, afterBadGateway);
        }
    }

    @Test
    void retriesBeforeAnsweringWithTheFallback() {
        server.enqueue(jsonResponse(503, "{\"error\":{\"code\":\"service_unavailable\"}}"));
        server.enqueue(jsonResponse(503, "{\"error\":{\"code\":\"service_unavailable\"}}"));

        try (Commet commet = clientAt(server.url("/").toString(), 1)) {
            UsageCheck check = commet.usage().check(
                    CheckUsageAvailabilityParams.builder("cus_1", "api_calls").build());

            assertInstanceOf(UsageCheckFallback.class, check);
            assertEquals(2, server.getRequestCount());
        }
    }

    @Test
    void throwsOnA4xxWhichIsAnAnswer() {
        server.enqueue(jsonResponse(404,
                "{\"error\":{\"type\":\"invalid_request_error\",\"code\":\"not_found\"}}"));

        try (Commet commet = clientWithoutRetries()) {
            CommetApiException exception = assertThrows(CommetApiException.class,
                    () -> commet.featureAccess().get("seats",
                            GetFeatureAccessParams.builder("cus_missing").build()));

            assertEquals(404, exception.getStatusCode());
        }
    }

    @Test
    void throwsWhenTheCallingThreadIsInterrupted() {
        server.enqueue(jsonResponse(503, "{\"error\":{\"code\":\"service_unavailable\"}}"));

        try (Commet commet = clientWithoutRetries()) {
            Thread.currentThread().interrupt();

            assertThrows(CommetException.class,
                    () -> commet.usage().check(
                            CheckUsageAvailabilityParams.builder("cus_1", "api_calls").build()));
        } finally {
            Thread.interrupted();
        }
    }

    @Test
    void returnsTheApiAnswerWhenCommetAnswers() {
        server.enqueue(jsonResponse(200,
                "{\"object\":\"feature_access\",\"code\":\"dark_mode\",\"allowed\":false,\"type\":\"boolean\"}"));

        try (Commet commet = clientWithoutRetries()) {
            FeatureAccess access = commet.featureAccess().get("dark_mode",
                    GetFeatureAccessParams.builder("cus_1").build());

            FeatureAccessVariant1 answer = assertInstanceOf(FeatureAccessVariant1.class, access);
            assertEquals("dark_mode", answer.code());
            assertFalse(answer.allowed());
        }
    }
}
