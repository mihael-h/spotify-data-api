package com.mikegrep.spotifydataapi.ws.model.responses;

import lombok.Getter;

@Getter
public class PlaylistsCategoryWrapper {

    public String message;
    public Playlists playlists;
}
