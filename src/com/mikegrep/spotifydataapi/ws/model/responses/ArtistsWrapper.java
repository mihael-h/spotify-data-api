package com.mikegrep.spotifydataapi.ws.model.responses;

import lombok.Getter;

import java.util.List;

@Getter
public class ArtistsWrapper {

    private List<Artist> artists;
}
