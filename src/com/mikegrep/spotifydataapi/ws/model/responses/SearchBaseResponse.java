package com.mikegrep.spotifydataapi.ws.model.responses;

import lombok.Getter;

@Getter
public class SearchBaseResponse {
    public Tracks tracks;
    public Artist artists;
    public Albums albums;
    public Playlists playlists;
    public Shows shows;
    public Episodes episodes;
    public Audiobooks audiobooks;
}



