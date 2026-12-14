package co.commet.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Plan(
        @JsonProperty("id") String id,
        @JsonProperty("name") String name,
        @JsonProperty("code") String code,
        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonProperty("description") String description,
        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonProperty("consumption_model") String consumptionModelAsString,
        @JsonProperty("is_public") boolean isPublic,
        @JsonProperty("is_default") boolean isDefault,
        @JsonProperty("is_free") boolean isFree,
        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonProperty("block_on_exhaustion") Boolean blockOnExhaustion,
        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonProperty("unused_plan_credits") PlanUnusedPlanCredits unusedPlanCredits,
        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonProperty("unlimited_plan_credits") Boolean unlimitedPlanCredits,
        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonProperty("plan_credit_limit") PlanPlanCreditLimit planCreditLimit,
        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonProperty("unused_plan_balance") PlanUnusedPlanBalance unusedPlanBalance,
        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonProperty("unlimited_plan_balance") Boolean unlimitedPlanBalance,
        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonProperty("plan_balance_limit") PlanPlanBalanceLimit planBalanceLimit,
        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonProperty("purchase_expiry") PlanPurchaseExpiry purchaseExpiry,
        @JsonProperty("sort_order") long sortOrder,
        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonProperty("plan_group_id") String planGroupId,
        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonProperty("metadata") Map<String, Object> metadata,
        @JsonProperty("created_at") String createdAt,
        @JsonProperty("updated_at") String updatedAt,
        @JsonProperty("features") List<PlanFeaturesItem> features,
        @JsonProperty("prices") List<PlanPricesItem> prices,
        @JsonProperty("exchange_rates") List<PlanExchangeRatesItem> exchangeRates,
        @JsonProperty("countries") List<PlanCountriesItem> countries,
        @JsonProperty("object") String object,
        @JsonProperty("livemode") boolean livemode
) {

    public ConsumptionModel consumptionModel() {
        return ConsumptionModel.fromValue(consumptionModelAsString);
    }
}
