package com.mikegrep.spotifydataapi.spotifyapi;

import okhttp3.Response;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Optional;

@Component
public class AlbumNewReleaseGetRequest extends BaseGetRequest {
    private final String PATH = "browse/new-releases";

    public Response albumGetResponse(Optional<Integer> limit, Optional<Integer> offset) {

        try {
            String parameters = String.format("%s?limit=%d&offset=%d", PATH, limit.orElseGet(() -> 20), offset.orElseGet(() -> 0));
            Response response = client.newCall(spotifyApiGetRequest(null, parameters)).execute();
            return this.validateResponse(response, parameters);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
