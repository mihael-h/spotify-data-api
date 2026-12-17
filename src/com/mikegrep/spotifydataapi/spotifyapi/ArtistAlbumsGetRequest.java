package com.mikegrep.spotifydataapi.spotifyapi;

import okhttp3.Response;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Optional;

import static com.mikegrep.spotifydataapi.util.Constants.MARKET;

@Component
public class ArtistAlbumsGetRequest extends BaseGetRequest{
    private final String PATH = "artists";
    private final String PATH_END = "albums";

    public Response artistGetDiscographyResponse(String id, String group, Optional<Integer> limit, Optional<Integer> offset) {
        try {
            String parameters = String.format("%s/%s/%s?market=%s&include_groups=%s&limit=%d&offset=%d", PATH, id, PATH_END, MARKET, group, limit.orElse(20), offset.orElse(0));
            Response response = client.newCall(spotifyApiGetRequest(null, parameters)).execute();
            return this.validateResponse(response, parameters);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
