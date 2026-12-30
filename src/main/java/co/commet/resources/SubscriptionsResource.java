package co.commet.resources;

import co.commet.ApiResponse;
import co.commet.CommetHttpClient;
import co.commet.models.BalanceAdjustment;
import co.commet.models.BalanceTopup;
import co.commet.models.CreatedSubscription;
import co.commet.models.CreditGrant;
import co.commet.models.DeletedSubscriptionAddon;
import co.commet.models.PaymentMethodUpdateCheckout;
import co.commet.models.PlanChange;
import co.commet.models.PrepaidPeriodsCheckout;
import co.commet.models.PreviewChange;
import co.commet.models.ReactivatedSubscription;
import co.commet.models.RecoveryLink;
import co.commet.models.Subscription;
import co.commet.models.SubscriptionAddon;
import co.commet.models.SubscriptionAutoTopUp;
import co.commet.models.SubscriptionResume;
import co.commet.models.SubscriptionsListResult;
import co.commet.params.ActivateAddonParams;
import co.commet.params.AdjustBalanceParams;
import co.commet.params.ApplySubscriptionOfferParams;
import co.commet.params.CancelSubscriptionParams;
import co.commet.params.ChangePlanParams;
import co.commet.params.ChangeSubscriptionVersionParams;
import co.commet.params.CreatePrepaidPeriodsCheckoutParams;
import co.commet.params.CreateSubscriptionParams;
import co.commet.params.CreateSubscriptionRecoveryLinkParams;
import co.commet.params.ExtendSubscriptionTrialParams;
import co.commet.params.GetActiveSubscriptionParams;
import co.commet.params.ListSubscriptionsParams;
import co.commet.params.PauseSubscriptionParams;
import co.commet.params.PreviewChangePlanParams;
import co.commet.params.PurchaseCreditsParams;
import co.commet.params.ReactivateSubscriptionParams;
import co.commet.params.ResumeSubscriptionParams;
import co.commet.params.TopupBalanceParams;
import co.commet.params.UncancelSubscriptionParams;
import co.commet.params.UpdatePaymentMethodParams;
import co.commet.params.UpdateSubscriptionAutoTopUpParams;
import co.commet.params.UpdateSubscriptionPauseParams;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.Map;

import static co.commet.CommetHttpClient.buildBody;

public class SubscriptionsResource {

    private final CommetHttpClient http;

    public SubscriptionsResource(CommetHttpClient http) {
        this.http = http;
    }

    /**
     * Deactivate an add-on from a subscription.
     */
    public DeletedSubscriptionAddon deactivateAddon(String id, String addonId) {
        return http.delete("/subscriptions/" + id + "/addons/" + addonId, null, new TypeReference<DeletedSubscriptionAddon>() {}).getData();
    }

    /**
     * Activate an add-on on a subscription. Creates the activation invoice and charges a prorated amount for the current billing period; the add-on is active once the payment is confirmed. During a trial, a prorated amount below the currency's minimum charge is not charged: with a saved payment method the add-on is active at once, and the first charge after the trial bills it in full. Send successUrl to receive, when there is no saved payment method or it is declined, a checkout that charges the activation and saves the method. Rejected with 409 subscription_not_active when the subscription is not active or trialing, before anything is charged, and with 409 while the add-on is active or an activation of it is still processing. An add-on that the subscription's plan version does not sell is rejected with addon_unavailable.
     */
    public SubscriptionAddon activateAddon(String id, ActivateAddonParams params) {
        return http.post("/subscriptions/" + id + "/addons", buildBody(
                "addon_id", params.getAddonId(),
                "success_url", params.getSuccessUrl()
        ), params.getIdempotencyKey(), new TypeReference<SubscriptionAddon>() {}).getData();
    }

    /**
     * Read whether the subscription tops up automatically with its saved payment method when its available credits or balance reach a threshold, with the top-ups used this period and the last failure.
     */
    public SubscriptionAutoTopUp getAutoTopUp(String id) {
        return http.get("/subscriptions/" + id + "/auto-top-up", new TypeReference<SubscriptionAutoTopUp>() {}).getData();
    }

    /**
     * Turn automatic top-ups on or off and set the threshold, the size of each top-up and the maximum top-ups per period. Send only the fields that change. On a credits plan each top-up buys `quantity` credits; on a balance plan it adds `amount` in minor units of the subscription currency. Each top-up is charged at the plan's volume price its size reaches, plus tax, and `threshold` is in the same minor units. Enabling requires a plan that sells credits or has balance top-ups on. The size must be at least the plan's minimum when auto top-up is enabled or when the size changes, so turning it off keeps working after the minimum rises. Saving it enabled resumes a paused auto top-up.
     */
    public SubscriptionAutoTopUp updateAutoTopUp(String id, UpdateSubscriptionAutoTopUpParams params) {
        return http.patch("/subscriptions/" + id + "/auto-top-up", buildBody(
                "enabled", params.getEnabled(),
                "threshold", params.getThreshold(),
                "quantity", params.getQuantity(),
                "amount", params.getAmount(),
                "max_per_period", params.getMaxPerPeriod()
        ), params.getIdempotencyKey(), new TypeReference<SubscriptionAutoTopUp>() {}).getData();
    }

    /**
     * Adjust a subscription's balance or credits by a signed amount. Positive adds, negative subtracts.
     */
    public BalanceAdjustment adjustBalance(String id, AdjustBalanceParams params) {
        return http.post("/subscriptions/" + id + "/balance/adjust", buildBody(
                "amount", params.getAmount(),
                "reason", params.getReason(),
                "type", params.getType()
        ), params.getIdempotencyKey(), new TypeReference<BalanceAdjustment>() {}).getData();
    }

    /**
     * Top up a balance subscription. Creates the top-up invoice and charges the customer's payment method for the amount, at the plan's volume price when the amount reaches one (the whole amount pays the highest volume price it reaches), plus tax. Once the payment is confirmed, adds the amount to the subscription's purchased balance (after paying back any overage owed on the plan balance), marks the invoice paid and emits `balance.topped_up`. Purchased balance is spent after the plan balance and is kept until the subscription ends. Send successUrl to receive, when there is no saved payment method or it is declined, a checkout that charges the top-up and saves the method. Rejected with 400 when the subscription is not on a balance plan, its plan has top-ups turned off, or the amount is below the effective minimum: the plan's minimum top-up in the subscription currency, raised to the currency's minimum charge.
     */
    public BalanceTopup topupBalance(String id, TopupBalanceParams params) {
        return http.post("/subscriptions/" + id + "/balance/topup", buildBody(
                "amount", params.getAmount(),
                "success_url", params.getSuccessUrl()
        ), params.getIdempotencyKey(), new TypeReference<BalanceTopup>() {}).getData();
    }

    /**
     * Cancel immediately or at period end and return the updated subscription. When the plan's group has a default free plan, a paid subscription moves to that plan instead of ending: now when `immediate` is true, otherwise at the end of the period or trial as a scheduled plan change that `POST /subscriptions/{id}/uncancel` undoes. An immediate cancellation also applies to a subscription already scheduled to end, and keeps the stored reason unless you send another. The move sends `subscription.plan_change_scheduled` and `subscription.plan_changed` with the `reason` as `cancelReason`, never `subscription.canceled`. Cancelling the default plan itself ends the subscription.
     */
    public Subscription cancel(String id, CancelSubscriptionParams params) {
        return http.post("/subscriptions/" + id + "/cancel", buildBody(
                "reason", params.getReason(),
                "immediate", params.getImmediate()
        ), params.getIdempotencyKey(), new TypeReference<Subscription>() {}).getData();
    }

    /**
     * Change plan or billing interval. effective chooses when a change between two paid plans applies, now or at the renewal, and allows any plan of your organization; without it the plans must be in the same plan group, whose order decides. An immediate change optionally applies an Offer by offerId or the Offer of a promoCode. Scheduled changes accept neither offerId nor promoCode. From a free plan, a promoCode opens the checkout with the code applied and counts its use when the checkout is paid; without offerId or promoCode, a destination price whose free trial requires no payment method starts that trial right away without checkout. During a trial without a payment method, an immediate change returns 409 no_payment_method; scheduled changes still apply. While a cancellation is scheduled every change returns 409 already_scheduled; uncancel the subscription first.
     */
    public PlanChange changePlan(String id, ChangePlanParams params) {
        return http.post("/subscriptions/" + id + "/change-plan", buildBody(
                "new_billing_interval", params.getNewBillingInterval(),
                "success_url", params.getSuccessUrl(),
                "offer_id", params.getOfferId(),
                "promo_code", params.getPromoCode(),
                "custom_trial_days", params.getCustomTrialDays(),
                "effective", params.getEffective(),
                "new_plan_id", params.getNewPlanId(),
                "plan_code", params.getPlanCode(),
                "plan_version_id", params.getPlanVersionId()
        ), params.getIdempotencyKey(), new TypeReference<PlanChange>() {}).getData();
    }

    /**
     * Move a subscription to a newer published version of its plan, now or at the end of the period, without proration; an older version is rejected with version_not_newer, and a subscription on a running experiment moves only to a later version of that experiment. The subscription keeps its currency and its price: a destination that does not sell its currency is rejected with missing_regional_price unless currency asks to charge it in USD from its renewal, and one that does not sell the price it pays with price_not_found. A free version moves only to a free version and a paid one only to a paid one (validation_error). A subscription whose usage does not fit the destination, or with an active add-on the destination does not sell, is not moved either, and the error says why. Each change is recorded as a move of this one subscription in the plan's moves. Repeating the same request changes nothing; a new one replaces the pending move.
     */
    public Subscription changeVersion(String id, ChangeSubscriptionVersionParams params) {
        return http.post("/subscriptions/" + id + "/change-version", buildBody(
                "plan_version_id", params.getPlanVersionId(),
                "effective", params.getEffective(),
                "currency", params.getCurrency()
        ), params.getIdempotencyKey(), new TypeReference<Subscription>() {}).getData();
    }

    /**
     * Purchase a whole credit quantity at the subscription plan's price per credit and minimum. A quantity that reaches one of the plan's volume prices pays the highest one it reaches on every credit. Creates the purchase invoice, charges the saved payment method and adds the purchased credits once the payment is confirmed. Send successUrl to receive, when there is no saved payment method or it is declined, a checkout that charges the purchase and saves the method.
     */
    public CreditGrant purchaseCredits(String id, PurchaseCreditsParams params) {
        return http.post("/subscriptions/" + id + "/credits", buildBody(
                "credit_pack_id", params.getCreditPackId(),
                "quantity", params.getQuantity(),
                "success_url", params.getSuccessUrl()
        ), params.getIdempotencyKey(), new TypeReference<CreditGrant>() {}).getData();
    }

    /**
     * Move the end of a running trial to a later date. Nothing is charged until the new date: the first charge, or the move to the default plan when no payment method is saved, happens at the new trialEndsAt. Credits, balance and included usage keep refilling every month of the trial (every week on weekly plans) until the day it ends. Fires trial.extended.
     */
    public Subscription extendTrial(String id, ExtendSubscriptionTrialParams params) {
        return http.post("/subscriptions/" + id + "/extend-trial", buildBody(
                "trial_ends_at", params.getTrialEndsAt()
        ), params.getIdempotencyKey(), new TypeReference<Subscription>() {}).getData();
    }

    /**
     * Apply a direct Offer to a subscription. On a pending checkout it quotes or replaces the checkout discount, which starts after the plan price trial when there is one, and the existing checkout URL remains unchanged. On an active subscription it applies the Offer immediately with its discount phases starting at the next billing cycle; the call is rejected while another applied Offer still has active or upcoming discount phases.
     */
    public Subscription applyOffer(String id, ApplySubscriptionOfferParams params) {
        return http.put("/subscriptions/" + id + "/offer", buildBody(
                "offer_id", params.getOfferId(),
                "expires_at", params.getExpiresAt()
        ), params.getIdempotencyKey(), new TypeReference<Subscription>() {}).getData();
    }

    /**
     * Remove the quoted direct Offer from a subscription's pending payment checkout. The existing checkout URL remains unchanged and returns to its undiscounted price.
     */
    public Subscription removeOffer(String id) {
        return http.delete("/subscriptions/" + id + "/offer", null, new TypeReference<Subscription>() {}).getData();
    }

    /**
     * Pause immediately or schedule a pause for the end of the current billing or trial period. Set durationDays to null for an indefinite pause.
     */
    public Subscription pause(String id, PauseSubscriptionParams params) {
        Map<String, Object> body = buildBody(
                "mode", params.getMode()
        );
        body.put("duration_days", params.getDurationDays());
        return http.post("/subscriptions/" + id + "/pause", body, params.getIdempotencyKey(), new TypeReference<Subscription>() {}).getData();
    }

    /**
     * Change the duration of a scheduled or active pause. Set durationDays to null to make it indefinite.
     */
    public Subscription updatePause(String id, UpdateSubscriptionPauseParams params) {
        Map<String, Object> body = buildBody(

        );
        body.put("duration_days", params.getDurationDays());
        return http.patch("/subscriptions/" + id + "/pause", body, params.getIdempotencyKey(), new TypeReference<Subscription>() {}).getData();
    }

    /**
     * Revoke a pause before it becomes effective. Active pauses must be resumed instead.
     */
    public Subscription revokePause(String id) {
        return http.delete("/subscriptions/" + id + "/pause", null, new TypeReference<Subscription>() {}).getData();
    }

    /**
     * Creates a hosted checkout to update the payment method of an active, trialing or past_due subscription. Pending-payment subscriptions must use their payment checkout.
     */
    public PaymentMethodUpdateCheckout updatePaymentMethod(String id, UpdatePaymentMethodParams params) {
        return http.post("/subscriptions/" + id + "/payment-method/update", buildBody(
                "success_url", params.getSuccessUrl()
        ), params.getIdempotencyKey(), new TypeReference<PaymentMethodUpdateCheckout>() {}).getData();
    }

    /**
     * Creates a hosted checkout to pay billing periods of a recurring subscription in advance with any payment method. On an active subscription the paid periods start after the last paid period and replace any open prepaid-periods checkout. On a pending-payment subscription the first payment covers the requested periods and replaces its pending checkout. The billing interval does not change.
     */
    public PrepaidPeriodsCheckout createPrepaidPeriodsCheckout(String id, CreatePrepaidPeriodsCheckoutParams params) {
        return http.post("/subscriptions/" + id + "/prepaid-periods", buildBody(
                "periods", params.getPeriods(),
                "offer_id", params.getOfferId(),
                "success_url", params.getSuccessUrl()
        ), params.getIdempotencyKey(), new TypeReference<PrepaidPeriodsCheckout>() {}).getData();
    }

    /**
     * Preview proration details for an immediate plan change without applying it. Free-to-paid changes are never scheduled and the change-plan endpoint returns hosted checkout for them, except a change without offerId or promoCode to a price whose free trial needs no payment method, for a customer who never had that plan: it starts the trial at once, so the preview reports nothing due today. A free-to-paid change with customTrialDays above 0 starts a trial too and also reports nothing due today. Between two paid plans, effective chooses: now previews the change whatever the plans and intervals are, and period_end is scheduled. Without it, interval direction takes precedence: a longer interval is immediate and a shorter interval is scheduled. When the interval is unchanged, a higher-sort-order plan is immediate and a lower-sort-order plan is scheduled. A paid-to-free change is always scheduled. Returns credit, charge, and net amount. Without effective, the target plan must belong to the same plan group as the current plan, otherwise a 400 with code `plans_not_in_same_group` is returned. A change between two free plans has nothing to prorate and returns a zero-amount estimate. Scheduled changes return a 400 with code `plan_change_scheduled`; apply those via the change-plan endpoint. While a cancellation is scheduled the preview returns 409 with code `already_scheduled`, as the change would; uncancel the subscription first. Pass offerId to quote the destination plan with an Offer, or promoCode to quote it with the Offer of a promo code validated with the checkout's rules.
     */
    public PreviewChange previewChange(String id, PreviewChangePlanParams params) {
        return http.post("/subscriptions/" + id + "/preview-change", buildBody(
                "billing_interval", params.getBillingInterval(),
                "offer_id", params.getOfferId(),
                "promo_code", params.getPromoCode(),
                "custom_trial_days", params.getCustomTrialDays(),
                "effective", params.getEffective(),
                "plan_id", params.getPlanId(),
                "plan_code", params.getPlanCode(),
                "plan_version_id", params.getPlanVersionId()
        ), params.getIdempotencyKey(), new TypeReference<PreviewChange>() {}).getData();
    }

    /**
     * Reactivates a subscription. A past_due subscription retries its outstanding renewal charge (recovering to active on success). A canceled subscription generates a fresh invoice, charges the saved card, and resets the billing period; when that invoice totals zero, for example under an Offer, it is marked paid without a charge and the subscription becomes active at once, still requiring a saved payment method. When the customer already has another open subscription, reactivating a canceled one is rejected with already_has_active_subscription and nothing is charged; a first payment left pending on another subscription is canceled instead, as creating a subscription does. On a successful charge the subscription becomes active; a declined charge returns an error with a recoveryUrl in the error details that can be sent to the customer to update their card. A past_due subscription without a payment method returns no_payment_method with the same recoveryUrl. A canceled subscription may apply an Offer by offerId; past-due recovery cannot.
     */
    public ReactivatedSubscription reactivate(String id, ReactivateSubscriptionParams params) {
        return http.post("/subscriptions/" + id + "/reactivate", buildBody(
                "offer_id", params.getOfferId()
        ), params.getIdempotencyKey(), new TypeReference<ReactivatedSubscription>() {}).getData();
    }

    /**
     * Generates a hosted, signed recovery link that lets the customer pay the outstanding renewal charge for a past_due subscription. Unlike reactivate, which charges server-to-server, this returns a link the merchant can deliver through their own email, SMS, or dashboard. The link carries a self-contained signed token and stays payable while the subscription is past_due and the renewal is unpaid. If dunning cancels the subscription, the same link still collects that renewal and paying it reactivates the subscription; if the customer already has another open subscription, the link charges nothing.
     */
    public RecoveryLink createRecoveryLink(String id, CreateSubscriptionRecoveryLinkParams params) {
        return http.post("/subscriptions/" + id + "/recovery-links", Map.of(), params.getIdempotencyKey(), new TypeReference<RecoveryLink>() {}).getData();
    }

    /**
     * Resume a paused subscription. Immediate pauses continue the preserved period without a charge. Period-end pauses charge a new period before access is restored.
     */
    public SubscriptionResume resume(String id, ResumeSubscriptionParams params) {
        return http.post("/subscriptions/" + id + "/resume", Map.of(), params.getIdempotencyKey(), new TypeReference<SubscriptionResume>() {}).getData();
    }

    /**
     * Get a subscription by its public ID, regardless of status (including pending_payment and past_due).
     */
    public Subscription get(String id) {
        return http.get("/subscriptions/" + id, new TypeReference<Subscription>() {}).getData();
    }

    /**
     * Revoke the plan or interval change scheduled for the end of the period, so the subscription stays on its current plan. Returns the updated subscription.
     */
    public Subscription revokeScheduledPlanChange(String id) {
        return http.delete("/subscriptions/" + id + "/scheduled-plan-change", null, new TypeReference<Subscription>() {}).getData();
    }

    /**
     * Cancel the move to another plan version pending for the next renewal, so the subscription stays on its version, and send subscription.version_change_canceled with reason canceled_by_merchant. A move made now has nothing pending to revoke. With nothing pending it changes nothing. Returns the subscription.
     */
    public Subscription revokeScheduledVersionChange(String id) {
        return http.delete("/subscriptions/" + id + "/scheduled-version-change", null, new TypeReference<Subscription>() {}).getData();
    }

    /**
     * Revert a scheduled cancellation and return the updated subscription. Only works before cancellation takes effect. When the cancellation scheduled a move to the group's default plan instead, it reverts that move: the subscription keeps its plan and renews normally.
     */
    public Subscription uncancel(String id, UncancelSubscriptionParams params) {
        return http.post("/subscriptions/" + id + "/uncancel", Map.of(), params.getIdempotencyKey(), new TypeReference<Subscription>() {}).getData();
    }

    /**
     * Get the active subscription for a customer. Returns null if none.
     */
    public Subscription getActive(GetActiveSubscriptionParams params) {
        return http.get("/subscriptions/active", buildBody(
                "customer_id", params.getCustomerId()
        ), new TypeReference<Subscription>() {}).getData();
    }

    /**
     * List subscriptions, newest first. Filter by customer ID, status or plan version. Send `limit` or `cursor` to receive them in pages and follow `nextCursor` while `hasMore` is true; without them the response holds every matching subscription, up to 80,000.
     */
    public SubscriptionsListResult list(ListSubscriptionsParams params) {
        return http.get("/subscriptions", buildBody(
                "cursor", params.getCursor(),
                "limit", params.getLimit(),
                "customer_id", params.getCustomerId(),
                "status", params.getStatus(),
                "plan_version_id", params.getPlanVersionId()
        ), new TypeReference<SubscriptionsListResult>() {}).getData();
    }

    /**
     * Create a subscription for a customer. Commet selects the default price when priceId is omitted. The subscription starts at the base USD price; country pricing is resolved from the buyer's request country when the checkout opens. Without an offer override, Commet applies the price's automatic introductory Offer. Pass offerId to apply an active compatible Offer directly, or cardPromotionId to preselect a card-eligible Promotional Offer for the initial checkout when card promotions are enabled for the organization. For the initial checkout, provider accepts either a processor name or an exact payment connection ID. When the price's free trial requires no payment method, the subscription starts trialing right away with no checkout (checkoutUrl null, hasPaymentMethod false); it cannot be combined with offerId, promoCode, cardPromotionId, provider or paymentMethodTypes, and an organization that cannot charge yet receives 403. When the customer already has a past_due subscription, the 409 error details carry its subscriptionId, its status and, while its renewal is unpaid, a recoveryUrl where the customer can pay it.
     */
    public CreatedSubscription create(CreateSubscriptionParams params) {
        return http.post("/subscriptions", buildBody(
                "customer_id", params.getCustomerId(),
                "billing_interval", params.getBillingInterval(),
                "price_id", params.getPriceId(),
                "initial_seats", params.getInitialSeats(),
                "provider", params.getProvider(),
                "payment_method_types", params.getPaymentMethodTypes(),
                "name", params.getName(),
                "start_date", params.getStartDate(),
                "success_url", params.getSuccessUrl(),
                "prepaid_periods", params.getPrepaidPeriods(),
                "cancel_at_period_end", params.getCancelAtPeriodEnd(),
                "plan_version_id", params.getPlanVersionId(),
                "offer_id", params.getOfferId(),
                "promo_code", params.getPromoCode(),
                "custom_trial_days", params.getCustomTrialDays(),
                "skip_trial", params.getSkipTrial(),
                "card_promotion_id", params.getCardPromotionId(),
                "plan_id", params.getPlanId(),
                "plan_code", params.getPlanCode()
        ), params.getIdempotencyKey(), new TypeReference<CreatedSubscription>() {}).getData();
    }
}
