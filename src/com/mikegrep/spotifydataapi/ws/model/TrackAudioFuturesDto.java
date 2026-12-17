package com.mikegrep.spotifydataapi.ws.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class TrackAudioFuturesDto {

    public double acousticness;
    public double danceability;
    public int duration_ms;
    public double energy;
    public String id;
    public double instrumentalness;
    public int key;
    public double liveness;
    public double loudness;
    public int mode;
    public double speechiness;
    public double tempo;
    public int time_signature;
    public String type;
    public String uri;
    public double valence;
}
