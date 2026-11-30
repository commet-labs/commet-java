package co.commet.params;

import co.commet.models.SubscriptionStatus;

public final class ListSubscriptionsParams {

    private final String cursor;
    private final Long limit;
    private final String customerId;
    private final SubscriptionStatus status;
    private final String planVersionId;

    private ListSubscriptionsParams(Builder builder) {
        this.cursor = builder.cursor;
        this.limit = builder.limit;
        this.customerId = builder.customerId;
        this.status = builder.status;
        this.planVersionId = builder.planVersionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getCursor() { return cursor; }
    public Long getLimit() { return limit; }
    public String getCustomerId() { return customerId; }
    public SubscriptionStatus getStatus() { return status; }
    public String getPlanVersionId() { return planVersionId; }

    public static final class Builder {

        private String cursor;
        private Long limit;
        private String customerId;
        private SubscriptionStatus status;
        private String planVersionId;

        private Builder() {
        }

        public Builder cursor(String cursor) {
            this.cursor = cursor;
            return this;
        }

        public Builder limit(Long limit) {
            this.limit = limit;
            return this;
        }

        public Builder customerId(String customerId) {
            this.customerId = customerId;
            return this;
        }

        public Builder status(SubscriptionStatus status) {
            this.status = status;
            return this;
        }

        public Builder planVersionId(String planVersionId) {
            this.planVersionId = planVersionId;
            return this;
        }

        public ListSubscriptionsParams build() {
            return new ListSubscriptionsParams(this);
        }
    }
}
