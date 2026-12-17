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
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class ShowDto extends Data {

    private String uri;
    private String id;
    private String name;
    private String description;
    public String html_description;

    private Boolean explicit;
    public Boolean is_externally_hosted;
    public List<String> languages;

    private List<ImageDto> images;
    private Integer total_episodes;
    private String media_type;
    private String publisher;
    private List<CopyrightDto> copyrights;
    private ExternalUrlsDto externalUrls;
    private List<EpisodeDto> episodes;




    public ShowDto(String uri, String id, String name, String description, List<ImageDto> images) {
        this.uri = uri;
        this.id = id;
        this.description = description;
        this.name = name;
        this.images = images;

    }
}
