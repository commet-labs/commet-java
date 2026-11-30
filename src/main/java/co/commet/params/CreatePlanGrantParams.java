package co.commet.params;

public final class CreatePlanGrantParams {

    private final String duration;
    private final String subscriptionId;
    private final String planId;
    private final String reason;
    private final Long durationCycles;
    private final String expiresAt;
    private final String idempotencyKey;

    private CreatePlanGrantParams(Builder builder) {
        this.duration = builder.duration;
        this.subscriptionId = builder.subscriptionId;
        this.planId = builder.planId;
        this.reason = builder.reason;
        this.durationCycles = builder.durationCycles;
        this.expiresAt = builder.expiresAt;
        this.idempotencyKey = builder.idempotencyKey;
    }

    public static Builder builder(String duration, String subscriptionId, String planId, String reason) {
        return new Builder(duration, subscriptionId, planId, reason);
    }

    public String getDuration() { return duration; }
    public String getSubscriptionId() { return subscriptionId; }
    public String getPlanId() { return planId; }
    public String getReason() { return reason; }
    public Long getDurationCycles() { return durationCycles; }
    public String getExpiresAt() { return expiresAt; }
    public String getIdempotencyKey() { return idempotencyKey; }

    public static final class Builder {

        private final String duration;
        private final String subscriptionId;
        private final String planId;
        private final String reason;
        private Long durationCycles;
        private String expiresAt;
        private String idempotencyKey;

        private Builder(String duration, String subscriptionId, String planId, String reason) {
            this.duration = duration;
            this.subscriptionId = subscriptionId;
            this.planId = planId;
            this.reason = reason;
        }

        public Builder durationCycles(Long durationCycles) {
            this.durationCycles = durationCycles;
            return this;
        }

        public Builder expiresAt(String expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }

        public Builder idempotencyKey(String idempotencyKey) {
            this.idempotencyKey = idempotencyKey;
            return this;
        }

        public CreatePlanGrantParams build() {
            return new CreatePlanGrantParams(this);
        }
    }
}
