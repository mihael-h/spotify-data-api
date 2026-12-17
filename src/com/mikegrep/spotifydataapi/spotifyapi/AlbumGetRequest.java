package com.mikegrep.spotifydataapi.spotifyapi;

import okhttp3.Response;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class AlbumGetRequest extends BaseGetRequest {

    private final String PATH = "albums";
    public Response albumGetResponse(String id) {
        try {
            String parameters = String.format("%s/%s", PATH, id);
            Response response = client.newCall(spotifyApiGetRequest(null, parameters)).execute();
            return this.validateResponse(response, parameters);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
