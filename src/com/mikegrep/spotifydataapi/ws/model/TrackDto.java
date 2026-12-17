package com.mikegrep.spotifydataapi.ws.model;

import com.fasterxml.jackson.annotation.*;
import com.mikegrep.spotifydataapi.ws.model.responses.ExternalUrls;
import lombok.*;

import java.util.List;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TrackDto extends Data{

    private String uri;
    private String id;
    private String name;
    private List<ArtistDto> artists;
    private int duration_ms;
    private AlbumDto album;

    private Boolean explicit;
    @JsonInclude(JsonInclude.Include.NON_DEFAULT)
    private int disc_number;
    @JsonInclude(JsonInclude.Include.NON_DEFAULT)
    private int track_number;
    private String type;
    private String preview_url;
    @JsonProperty(value = "is_local")
    private Boolean isLocal;
    @JsonProperty(value = "is_playable")
    private Boolean isPlayable;
    private ExternalUrls external_urls;
    private ExternalIdsDto external_ids;

    public TrackDto(String id, String name, String uri, String type, int duration_ms) {
        this.id = id;
        this.name = name;
        this.uri = uri;
        this.type = type;
        this.duration_ms = duration_ms;
    }



}
