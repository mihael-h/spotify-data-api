package com.mikegrep.spotifydataapi.spotifyapi;

import okhttp3.Response;
import org.springframework.stereotype.Component;

import java.io.IOException;
@Component
public class AlbumTracksGetRequest extends BaseGetRequest{

    private final String PATH = "albums";
    private final String PATH_END = "tracks";

    public Response albumGetResponse(String id, int limit) {
        try {
            String parameters = String.format("%s/%s/%s?limit=%d", PATH, id, PATH_END, limit);
            Response response = client.newCall(spotifyApiGetRequest(null, parameters)).execute();
            return this.validateResponse(response, parameters);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
