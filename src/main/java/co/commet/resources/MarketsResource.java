package co.commet.resources;

import co.commet.ApiResponse;
import co.commet.CommetHttpClient;
import co.commet.models.Market;
import co.commet.models.MarketsListResult;
import co.commet.params.CreateMarketParams;
import co.commet.params.UpdateMarketParams;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.Map;

import static co.commet.CommetHttpClient.buildBody;

public class MarketsResource {

    private final CommetHttpClient http;

    public MarketsResource(CommetHttpClient http) {
        this.http = http;
    }

    /**
     * Deprecated. Markets are no longer available. Always returns 404.
     * @deprecated
     */
    @Deprecated
    public Market get(String id) {
        return http.get("/markets/" + id, new TypeReference<Market>() {}).getData();
    }

    /**
     * Deprecated. Markets are no longer available. Always returns 410 without changing anything.
     * @deprecated
     */
    @Deprecated
    public Void update(String id, UpdateMarketParams params) {
        return http.patch("/markets/" + id, Map.of(), params.getIdempotencyKey(), new TypeReference<Void>() {}).getData();
    }

    /**
     * Deprecated. Markets are no longer available. Always returns 410 without changing anything.
     * @deprecated
     */
    @Deprecated
    public Void delete(String id) {
        return http.delete("/markets/" + id, null, new TypeReference<Void>() {}).getData();
    }

    /**
     * Deprecated. Markets are no longer available. Always returns an empty list.
     * @deprecated
     */
    @Deprecated
    public MarketsListResult list() {
        return http.get("/markets", new TypeReference<MarketsListResult>() {}).getData();
    }

    /**
     * Deprecated. Markets are no longer available. Always returns 410 without changing anything.
     * @deprecated
     */
    @Deprecated
    public Void create(CreateMarketParams params) {
        return http.post("/markets", null, params.getIdempotencyKey(), new TypeReference<Void>() {}).getData();
    }
}
