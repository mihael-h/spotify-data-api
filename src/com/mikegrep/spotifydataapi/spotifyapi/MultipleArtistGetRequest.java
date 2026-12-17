package com.mikegrep.spotifydataapi.spotifyapi;

import com.mikegrep.spotifydataapi.util.Helper;
import okhttp3.Response;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Set;
@Component
public class MultipleArtistGetRequest extends BaseGetRequest{

    private final String PATH = "artists";

    public Response artistGetResponse(Set<String> ids) {
        String idsParameter = Helper.getMultipleParameter(ids);

        try {
            String parameters = String.format("%s?ids=%s", PATH, idsParameter);
            Response response = client.newCall(spotifyApiGetRequest(null, parameters)).execute();
            return this.validateResponse(response, parameters);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
