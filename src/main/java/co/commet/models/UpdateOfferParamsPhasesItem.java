package co.commet.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record UpdateOfferParamsPhasesItem(
        @JsonProperty("type") String type,
        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonProperty("duration_cycles") Long durationCycles,
        @JsonProperty("duration_interval") String durationInterval,
        @JsonProperty("percentage") Long percentage,
        @JsonProperty("amounts") List<UpdateOfferParamsPhasesItemAmountsItem> amounts,
        @JsonProperty("prices") List<UpdateOfferParamsPhasesItemPricesItem> prices
) {}
