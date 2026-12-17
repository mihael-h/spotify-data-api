# Spotify Data API

## What is it?
This repository hold a Java based RestAPI that fetch data form Spotify RestAPI and return simplified response.

## Short Info
1. All requests are `GET` as we only fetch data from Spotify. They are located at -> `src/../spotifyapi/` package. All of them use `BaseGetRequest.java` that is responsible for  authorization to the Spotify API.
It holds 3 methods as two of them are:

<details>
  <summary>Get Access Token</summary>

  ```java
 
  protected void getAccessToken() {
        String responseBody;
        ObjectMapper mapper = new ObjectMapper();
        RequestBody requestBody = new FormEncodingBuilder()
                .addEncoded("grant_type", "client_credentials")
                .addEncoded("client_id", CLIENT_ID)
                .addEncoded("client_secret", CLIENT_SECRET)
                .build();
```

</details>


<details>
  <summary>Request Access Token if expired</summary>

  ```java

protected Response validateResponse(Response response, String parameters) {
        if(response.code() == HttpURLConnection.HTTP_UNAUTHORIZED) {
            System.out.println("UNAUTHORIZED");
            getAccessToken();
            try {
                return client.newCall(this.spotifyApiGetRequest(null, parameters)).execute();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else {
            return response;
        }
```
</details>


2. We use envirument variables:

| Variable    | Purpose                                                                                    |
| -------- |--------------------------------------------------------------------------------------------|
| `X_AUTH`  | Internal security mechanism variable that should be in every request as Header `X-Authorization` |
| `CLIENT_ID` | Spotify Developer Accouny Clinet id                                                        |
| `CLIENT_SECRET`    | Spotify Developet Account Client secret                                                    |

3. There is Constants file. ( They are descriptive but here is the list)

| Constant    | Purpose                                            |
| -------- |----------------------------------------------------|
| `ARTIST_ALBUMS_GROUP`  | Spotify API song groups                            |
| `SEARCH_TYPE_PARAMETERS` | Search query for the asset from Spotify (eg. song) |
| `AVAILABLE_MARKETS`    | The market from who will be pulled the data        |
| `MARKET` | The default market                                 |
| `CATMARKETEGORIES_MAP` | The given music genre and his Spotify id.          |

## Closing part
Basically set the environment variables and start using the requests from the controller package and build amazing app with the provided responses.

You can even use the Dockerfile to deploy it somewhere.

