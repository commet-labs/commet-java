package co.commet.params;

public final class ExtendSubscriptionTrialParams {

    private final String trialEndsAt;
    private final String idempotencyKey;

    private ExtendSubscriptionTrialParams(Builder builder) {
        this.trialEndsAt = builder.trialEndsAt;
        this.idempotencyKey = builder.idempotencyKey;
    }

    public static Builder builder(String trialEndsAt) {
        return new Builder(trialEndsAt);
    }

    public String getTrialEndsAt() { return trialEndsAt; }
    public String getIdempotencyKey() { return idempotencyKey; }

    public static final class Builder {

        private final String trialEndsAt;
        private String idempotencyKey;

        private Builder(String trialEndsAt) {
            this.trialEndsAt = trialEndsAt;
        }

        public Builder idempotencyKey(String idempotencyKey) {
            this.idempotencyKey = idempotencyKey;
            return this;
        }

        public ExtendSubscriptionTrialParams build() {
            return new ExtendSubscriptionTrialParams(this);
        }
    }
}
