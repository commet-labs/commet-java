# Webhooks

Generated from Commet API version `2026-08-27`.

The complete contract, with every field description and example, is in [webhooks.openapi.json](./webhooks.openapi.json).

## subscription.created

Fired when a subscription record is created, usually with status pending_payment: the first charge has not been confirmed yet — do NOT grant access here; wait for subscription.activated. A trial whose price requires no payment method is created already trialing, together with trial.started.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `planId` (`String`)
- `planName` (`String`)
- `status` (`String`)
- `startDate` (`String`)
- `name` (`String`)

## subscription.activated

Fired once, when the subscription's first charge succeeds and it becomes active — this is where you grant access. Never re-fired on renewals; use payment.received for per-charge notifications.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `status` (`String`)
- `currentPeriodStart` (`String`)
- `currentPeriodEnd` (`String`)
- `name` (`String`)
- `invoiceId` (`String`)
- `invoiceNumber` (`String`)
- `invoiceTotal` (`Double`)
- `invoiceCurrency` (`String`)
- `provider` (`String`)

## subscription.reactivated

Fired when a canceled subscription is reactivated: its reactivation charge succeeds, or its reactivation invoice totals zero and is paid without a charge. The subscription returns to active with a fresh invoice and a billing period anchored to the reactivation date. Distinct from subscription.activated (first activation) and payment.recovered (past_due recovery, which keeps the original anchor).

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `status` (`String`)
- `currentPeriodStart` (`String`)
- `currentPeriodEnd` (`String`)
- `name` (`String`)
- `invoiceId` (`String`)
- `invoiceNumber` (`String`)
- `invoiceTotal` (`Double`)
- `invoiceCurrency` (`String`)
- `provider` (`String`)

## subscription.pause_scheduled

Fired when a period-end pause is scheduled. Access and billing continue until effectiveAt.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `status` (`String`)
- `mode` (`String`)
- `effectiveAt` (`String`)
- `resumeAt` (`String`)

## subscription.pause_updated

Fired when the finite or indefinite pause duration changes.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `status` (`String`)
- `effectiveAt` (`String`)
- `resumeAt` (`String`)

## subscription.pause_revoked

Fired when a scheduled pause is revoked before it becomes effective.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `status` (`String`)

## subscription.paused

Fired when a pause becomes effective and access is revoked.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `status` (`String`)
- `mode` (`String`)
- `effectiveAt` (`String`)
- `resumeAt` (`String`)

## subscription.resumed

Fired after a paused subscription restores access.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `status` (`String`)
- `mode` (`String`)
- `resumedAt` (`String`)
- `invoiceId` (`String`)

## subscription.resume_failed

Fired when a period-end resume charge fails. The subscription remains paused.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `status` (`String`)
- `invoiceId` (`String`)
- `failedAt` (`String`)

## subscription.canceled

Fired when a subscription is actually terminated. A scheduled cancellation fires it at the end of the billing period; immediate cancellations and exhausted dunning retries (cancelReason dunning_exhausted) fire it right away. Refunds do not terminate subscriptions. The status is now canceled and access should be revoked. This event is NOT fired when cancellation is scheduled — that triggers subscription.updated instead. See the cancellation lifecycle below.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `status` (`String`)
- `canceledAt` (`String`)
- `cancelReason` (`String`)
- `endDate` (`String`)

## subscription.updated

Fired when subscription details change. The most common trigger is scheduling a cancellation — when a customer cancels, the status stays "active" until the billing period ends, but canceledAt and endDate are set immediately. Use this event to show "your subscription will end on {endDate}" in your UI. Access should NOT be revoked here — wait for subscription.canceled.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `status` (`String`)
- `canceledAt` (`String`)
- `cancelReason` (`String`)
- `endDate` (`String`)

## subscription.plan_changed

Fired when a subscription changes from one plan to another, including upgrades, downgrades, and billing interval changes. Access does not change on this event — the subscription stays active.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `previousPlan` (`WebhookPlanRef`)
- `currentPlan` (`WebhookPlanRef`)
- `billingInterval` (`String`)
- `credit` (`Double`)
- `charge` (`Double`)
- `totalCharged` (`Double`)
- `cancelReason` (`String`)

## subscription.cancellation_scheduled

Fired when a cancellation is scheduled for the end of the billing period. The subscription stays active until effectiveAt — do NOT revoke access here. subscription.updated also fires for backward compatibility.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `status` (`String`)
- `canceledAt` (`String`)
- `cancelReason` (`String`)
- `effectiveAt` (`String`)

## subscription.cancellation_revoked

Fired when a scheduled cancellation is reverted before it executes. The subscription continues on its current plan and billing period as if it had never been canceled.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `status` (`String`)
- `currentPeriodEnd` (`String`)

## subscription.plan_change_scheduled

Fired when a change of plan or billing interval is scheduled for the end of the billing period, because the change waits by itself (a downgrade or a shorter interval) or because the request asked for period_end. The subscription stays on the current plan until effectiveAt, when subscription.plan_changed fires.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `status` (`String`)
- `currentPlan` (`WebhookPlanRef`)
- `scheduledPlan` (`WebhookPlanRef`)
- `billingInterval` (`String`)
- `scheduledBillingInterval` (`String`)
- `effectiveAt` (`String`)
- `cancelReason` (`String`)

## subscription.plan_change_revoked

Fired when a scheduled plan change will no longer take effect: it was revoked through the API, the dashboard or the customer portal, an immediate plan change or a cancellation, immediate or at the end of the period, voided it, or a different change replaced it. A replacement also fires subscription.plan_change_scheduled with the new target plan.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `status` (`String`)
- `currentPlan` (`WebhookPlanRef`)
- `revokedPlan` (`WebhookPlanRef`)
- `billingInterval` (`String`)
- `revokedBillingInterval` (`String`)

## subscription.version_changed

Fired when a subscription moves to another version of its plan: a move applied now or a scheduled move that took effect at renewal. Making an experiment current moves nobody, so it sends none. The plan stays the same; the version's prices and features apply from now on.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `fromVersionId` (`String`)
- `toVersionId` (`String`)
- `currency` (`String`)
- `billingInterval` (`String`)

## subscription.version_change_canceled

Fired when a scheduled move to another plan version will no longer take effect because the subscription no longer fit the version at its renewal, or because the merchant revoked the scheduled version change or canceled the plan move. A new move that replaces it, a move made now, a plan change or an immediate cancellation sends none. The subscription stays on its version; reason says why.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `toVersionId` (`String`)
- `reason` (`String`)

## subscription.past_due

Fired when a recurring payment fails on a previously paid subscription and its status becomes past_due. past_due is a grace window, not a cutoff: usage and seats keep working while new purchases are blocked, and dunning retries the charge — use this to notify the customer and recover the payment.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `status` (`String`)
- `invoiceId` (`String`)
- `invoiceNumber` (`String`)

## trial.started

Fired when a subscription enters its trial period: after checkout, or right away when the price's trial requires no payment method. Grant access here — trialing subscriptions have full access until trialEndsAt.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `status` (`String`)
- `planId` (`String`)
- `planName` (`String`)
- `trialEndsAt` (`String`)

## trial.converted

Fired when a trialing customer converts to a paid subscription before the trial ends — today this happens when they change plan during the trial, which charges the full new plan price immediately. Trials that simply run out fire trial.expired instead.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `status` (`String`)
- `planId` (`String`)
- `planName` (`String`)

## trial.expired

Fired when a trial period runs out. With a payment method the billing cycle activates the subscription and generates the first regular invoice right after — the natural trial-to-paid transition. A trial without a payment method instead moves to the plan group's default plan (subscription.plan_changed) or is canceled with cancelReason trial_ended_without_payment_method (subscription.canceled), without an invoice.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `status` (`String`)
- `planId` (`String`)
- `planName` (`String`)
- `trialEndsAt` (`String`)

## trial.will_end

Predictive event fired once, 3 days before a trial ends. Use it to remind the customer that billing starts soon. Emitted by a recurring scan with a deterministic idempotency key, so it never fires twice for the same trial end date.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `status` (`String`)
- `planId` (`String`)
- `planName` (`String`)
- `trialEndsAt` (`String`)

## trial.extended

Fired when a merchant extends a running trial. The extension costs nothing. At the new trialEndsAt, Commet charges the saved payment method or, without one, moves the customer to the default plan or cancels the subscription if there is no default plan. If the end moves to a different UTC day, trial.will_end can fire again 3 days before the new end.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `status` (`String`)
- `planId` (`String`)
- `planName` (`String`)
- `previousTrialEndsAt` (`String`)
- `trialEndsAt` (`String`)

## trial.checkout_ready

Fired when a trial checkout link is ready to share with the customer. Completing this checkout saves a payment method and starts the trial (trial.started) — the customer is not charged until the trial ends. Not fired for a trial whose price requires no payment method, which starts without checkout.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `planName` (`String`)
- `trialDays` (`Double`)
- `checkoutUrl` (`String`)

## checkout.ready

Fired when a checkout link for a subscription's first invoice is ready to share with the customer. Commet also emails the link — use this event to deliver it through your own channels.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `invoiceId` (`String`)
- `invoiceNumber` (`String`)
- `invoiceTotal` (`Double`)
- `invoiceCurrency` (`String`)
- `checkoutUrl` (`String`)

## payment.received

Fired every time a payment settles successfully — the first payment and every renewal alike. subscription.activated fires alongside it only on the first one.

- `paymentContext` (`Object`)
- `invoiceId` (`String`)
- `invoiceNumber` (`String`)
- `invoiceTotal` (`Double`)
- `customerId` (`String`)
- `subscriptionId` (`String`)
- `paymentTransactionId` (`String`)
- `provider` (`String`)
- `paymentMethod` (`PaymentMethod`)
- `subPaymentMethod` (`SubPaymentMethod`)
- `grossAmount` (`Double`)
- `currency` (`String`)
- `orgNetAmount` (`Double`)
- `customerEmail` (`String`)
- `paidAt` (`String`)

## payment.failed

Fired when an invoice-linked subscription charge fails.

- `paymentContext` (`Object`)
- `invoiceId` (`String`)
- `invoiceNumber` (`String`)
- `customerId` (`String`)
- `subscriptionId` (`String`)
- `provider` (`String`)
- `paymentMethod` (`PaymentMethod`)
- `subPaymentMethod` (`SubPaymentMethod`)
- `failureCode` (`String`)
- `failureMessage` (`String`)
- `recoveryUrl` (`String`)

## payment.recovered

Fired when an outstanding invoice that previously failed is successfully paid — automatically on retry or by the customer through the portal. The subscription returns to active at the same time; use this event to close the dunning flow you opened on payment.failed.

- `invoiceId` (`String`)
- `invoiceNumber` (`String`)
- `invoiceTotal` (`Double`)
- `customerId` (`String`)
- `subscriptionId` (`String`)
- `provider` (`String`)
- `paymentMethod` (`PaymentMethod`)
- `subPaymentMethod` (`SubPaymentMethod`)

## payment.retry_failed

Fired when all dunning retries are exhausted and the subscription is canceled. This is the terminal event of the dunning flow — payment.recovered will not follow. Revoke access when you receive this.

- `invoiceId` (`String`)
- `invoiceNumber` (`String`)
- `customerId` (`String`)
- `subscriptionId` (`String`)
- `provider` (`String`)
- `reason` (`String`)

## payment.refunded

Fired when a payment is refunded, fully or partially. A refund does not change the subscription. Cancel it separately if it should end.

- `paymentTransactionId` (`String`)
- `provider` (`String`)
- `paymentLinkId` (`String`)
- `invoiceId` (`String`)
- `invoiceNumber` (`String`)
- `customerId` (`String`)
- `subscriptionId` (`String`)
- `amountRefunded` (`Long`)
- `refundAmount` (`Double`)
- `currency` (`String`)

## payment.disputed

Fired when a cardholder opens a dispute (chargeback) against a payment. The disputed amount is frozen from your payout balance while the dispute is open; Commet, as the Merchant of Record, handles the resolution process. payment.dispute_resolved fires with the outcome.

- `paymentTransactionId` (`String`)
- `provider` (`String`)
- `paymentLinkId` (`String`)
- `invoiceId` (`String`)
- `invoiceNumber` (`String`)
- `customerId` (`String`)
- `subscriptionId` (`String`)
- `disputeAmount` (`Double`)
- `currency` (`String`)
- `disputeReason` (`String`)

## payment.dispute_resolved

Fired when a dispute is closed. Carries the same identifiers as payment.disputed plus the outcome: won restores the frozen amount to your balance, lost keeps the chargeback deducted.

- `paymentTransactionId` (`String`)
- `provider` (`String`)
- `paymentLinkId` (`String`)
- `invoiceId` (`String`)
- `invoiceNumber` (`String`)
- `customerId` (`String`)
- `subscriptionId` (`String`)
- `disputeAmount` (`Double`)
- `currency` (`String`)
- `disputeReason` (`String`)
- `outcome` (`String`)

## payment_link.created

Fired when a payment link is created. The link is pending — the customer has not paid yet. Do NOT fulfill here; wait for payment_link.completed.

- `paymentId` (`String`)
- `status` (`String`)
- `amount` (`Double`)
- `currency` (`String`)
- `description` (`String`)
- `customerId` (`String`)

## payment_link.completed

Fired when a payment link is paid. The charge settled and a one-time invoice was generated. Fulfill the purchase on this event.

- `paymentContext` (`Object`)
- `paymentId` (`String`)
- `status` (`String`)
- `amount` (`Double`)
- `currency` (`String`)
- `description` (`String`)
- `customerId` (`String`)
- `invoiceId` (`String`)
- `invoiceNumber` (`String`)
- `paymentTransactionId` (`String`)
- `paymentMethod` (`PaymentMethod`)
- `subPaymentMethod` (`SubPaymentMethod`)

## payment_link.failed

Fired when a payment link charge attempt is declined. The link stays open and can be paid again — a failed link is retryable.

- `paymentContext` (`Object`)
- `paymentId` (`String`)
- `status` (`String`)
- `amount` (`Double`)
- `currency` (`String`)
- `description` (`String`)
- `customerId` (`String`)
- `failureCode` (`String`)
- `failureMessage` (`String`)
- `paymentMethod` (`PaymentMethod`)
- `subPaymentMethod` (`SubPaymentMethod`)

## payment_link.canceled

Fired when a pending payment link is canceled before being paid. A canceled link can no longer be paid.

- `paymentId` (`String`)
- `status` (`String`)
- `amount` (`Double`)
- `currency` (`String`)
- `description` (`String`)
- `customerId` (`String`)

## invoice.created

Fired when a new invoice is generated for a subscription, typically at the start of a billing period.

- `invoiceId` (`String`)
- `invoiceNumber` (`String`)
- `invoiceStatus` (`String`)
- `periodStart` (`String`)
- `periodEnd` (`String`)
- `issueDate` (`String`)
- `dueDate` (`String`)
- `currency` (`String`)
- `subtotal` (`Double`)
- `total` (`Double`)
- `customerId` (`String`)
- `subscriptionId` (`String`)

## invoice.voided

Fired when an invoice is voided — nullified before collection, for example when its subscription is canceled. Voiding is terminal: a void invoice is never retried or collected.

- `invoiceId` (`String`)
- `invoiceNumber` (`String`)
- `invoiceStatus` (`String`)
- `periodStart` (`String`)
- `periodEnd` (`String`)
- `issueDate` (`String`)
- `dueDate` (`String`)
- `currency` (`String`)
- `subtotal` (`Double`)
- `total` (`Double`)
- `customerId` (`String`)
- `subscriptionId` (`String`)

## invoice.overdue

Fired once when an invoice is still outstanding 24 hours after its due date. The invoice keeps its outstanding status — overdue is a fact about the due date, not a new status. Use it to start your own dunning flow.

- `invoiceId` (`String`)
- `invoiceNumber` (`String`)
- `invoiceStatus` (`String`)
- `periodStart` (`String`)
- `periodEnd` (`String`)
- `issueDate` (`String`)
- `dueDate` (`String`)
- `currency` (`String`)
- `subtotal` (`Double`)
- `total` (`Double`)
- `customerId` (`String`)
- `subscriptionId` (`String`)

## invoice.upcoming

Predictive event fired once, 3 days before an active subscription renews. A subscription on a free plan issues no renewal invoice and does not fire it. Use it to notify the customer before they are charged. Carries no amount — usage-based charges are only final at renewal, when invoice.created delivers the actual invoice.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `status` (`String`)
- `planId` (`String`)
- `planName` (`String`)
- `billingInterval` (`String`)
- `currentPeriodEnd` (`String`)

## payment_method.attached

Fired when Commet records a payment method for a subscription: after a paid checkout, when a trial starts with a card on file, or when a zero-total checkout completes. The card object carries display metadata only — full numbers never leave the payment provider.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `paymentMethod` (`PaymentMethod`)
- `card` (`WebhookCardInfo`)

## payment_method.updated

Fired when a customer replaces their default payment method through the customer portal. The new method applies to all of the customer's subscriptions. A payment method update is also a strong recovery signal for past-due subscriptions.

- `customerId` (`String`)
- `paymentMethod` (`PaymentMethod`)
- `card` (`WebhookCardInfo`)

## payment_method.detached

Fired when a saved payment method is removed from a customer: the customer unlinked it at the payment provider (for example, revoking a Mercado Pago authorization), or removed it through the customer portal. Removing a method never changes the customer's subscriptions; a renewal that finds no usable method follows the usual failed-payment recovery.

- `customerId` (`String`)
- `paymentMethod` (`PaymentMethod`)
- `card` (`WebhookCardInfo`)
- `reason` (`String`)

## customer.created

Fired when a customer is created, via the API (including batch create), SDK, or dashboard. The payload is the customer resource exactly as GET /customers returns it.

- `id` (`String`)
- `externalId` (`String`)
- `fullName` (`String`)
- `email` (`String`)
- `taxDocument` (`String`)
- `documentType` (`String`)
- `businessTaxId` (`Object`)
- `timezone` (`String`)
- `metadata` (`Map<String, Object>`)
- `createdAt` (`String`)
- `updatedAt` (`String`)

## customer.updated

Fired when a customer's details change (email, name, timezone, externalId, or metadata). Carries the same customer resource shape as customer.created with the current values.

- `id` (`String`)
- `externalId` (`String`)
- `fullName` (`String`)
- `email` (`String`)
- `taxDocument` (`String`)
- `documentType` (`String`)
- `businessTaxId` (`Object`)
- `timezone` (`String`)
- `metadata` (`Map<String, Object>`)
- `createdAt` (`String`)
- `updatedAt` (`String`)

## customer.state_changed

Aggregate entitlement event answering one question: what can this customer access right now? Fired on every entitlement transition (subscription lifecycle, pauses, plan changes, trials, past due, scheduled cancellations) with the customer's CURRENT subscription, plan, features, seats, and credits or balance. Handle this single event to keep access in sync instead of wiring every lifecycle event.

- `customerId` (`String`)
- `trigger` (`String`)
- `status` (`String`)
- `subscriptionId` (`String`)
- `plan` (`WebhookPlanRef`)
- `billingInterval` (`String`)
- `consumptionModel` (`String`)
- `features` (`List<Object>`)
- `seats` (`List<WebhookSeatSummary>`)
- `credits` (`WebhookCreditsBalance`)
- `balance` (`WebhookBalance`)

## plan_grant.created

Fired after a plan grant is durably created. The payload is the grant snapshot at creation.

- `id` (`String`)
- `customerId` (`String`)
- `subscriptionId` (`String`)
- `basePlanId` (`String`)
- `targetPlanId` (`String`)
- `targetPlanReleaseId` (`String`)
- `status` (`String`)
- `duration` (`String`)
- `durationCycles` (`Long`)
- `startsAt` (`String`)
- `expiresAt` (`String`)
- `reason` (`String`)
- `source` (`String`)
- `revokedAt` (`String`)
- `createdAt` (`String`)
- `updatedAt` (`String`)
- `events` (`List<WebhookPlanGrantTimelineEvent>`)

## plan_grant.updated

Fired after a plan grant duration or deadline is durably changed. The payload is the grant snapshot at that update.

- `id` (`String`)
- `customerId` (`String`)
- `subscriptionId` (`String`)
- `basePlanId` (`String`)
- `targetPlanId` (`String`)
- `targetPlanReleaseId` (`String`)
- `status` (`String`)
- `duration` (`String`)
- `durationCycles` (`Long`)
- `startsAt` (`String`)
- `expiresAt` (`String`)
- `reason` (`String`)
- `source` (`String`)
- `revokedAt` (`String`)
- `createdAt` (`String`)
- `updatedAt` (`String`)
- `events` (`List<WebhookPlanGrantTimelineEvent>`)

## plan_grant.expired

Fired after a plan grant is durably expired, whether discovered automatically or while replacing an expired grant.

- `id` (`String`)
- `customerId` (`String`)
- `subscriptionId` (`String`)
- `basePlanId` (`String`)
- `targetPlanId` (`String`)
- `targetPlanReleaseId` (`String`)
- `status` (`String`)
- `duration` (`String`)
- `durationCycles` (`Long`)
- `startsAt` (`String`)
- `expiresAt` (`String`)
- `reason` (`String`)
- `source` (`String`)
- `revokedAt` (`String`)
- `createdAt` (`String`)
- `updatedAt` (`String`)
- `events` (`List<WebhookPlanGrantTimelineEvent>`)

## plan_grant.revoked

Fired after an active plan grant is durably revoked. The payload is the grant snapshot at revocation.

- `id` (`String`)
- `customerId` (`String`)
- `subscriptionId` (`String`)
- `basePlanId` (`String`)
- `targetPlanId` (`String`)
- `targetPlanReleaseId` (`String`)
- `status` (`String`)
- `duration` (`String`)
- `durationCycles` (`Long`)
- `startsAt` (`String`)
- `expiresAt` (`String`)
- `reason` (`String`)
- `source` (`String`)
- `revokedAt` (`String`)
- `createdAt` (`String`)
- `updatedAt` (`String`)
- `events` (`List<WebhookPlanGrantTimelineEvent>`)

## credits.granted

Fired when non-purchase credits are granted to a subscription: plan-included credits at the start of each billing period, or a manual adjustment from the dashboard. Credit purchases through the API, automatic top-ups, or the customer portal fire credits.purchased instead.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `credits` (`Double`)
- `reason` (`String`)
- `expiresAt` (`String`)

## credits.purchased

Fired when a customer buys a chosen quantity of credits through the API, an automatic top-up, or the customer portal and the payment succeeds. Purchased credits survive period resets, unlike plan credits, and expire only when the plan sets a purchaseExpiry. Plan-included credit grants fire credits.granted instead.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `invoiceId` (`String`)
- `invoiceNumber` (`String`)
- `creditPackName` (`String`)
- `credits` (`Double`)
- `expiresAt` (`String`)

## credits.low

Fired when a subscription's available credits (plan plus purchased) cross below 10% of their last refill: a period reset, a purchase or a manual adjustment. Emitted once per crossing, the same rule as balance.low.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `remainingCredits` (`Double`)
- `thresholdCredits` (`Double`)
- `periodCredits` (`Double`)

## credits.depleted

Fired each time a subscription's available credits cross to zero or below. Usage that needs more credits than remain is rejected from this point, unless the plan allows overage, which is billed at its price per credit at the next renewal. Also fires customer.state_changed with trigger credits_depleted.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `remainingCredits` (`Double`)

## credits.expired

Fired at a reset when unused plan credits are discarded. On a plan whose unused plan credits expire, every unused plan credit expires at each reset. On a plan that rolls them over, a reset keeps them, up to the plan's maxPlanCredits when it has one, and only the excess expires. A change to another credits plan applies the new plan's terms the same way, and an immediate change also discards the credits the previous plan gave for the period it cuts short. Purchased credits are not affected: they expire only on their own date, with credits.purchase_expired.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `expiredCredits` (`Double`)

## credits.purchase_expired

Fired when purchased credits reach their expiry date on a plan with a purchaseExpiry: the credits left from each purchase or manual adjustment due that day are removed. Credits are spent from the purchase that expires soonest, so only what was not spent expires. Crossing a threshold also fires credits.low or credits.depleted, and an automatic top-up below its threshold buys credits.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `expiredCredits` (`Double`)

## balance.granted

Fired when non-purchase balance is granted to a subscription: the plan balance at the start of each billing period, or a manual adjustment from the dashboard or the API, which goes to the purchased balance. Balance top-ups fire balance.topped_up instead.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `amount` (`Double`)
- `currency` (`String`)
- `reason` (`String`)
- `expiresAt` (`String`)

## balance.topped_up

Fired when a balance top-up succeeds: through the API, an automatic top-up or the customer portal. The amount goes to the purchased balance, which is spent after the plan balance and kept until the subscription ends, or until its expiry date when the plan sets a purchaseExpiry.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `invoiceId` (`String`)
- `invoiceNumber` (`String`)
- `amount` (`Double`)
- `currency` (`String`)
- `expiresAt` (`String`)

## balance.low

Fired when a subscription's prepaid balance crosses below 10% of its last refill (period reset, top-up, or manual adjustment). Emitted once per crossing.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `currentBalance` (`Double`)
- `thresholdBalance` (`Double`)
- `currency` (`String`)

## balance.depleted

Fired when a subscription's prepaid balance crosses to zero or below. With block-on-exhaustion plans further usage is rejected; otherwise the balance can go negative. Also fires customer.state_changed with trigger balance_depleted.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `currentBalance` (`Double`)
- `currency` (`String`)

## balance.expired

Fired at a reset when unused plan balance is discarded. On a plan whose unused plan balance expires, all of it expires at each reset. On a plan that rolls it over, a reset keeps it, up to the plan's maxPlanBalance when it has one, and only the excess expires. An overage debt invoiced at the renewal counts as nothing left over. Purchased balance is not affected: it expires only on its own date, with balance.purchase_expired.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `expiredAmount` (`Double`)
- `currency` (`String`)

## balance.purchase_expired

Fired when loaded balance reaches its expiry date on a plan with a purchaseExpiry: what is left of each top-up or manual adjustment due that day is removed. Loaded balance is spent from the top-up that expires soonest, so only what was not spent expires. Crossing a threshold also fires balance.low or balance.depleted, and an automatic top-up below its threshold loads balance.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `expiredAmount` (`Double`)
- `currency` (`String`)

## quota.threshold_reached

Fired when a metered feature's usage crosses 80% of its included quantity for the current period. Emitted once per feature per billing period, when the crossing happens.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `featureCode` (`String`)
- `currentUsage` (`Double`)
- `includedAmount` (`Double`)
- `periodStart` (`String`)

## quota.exceeded

Fired when a metered feature passes its included quantity. With overage enabled it means overage billing began; with overage disabled it means the hard limit was hit and further usage is rejected (this case also fires customer.state_changed with trigger quota_exceeded). Emitted once per feature per billing period.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `featureCode` (`String`)
- `currentUsage` (`Double`)
- `includedAmount` (`Double`)
- `overageEnabled` (`Boolean`)
- `periodStart` (`String`)

## seats.updated

Fired when a customer's seat count changes for a seats-type feature — via the SDK seats endpoints or the dashboard. Also fires customer.state_changed with trigger seats_updated.

- `customerId` (`String`)
- `subscriptionId` (`String`)
- `featureCode` (`String`)
- `previousSeats` (`Double`)
- `currentSeats` (`Double`)

## seats.limit_reached

Fired when a seat change reaches or passes the included seat limit of the customer's plan. Emitted once per crossing — only when the count moves from below the limit to at or above it.

- `customerId` (`String`)
- `subscriptionId` (`String`)
- `featureCode` (`String`)
- `currentSeats` (`Double`)
- `includedSeats` (`Double`)

## addon.activated

Fired when an add-on is activated on a subscription — via the API or a customer portal purchase. The prorated activation charge, if any, has already succeeded. Also fires customer.state_changed with trigger addon_activated.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `addon` (`WebhookAddonRef`)
- `featureCode` (`String`)
- `proratedPrice` (`Double`)
- `currency` (`String`)

## addon.deactivated

Fired when an active add-on is deactivated from a subscription. Also fires customer.state_changed with trigger addon_deactivated.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `addon` (`WebhookAddonRef`)
- `featureCode` (`String`)

## usage.recorded

Fired for every processed usage event. HIGH VOLUME: this fires once per tracked event, so it is excluded from family select-all in the dashboard — subscribe to it explicitly and make sure your endpoint can absorb your own ingest rate.

- `subscriptionId` (`String`)
- `customerId` (`String`)
- `usageEventId` (`String`)
- `featureCode` (`String`)
- `value` (`Double`)
- `ts` (`String`)

## payout.created

Fired when a payout of your available balance is requested and the transfer toward your bank is initiated. The lifecycle continues with payout.paid or payout.failed.

- `payoutId` (`String`)
- `amount` (`Double`)
- `fee` (`Double`)
- `netAmount` (`Double`)
- `currency` (`String`)
- `status` (`String`)
- `destinationBank` (`WebhookBankRef`)
- `createdAt` (`String`)

## payout.paid

Fired when the bank settlement of a payout completes — the moment the money actually reaches your bank account, confirmed by the payment provider. Fires exactly once per payout.

- `payoutId` (`String`)
- `amount` (`Double`)
- `fee` (`Double`)
- `netAmount` (`Double`)
- `currency` (`String`)
- `status` (`String`)
- `destinationBank` (`WebhookBankRef`)
- `paidAt` (`String`)

## payout.failed

Fired when the provider reports a payout could not be completed — most commonly a bank rejection (closed account, invalid details). The funds return to your available balance.

- `payoutId` (`String`)
- `amount` (`Double`)
- `fee` (`Double`)
- `netAmount` (`Double`)
- `currency` (`String`)
- `status` (`String`)
- `destinationBank` (`WebhookBankRef`)
- `failedAt` (`String`)
- `failureCode` (`String`)
- `failureMessage` (`String`)
