package com.mikegrep.spotifydataapi.ws.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.mikegrep.spotifydataapi.ws.model.responses.ExternalUrls;
import lombok.*;

import java.util.List;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class PlaylistDto extends Data {

    private String uri;
    private String id;
    private String name;
    public String description;
    private String href;

    private List<ImageDto> images;
    private OwnerDto owner;
    private List<TrackDto> tracks;
    private List<EpisodeDto> episodes;
    private String type;
    private Boolean collaborative;
    @JsonProperty("public")
    private Boolean isPublic;
    private ExternalUrls external_urls;
    private FollowersDto followers;
    private Integer total_tracks;

    public PlaylistDto(String id, String description, boolean collaborative, OwnerDto owner, ExternalUrls external_urls, String name, String uri, int totalTracks, List<ImageDto> images) {
        this.id = id;
        this.description = description;
        this.collaborative = collaborative;
        this.owner = owner;
        this.external_urls = external_urls;
        this.name = name;
        this.uri = uri;
        this.total_tracks = totalTracks;
        this.images = images;
    }

    public PlaylistDto(String id, String uri, String name, List<ImageDto> images) {
        this.id = id;
        this.uri = uri;
        this.name = name;
        this.images = images;
    }

}
