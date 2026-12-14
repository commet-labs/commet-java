package co.commet.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum WebhookEventType {
    SUBSCRIPTION_CREATED("subscription.created"),
    SUBSCRIPTION_ACTIVATED("subscription.activated"),
    SUBSCRIPTION_REACTIVATED("subscription.reactivated"),
    SUBSCRIPTION_PAUSE_SCHEDULED("subscription.pause_scheduled"),
    SUBSCRIPTION_PAUSE_UPDATED("subscription.pause_updated"),
    SUBSCRIPTION_PAUSE_REVOKED("subscription.pause_revoked"),
    SUBSCRIPTION_PAUSED("subscription.paused"),
    SUBSCRIPTION_RESUMED("subscription.resumed"),
    SUBSCRIPTION_RESUME_FAILED("subscription.resume_failed"),
    SUBSCRIPTION_CANCELED("subscription.canceled"),
    SUBSCRIPTION_UPDATED("subscription.updated"),
    SUBSCRIPTION_PLAN_CHANGED("subscription.plan_changed"),
    SUBSCRIPTION_CANCELLATION_SCHEDULED("subscription.cancellation_scheduled"),
    SUBSCRIPTION_CANCELLATION_REVOKED("subscription.cancellation_revoked"),
    SUBSCRIPTION_PLAN_CHANGE_SCHEDULED("subscription.plan_change_scheduled"),
    SUBSCRIPTION_PLAN_CHANGE_REVOKED("subscription.plan_change_revoked"),
    SUBSCRIPTION_VERSION_CHANGED("subscription.version_changed"),
    SUBSCRIPTION_VERSION_CHANGE_CANCELED("subscription.version_change_canceled"),
    SUBSCRIPTION_PAST_DUE("subscription.past_due"),
    TRIAL_STARTED("trial.started"),
    TRIAL_CONVERTED("trial.converted"),
    TRIAL_EXPIRED("trial.expired"),
    TRIAL_WILL_END("trial.will_end"),
    TRIAL_CHECKOUT_READY("trial.checkout_ready"),
    CHECKOUT_READY("checkout.ready"),
    PAYMENT_RECEIVED("payment.received"),
    PAYMENT_FAILED("payment.failed"),
    PAYMENT_RECOVERED("payment.recovered"),
    PAYMENT_RETRY_FAILED("payment.retry_failed"),
    PAYMENT_REFUNDED("payment.refunded"),
    PAYMENT_DISPUTED("payment.disputed"),
    PAYMENT_DISPUTE_RESOLVED("payment.dispute_resolved"),
    PAYMENT_LINK_CREATED("payment_link.created"),
    PAYMENT_LINK_COMPLETED("payment_link.completed"),
    PAYMENT_LINK_FAILED("payment_link.failed"),
    PAYMENT_LINK_CANCELED("payment_link.canceled"),
    INVOICE_CREATED("invoice.created"),
    INVOICE_VOIDED("invoice.voided"),
    INVOICE_OVERDUE("invoice.overdue"),
    INVOICE_UPCOMING("invoice.upcoming"),
    PAYMENT_METHOD_ATTACHED("payment_method.attached"),
    PAYMENT_METHOD_UPDATED("payment_method.updated"),
    PAYMENT_METHOD_DETACHED("payment_method.detached"),
    CUSTOMER_CREATED("customer.created"),
    CUSTOMER_UPDATED("customer.updated"),
    CUSTOMER_STATE_CHANGED("customer.state_changed"),
    PLAN_GRANT_CREATED("plan_grant.created"),
    PLAN_GRANT_UPDATED("plan_grant.updated"),
    PLAN_GRANT_EXPIRED("plan_grant.expired"),
    PLAN_GRANT_REVOKED("plan_grant.revoked"),
    CREDITS_GRANTED("credits.granted"),
    CREDITS_PURCHASED("credits.purchased"),
    CREDITS_LOW("credits.low"),
    CREDITS_DEPLETED("credits.depleted"),
    CREDITS_EXPIRED("credits.expired"),
    CREDITS_PURCHASE_EXPIRED("credits.purchase_expired"),
    BALANCE_GRANTED("balance.granted"),
    BALANCE_TOPPED_UP("balance.topped_up"),
    BALANCE_LOW("balance.low"),
    BALANCE_DEPLETED("balance.depleted"),
    BALANCE_EXPIRED("balance.expired"),
    BALANCE_PURCHASE_EXPIRED("balance.purchase_expired"),
    QUOTA_THRESHOLD_REACHED("quota.threshold_reached"),
    QUOTA_EXCEEDED("quota.exceeded"),
    SEATS_UPDATED("seats.updated"),
    SEATS_LIMIT_REACHED("seats.limit_reached"),
    ADDON_ACTIVATED("addon.activated"),
    ADDON_DEACTIVATED("addon.deactivated"),
    USAGE_RECORDED("usage.recorded"),
    PAYOUT_AVAILABLE("payout.available"),
    PAYOUT_CREATED("payout.created"),
    PAYOUT_PAID("payout.paid"),
    PAYOUT_FAILED("payout.failed"),
    /** A value added to the API after this SDK version. Read it from the model's matching AsString accessor. */
    UNKNOWN_TO_SDK_VERSION(null);

    private final String value;

    WebhookEventType(String value) { this.value = value; }

    @JsonValue
    public String getValue() { return value; }

    @JsonCreator
    public static WebhookEventType fromValue(String value) {
        if (value == null) return null;
        for (WebhookEventType type : values()) {
            if (value.equals(type.value)) return type;
        }
        return UNKNOWN_TO_SDK_VERSION;
    }
}
