package co.commet.resources;

import co.commet.ApiResponse;
import co.commet.CommetHttpClient;
import co.commet.models.DeletedOffer;
import co.commet.models.Offer;
import co.commet.models.OffersListResult;
import co.commet.params.CreateOfferParams;
import co.commet.params.ListOffersParams;
import co.commet.params.UpdateOfferParams;
import com.fasterxml.jackson.core.type.TypeReference;

import static co.commet.CommetHttpClient.buildBody;

public class OffersResource {

    private final CommetHttpClient http;

    public OffersResource(CommetHttpClient http) {
        this.http = http;
    }

    /**
     * Retrieve reusable offer terms by public ID.
     */
    public Offer get(String id) {
        return http.get("/offers/" + id, new TypeReference<Offer>() {}).getData();
    }

    /**
     * Update an offer. Prices, benefits, phase order and durations can change until a checkout or subscription first uses the offer, before any payment; a promo code on a new subscription counts once the customer opens the checkout, and a prepayment once it is paid. After that they stay locked, even if the offer is paused or the checkout is abandoned. Include all published prices unchanged when adding missing currencies to a used offer. Replacing or omitting locked terms returns 409 offer_terms_locked. Create another offer for different terms. Accepted applications keep their original terms.
     */
    public Offer update(String id, UpdateOfferParams params) {
        return http.patch("/offers/" + id, buildBody(
                "name", params.getName(),
                "phases", params.getPhases(),
                "metadata", params.getMetadata(),
                "starts_at", params.getStartsAt(),
                "ends_at", params.getEndsAt(),
                "active", params.getActive(),
                "plan_ids", params.getPlanIds(),
                "billing_interval", params.getBillingInterval()
        ), params.getIdempotencyKey(), new TypeReference<Offer>() {}).getData();
    }

    /**
     * Soft-delete an Offer. Existing applications and their accepted terms remain available for billing and audit.
     */
    public DeletedOffer delete(String id) {
        return http.delete("/offers/" + id, null, new TypeReference<DeletedOffer>() {}).getData();
    }

    /**
     * List reusable offer terms. Offers are independent from plans, prices, eligibility, and distribution channels.
     */
    public OffersListResult list(ListOffersParams params) {
        return http.get("/offers", buildBody(
                "cursor", params.getCursor(),
                "limit", params.getLimit(),
                "active", params.getActive()
        ), new TypeReference<OffersListResult>() {}).getData();
    }

    /**
     * Create reusable offer terms. An offer applies to any plan and billing interval unless `planIds` or `billingInterval` limit it. Terms can change until a checkout or subscription first uses the offer.
     */
    public Offer create(CreateOfferParams params) {
        return http.post("/offers", buildBody(
                "name", params.getName(),
                "phases", params.getPhases(),
                "metadata", params.getMetadata(),
                "starts_at", params.getStartsAt(),
                "ends_at", params.getEndsAt(),
                "active", params.getActive(),
                "plan_ids", params.getPlanIds(),
                "billing_interval", params.getBillingInterval()
        ), params.getIdempotencyKey(), new TypeReference<Offer>() {}).getData();
    }
}
