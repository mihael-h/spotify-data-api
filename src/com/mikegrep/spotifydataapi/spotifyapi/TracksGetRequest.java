package com.mikegrep.spotifydataapi.spotifyapi;

import com.mikegrep.spotifydataapi.util.Helper;
import okhttp3.Response;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Set;

import static com.mikegrep.spotifydataapi.util.Constants.MARKET;
@Component
public class TracksGetRequest extends BaseGetRequest {
    private final String PATH = "tracks";
    public Response tracksGetResponse(Set<String> ids) {
        String idsParameter = Helper.getMultipleParameter(ids);
        try {
            String parameters = String.format("%s?ids=%s&market=%s", PATH, idsParameter, MARKET);
            Response response = client.newCall(spotifyApiGetRequest(null, parameters)).execute();
            return this.validateResponse(response, parameters);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
