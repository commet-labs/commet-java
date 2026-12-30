package co.commet.params;

public final class ChangePlanParams {

    private final String newBillingInterval;
    private final String successUrl;
    private final String offerId;
    private final String promoCode;
    private final Long customTrialDays;
    private final String effective;
    private final String newPlanId;
    private final String planCode;
    private final String planVersionId;
    private final String idempotencyKey;

    private ChangePlanParams(Builder builder) {
        this.newBillingInterval = builder.newBillingInterval;
        this.successUrl = builder.successUrl;
        this.offerId = builder.offerId;
        this.promoCode = builder.promoCode;
        this.customTrialDays = builder.customTrialDays;
        this.effective = builder.effective;
        this.newPlanId = builder.newPlanId;
        this.planCode = builder.planCode;
        this.planVersionId = builder.planVersionId;
        this.idempotencyKey = builder.idempotencyKey;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getNewBillingInterval() { return newBillingInterval; }
    public String getSuccessUrl() { return successUrl; }
    public String getOfferId() { return offerId; }
    public String getPromoCode() { return promoCode; }
    public Long getCustomTrialDays() { return customTrialDays; }
    public String getEffective() { return effective; }
    public String getNewPlanId() { return newPlanId; }
    public String getPlanCode() { return planCode; }
    public String getPlanVersionId() { return planVersionId; }
    public String getIdempotencyKey() { return idempotencyKey; }

    public static final class Builder {

        private String newBillingInterval;
        private String successUrl;
        private String offerId;
        private String promoCode;
        private Long customTrialDays;
        private String effective;
        private String newPlanId;
        private String planCode;
        private String planVersionId;
        private String idempotencyKey;

        private Builder() {
        }

        public Builder newBillingInterval(String newBillingInterval) {
            this.newBillingInterval = newBillingInterval;
            return this;
        }

        public Builder successUrl(String successUrl) {
            this.successUrl = successUrl;
            return this;
        }

        public Builder offerId(String offerId) {
            this.offerId = offerId;
            return this;
        }

        public Builder promoCode(String promoCode) {
            this.promoCode = promoCode;
            return this;
        }

        public Builder customTrialDays(Long customTrialDays) {
            this.customTrialDays = customTrialDays;
            return this;
        }

        public Builder effective(String effective) {
            this.effective = effective;
            return this;
        }

        public Builder newPlanId(String newPlanId) {
            this.newPlanId = newPlanId;
            return this;
        }

        public Builder planCode(String planCode) {
            this.planCode = planCode;
            return this;
        }

        public Builder planVersionId(String planVersionId) {
            this.planVersionId = planVersionId;
            return this;
        }

        public Builder idempotencyKey(String idempotencyKey) {
            this.idempotencyKey = idempotencyKey;
            return this;
        }

        public ChangePlanParams build() {
            return new ChangePlanParams(this);
        }
    }
}
