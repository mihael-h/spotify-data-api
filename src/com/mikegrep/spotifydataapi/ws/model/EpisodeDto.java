package com.mikegrep.spotifydataapi.ws.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.mikegrep.spotifydataapi.ws.model.responses.Restrictions;
import lombok.*;

import java.util.List;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class EpisodeDto extends Data {

    private String uri;
    private String id;
    private String name;
    private String description;
    private String html_description;
    private ExternalUrlsDto external_urls;
    private Boolean is_externally_hosted;
    private List<ImageDto> images;
    private int duration_ms;
    private Boolean explicit;
    private String release_date;
    private String release_date_precision;
    private Boolean is_playable;
    private List<String> languages;
    private Restrictions restrictions;
    private String audio_preview_url;
    private String media_type;
    private ShowDto show;

    public EpisodeDto(String id, String name, String uri, String description) {
        this.id = id;
        this.name = name;
        this.uri = uri;
        this.description = description;
    }

}
