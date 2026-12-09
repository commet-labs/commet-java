# Payments

API version: `2026-08-27`

## cancel

`commet.payments().cancel(...)`

`POST /payments/{id}/cancel` · operation `cancel-payment`

Cancel a pending payment link so it can no longer be paid. Only a link that has not been paid or started processing can be canceled; canceling an already canceled link is a no-op. Charges cannot be canceled.

### Parameters

- `id` (`String`, required)

### Request options

- `idempotencyKey` (`String`, optional) — Unique key used to safely retry this write for 24 hours without applying it twice.

### Returns

`Payment`

## get

`commet.payments().get(...)`

`GET /payments/{id}` · operation `get-payment`

Retrieve a payment by its public ID.

### Parameters

- `id` (`String`, required)

### Returns

`Payment`

## charge

`commet.payments().charge(...)`

`POST /payments/charge` · operation `charge-payment`

Charge a customer's vaulted payment method off-session. Calculates tax, generates an invoice, and sends a receipt. Requires the customer to have a subscription in active, trialing, or past_due state.

### Parameters

- `customerId` (`String`, required)
- `amount` (`Long`, required)
- `currency` (`String`, required) — One of usd, ars, brl, clp, cop, pen, uyu, pyg, bob, mxn, cad, eur, gbp, jpy, cny, krw, hkd, sgd, twd, inr, thb, in any case. Returned as sent.
- `description` (`String`, required)
- `metadata` (`Map<String, String>`, optional)

### Request options

- `idempotencyKey` (`String`, optional) — Unique key used to safely retry this write for 24 hours without applying it twice.

### Returns

`Payment`

## list

`commet.payments().list(...)`

`GET /payments` · operation `list-payments`

List payments with cursor-based pagination. Filter by customer.

### Parameters

- `cursor` (`String`, optional)
- `limit` (`Long`, optional)
- `customerId` (`String`, optional)

### Returns

`PaymentsListResult`

## create

`commet.payments().create(...)`

`POST /payments` · operation `create-payment`

Create a hosted payment link. Returns a url the customer opens to pay with any card. Calculates tax, generates an invoice, and vaults the payment method on confirmation. No subscription or plan required.

### Parameters

- `amount` (`Long`, required) — In the currency's minor unit, at least the currency's minimum charge.
- `currency` (`String`, required) — One of usd, ars, brl, clp, cop, pen, uyu, pyg, bob, mxn, cad, eur, gbp, jpy, cny, krw, hkd, sgd, twd, inr, thb, in any case. Returned as sent.
- `customerId` (`String`, optional)
- `description` (`String`, required)
- `successUrl` (`String`, optional)
- `metadata` (`Map<String, String>`, optional)

### Request options

- `idempotencyKey` (`String`, optional) — Unique key used to safely retry this write for 24 hours without applying it twice.

### Returns

`Payment`
