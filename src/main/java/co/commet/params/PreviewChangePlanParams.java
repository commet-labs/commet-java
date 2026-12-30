package co.commet.params;

public final class PreviewChangePlanParams {

    private final String billingInterval;
    private final String offerId;
    private final String promoCode;
    private final Long customTrialDays;
    private final String effective;
    private final String planId;
    private final String planCode;
    private final String planVersionId;
    private final String idempotencyKey;

    private PreviewChangePlanParams(Builder builder) {
        this.billingInterval = builder.billingInterval;
        this.offerId = builder.offerId;
        this.promoCode = builder.promoCode;
        this.customTrialDays = builder.customTrialDays;
        this.effective = builder.effective;
        this.planId = builder.planId;
        this.planCode = builder.planCode;
        this.planVersionId = builder.planVersionId;
        this.idempotencyKey = builder.idempotencyKey;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getBillingInterval() { return billingInterval; }
    public String getOfferId() { return offerId; }
    public String getPromoCode() { return promoCode; }
    public Long getCustomTrialDays() { return customTrialDays; }
    public String getEffective() { return effective; }
    public String getPlanId() { return planId; }
    public String getPlanCode() { return planCode; }
    public String getPlanVersionId() { return planVersionId; }
    public String getIdempotencyKey() { return idempotencyKey; }

    public static final class Builder {

        private String billingInterval;
        private String offerId;
        private String promoCode;
        private Long customTrialDays;
        private String effective;
        private String planId;
        private String planCode;
        private String planVersionId;
        private String idempotencyKey;

        private Builder() {
        }

        public Builder billingInterval(String billingInterval) {
            this.billingInterval = billingInterval;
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

        public Builder planId(String planId) {
            this.planId = planId;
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

        public PreviewChangePlanParams build() {
            return new PreviewChangePlanParams(this);
        }
    }
}
