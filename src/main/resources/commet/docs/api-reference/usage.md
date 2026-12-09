# Usage

API version: `2026-08-27`

## check

`commet.usage().check(...)`

`POST /usage/check` · operation `check-usage-availability`

Check if a customer can consume a feature before actual consumption. Returns availability and cost estimates based on the plan's consumption model. When Commet does not answer (a 5xx, a timeout or a network error after the retries), the SDK returns UsageCheckFallback with allowed and fallback set to true instead of failing, so an outage never blocks access.

### Parameters

- `customerId` (`String`, required)
- `featureCode` (`String`, required)
- `quantity` (`Long`, optional)

### Returns

`UsageCheck`

`UsageCheckFallback` when Commet does not answer.

## track

`commet.usage().track(...)`

`POST /usage/events` · operation `track-usage`

Track a usage event for a metered feature. Deducts from balance/credits if applicable.

### Parameters

- `featureCode` (`String`, required)
- `customerId` (`String`, required)
- `eventId` (`String`, optional)
- `timestamp` (`String`, optional)
- `properties` (`List<TrackUsageParamsPropertiesItem>`, optional)
- `model` (`String`, optional) — Required when `inputTokens`, `outputTokens`, `cacheReadTokens` or `cacheWriteTokens` is sent. Cannot be combined with `value`.
- `inputTokens` (`Long`, optional) — Required when `model`, `outputTokens`, `cacheReadTokens` or `cacheWriteTokens` is sent. Cannot be combined with `value`.
- `outputTokens` (`Long`, optional) — Required when `model`, `inputTokens`, `cacheReadTokens` or `cacheWriteTokens` is sent. Cannot be combined with `value`.
- `value` (`Double`, optional) — Defaults to `1` unless `model` is sent. Cannot be combined with `model`, `inputTokens`, `outputTokens`, `cacheReadTokens` or `cacheWriteTokens`.
- `cacheReadTokens` (`Long`, optional) — Requires `model`, `inputTokens` and `outputTokens`. Cannot be combined with `value`.
- `cacheWriteTokens` (`Long`, optional) — Requires `model`, `inputTokens` and `outputTokens`. Cannot be combined with `value`.

### Request options

- `idempotencyKey` (`String`, optional) — Unique key used to safely retry this write for 24 hours without applying it twice.

### Returns

`UsageEvent`

## set

`commet.usage().set(...)`

`PUT /usage` · operation `set-usage`

Set a metered feature's usage to an exact value for the current period. Use the Idempotency-Key header to make retries safe.

### Parameters

- `customerId` (`String`, required)
- `featureCode` (`String`, required)
- `value` (`Long`, required)
- `reason` (`String`, optional)

### Request options

- `idempotencyKey` (`String`, optional) — Unique key used to safely retry this write for 24 hours without applying it twice.

### Returns

`UsageAdjustment`
