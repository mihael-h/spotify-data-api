package com.mikegrep.spotifydataapi.spotifyapi;

import okhttp3.Response;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Optional;

import static com.mikegrep.spotifydataapi.util.Constants.MARKET;

@Component
public class PlaylistTracksGetRequest extends BaseGetRequest{
    private final String PATH = "playlists";
    private final String PATH_END = "tracks";
    public Response playlistTracksGetResponse(String id, Optional<Integer> offset, Optional<Integer> limit) {
        try {
            String parameters = String.format("%s/%s/%s?market=%s&offset=%d&limit=%d", PATH, id, PATH_END, MARKET, offset.orElse(0), limit.orElse(20));
            Response response = client.newCall(this.spotifyApiGetRequest(null, parameters)).execute();
            return this.validateResponse(response, parameters);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
