package com.mikegrep.spotifydataapi.spotifyapi;

import com.mikegrep.spotifydataapi.util.Helper;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Set;
import okhttp3.Response;
import static com.mikegrep.spotifydataapi.util.Constants.MARKET;

@Component
public class SearchGetRequest extends BaseGetRequest {

    private final String PATH = "search";

    public Response searchGetResponse(String query, Set<String> types, int limitSearchResults, int offset) {
        String typeParam = Helper.getMultipleParameter(types);

        try {
            String parameters = String.format("%s?q=%s&type=%s&market=%s&offset=%d&limit=%d", PATH, query, typeParam, MARKET, offset, limitSearchResults);
            Response response = client.newCall(this.spotifyApiGetRequest(null, parameters)).execute();
            return this.validateResponse(response, parameters);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
