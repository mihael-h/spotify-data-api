package com.mikegrep.spotifydataapi.ws.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.mikegrep.spotifydataapi.ws.model.responses.Owner;
import lombok.*;

import java.util.List;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class ArtistDto extends Data {

    private String uri;
    private String id;
    private String name;
    private Owner owner;
    private String labelTest;

    private List<ImageDto> images;
    private ExternalUrlsDto external_urls;

    @JsonInclude(JsonInclude.Include.NON_DEFAULT)
    public FollowersDto followers;
    @JsonInclude(JsonInclude.Include.NON_DEFAULT)
    public List<String> genres;
    @JsonInclude(JsonInclude.Include.NON_DEFAULT)
    public int popularity;
    @JsonInclude(JsonInclude.Include.NON_DEFAULT)
    public String type;

    public ArtistDto(String uri, String name) {
        this.uri = uri;
        this.name = name;
    }


}
