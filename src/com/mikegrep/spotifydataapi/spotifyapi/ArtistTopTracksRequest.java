package com.mikegrep.spotifydataapi.spotifyapi;

import okhttp3.Response;
import org.springframework.stereotype.Component;

import java.io.IOException;

import static com.mikegrep.spotifydataapi.util.Constants.MARKET;

@Component
public class ArtistTopTracksRequest extends BaseGetRequest {
    private final String PATH = "artists";
    private final String PATH_END = "top-tracks";
    public Response artistTopTracksGetResponse(String id) {
        try {
            String parameters = String.format("%s/%s/%s?market=%s", PATH, id, PATH_END, MARKET);
            Response response = client.newCall(spotifyApiGetRequest(null, parameters)).execute();
            return this.validateResponse(response, parameters);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
