package co.commet.resources;

import co.commet.ApiResponse;
import co.commet.CommetHttpClient;
import co.commet.models.CreditPacksListResult;
import co.commet.params.CreateCreditPackParams;
import co.commet.params.UpdateCreditPackParams;
import com.fasterxml.jackson.core.type.TypeReference;
import java.util.Map;

import static co.commet.CommetHttpClient.buildBody;

public class CreditPacksResource {

    private final CommetHttpClient http;

    public CreditPacksResource(CommetHttpClient http) {
        this.http = http;
    }

    /**
     * Deprecated. Credit packs no longer exist and nothing changes. Customers buy credits by quantity at the plan's price per credit.
     * @deprecated
     */
    @Deprecated
    public Void update(String id, UpdateCreditPackParams params) {
        return http.patch("/credit-packs/" + id, Map.of(), params.getIdempotencyKey(), new TypeReference<Void>() {}).getData();
    }

    /**
     * Deprecated. Credit packs no longer exist and nothing changes. Customers buy credits by quantity at the plan's price per credit.
     * @deprecated
     */
    @Deprecated
    public Void delete(String id) {
        return http.delete("/credit-packs/" + id, null, new TypeReference<Void>() {}).getData();
    }

    /**
     * Deprecated. Always an empty list: customers buy credits by quantity at the plan's price per credit.
     * @deprecated
     */
    @Deprecated
    public CreditPacksListResult list() {
        return http.get("/credit-packs", new TypeReference<CreditPacksListResult>() {}).getData();
    }

    /**
     * Deprecated. Credit packs no longer exist and nothing changes. Customers buy credits by quantity at the plan's price per credit.
     * @deprecated
     */
    @Deprecated
    public Void create(CreateCreditPackParams params) {
        return http.post("/credit-packs", null, params.getIdempotencyKey(), new TypeReference<Void>() {}).getData();
    }
}
