package com.mikegrep.spotifydataapi.spotifyapi;

import okhttp3.Response;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Optional;

@Component
public class UserPlaylistsGetRequest extends BaseGetRequest {
    private final String PATH = "users";
    private final String PATH_END = "playlists";
    public Response userPlaylistGetResponse(String id, Optional<Integer> limit, Optional<Integer> offset) {
        try {
            String parameters = String.format("%s/%s/%s?limit=%d&offset=%d", PATH, id, PATH_END, limit.orElse(20), offset.orElse(0));
            Response response = client.newCall(spotifyApiGetRequest(null, parameters)).execute();
            return this.validateResponse(response, parameters);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
