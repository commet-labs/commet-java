# Credit Packs

API version: `2026-08-27`

## update

`commet.creditPacks().update(...)`

`PATCH /credit-packs/{id}` · operation `update-credit-pack`

Deprecated. Credit packs no longer exist and nothing changes. Customers buy credits by quantity at the plan's price per credit.

### Parameters

- `id` (`String`, required)

### Request options

- `idempotencyKey` (`String`, optional) — Unique key used to safely retry this write for 24 hours without applying it twice.

### Returns

`void`

## delete

`commet.creditPacks().delete(...)`

`DELETE /credit-packs/{id}` · operation `delete-credit-pack`

Deprecated. Credit packs no longer exist and nothing changes. Customers buy credits by quantity at the plan's price per credit.

### Parameters

- `id` (`String`, required)

### Returns

`void`

## list

`commet.creditPacks().list(...)`

`GET /credit-packs` · operation `list-credit-packs`

Deprecated. Always an empty list: customers buy credits by quantity at the plan's price per credit.

### Returns

`CreditPacksListResult`

## create

`commet.creditPacks().create(...)`

`POST /credit-packs` · operation `create-credit-pack`

Deprecated. Credit packs no longer exist and nothing changes. Customers buy credits by quantity at the plan's price per credit.

### Request options

- `idempotencyKey` (`String`, optional) — Unique key used to safely retry this write for 24 hours without applying it twice.

### Returns

`void`
