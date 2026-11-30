package co.commet.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record SubscriptionPlanChangedData(
        @JsonProperty("subscriptionId") String subscriptionId,
        @JsonProperty("customerId") String customerId,
        @JsonProperty("previousPlan") WebhookPlanRef previousPlan,
        @JsonProperty("currentPlan") WebhookPlanRef currentPlan,
        @JsonProperty("billingInterval") String billingInterval,
        @JsonProperty("credit") double credit,
        @JsonProperty("charge") double charge,
        @JsonProperty("totalCharged") double totalCharged,
        @JsonProperty("cancelReason") String cancelReason
) {}
