package com.mikegrep.spotifydataapi.ws.model.responses;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

import java.util.List;
@Getter
public class NestedListWrapper {

    @JsonProperty("tracks")
    @JsonAlias("artists")
    private List<Item> items;

}
