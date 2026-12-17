package com.mikegrep.spotifydataapi.ws.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.List;
@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class AlbumDto extends Data {


    private String uri;
    private String id;
    private List<ImageDto> images;
    private String name;
    private String release_date;
    private List<ArtistDto> artists;
    private String album_type;
    private List<CopyrightDto> copyrights;
    private String label;
    private ExternalIdsDto external_ids;
    @JsonInclude(JsonInclude.Include.NON_DEFAULT)
    private int popularity;
    @JsonProperty("tracks")
    private List<TrackDto> tracks;
    private ExternalUrlsDto external_urls;
    private List<String> genres;
    @JsonInclude(JsonInclude.Include.NON_DEFAULT)
    public int total_tracks;
    public String release_date_precision;
    public String album_group;



    public AlbumDto(String id, String uri, String name, List<ImageDto> images) {
        this.uri = uri;
        this.name = name;
        this.images = images;
    }




}
