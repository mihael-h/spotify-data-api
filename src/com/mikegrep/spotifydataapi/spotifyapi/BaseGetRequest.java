package com.mikegrep.spotifydataapi.spotifyapi;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mikegrep.spotifydataapi.OkHttpConfig;
import com.mikegrep.spotifydataapi.ws.model.TokenResponse;
import io.github.cdimascio.dotenv.Dotenv;
import okhttp3.*;
import org.springframework.context.annotation.Description;

import java.io.IOException;
import java.net.HttpURLConnection;

public abstract class BaseGetRequest {
    private final Dotenv dotenv = Dotenv.load();
    private final static String BASE_URL = "https://api.spotify.com/v1";
    protected OkHttpClient client = new OkHttpConfig().OkHttpClient();
    protected static String token;
    private final String CLIENT_ID = dotenv.get("CLIENT_ID");
    private final String CLIENT_SECRET = dotenv.get("CLIENT_SECRET");
    private final String PATH = "token";

    protected void getAccessToken() {
        String responseBody;
        ObjectMapper mapper = new ObjectMapper();
        RequestBody requestBody = new FormBody.Builder()
                .addEncoded("grant_type", "client_credentials")
                .addEncoded("client_id", CLIENT_ID)
                .addEncoded("client_secret", CLIENT_SECRET)
                .build();

        try {
            Response response = client.newCall(new Request.Builder().url("https://accounts.spotify.com/api/" + PATH).method("POST", requestBody).build()).execute();
            responseBody = response.body().string();
            if (response.code() == 200) {
                response.body().close();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        TokenResponse tokenResponse = null;
        try {
            tokenResponse = mapper.readValue(responseBody, TokenResponse.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        token = tokenResponse.getAccessToken();
    }


    protected static Request spotifyApiGetRequest(RequestBody requestBody, String path) {
        Headers headers = new Headers.Builder()
                .add("Authorization", String.format("Bearer %s", token))
                .build();

        return new Request.Builder().url(BASE_URL + "/" + path).headers(headers).method("GET", requestBody).build();
    }

    @Description(value = "Gets access token if the request is UNAUTHORIZED and execute request again.")
    protected Response validateResponse(Response response, String path) {
        if (response.code() == HttpURLConnection.HTTP_UNAUTHORIZED) {
            getAccessToken();
            try {
                return client.newCall(spotifyApiGetRequest(null, path)).execute();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else {
            return response;
        }
    }
}
