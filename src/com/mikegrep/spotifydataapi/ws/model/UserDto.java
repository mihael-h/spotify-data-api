package com.mikegrep.spotifydataapi.ws.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.util.List;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserDto {

    private String display_name;
    private ExternalUrlsDto externalUrls;
    private int followers_count;
    private String id;
    private String type;
    private String uri;
    private List<ImageDto> images;
    private List<PlaylistDto> playlists;

}
