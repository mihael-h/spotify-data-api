package com.mikegrep.spotifydataapi.ws.model.responses;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

import java.util.List;

@Getter
public class Album {
    public String album_type;
    public int total_tracks;
    public List<String> available_markets;
    public ExternalUrls external_urls;
    @JsonProperty("url")
    public String href;
    public String id;
    public List<Image> images;
    public String name;
    public String release_date;
    public String release_date_precision;
    public Restrictions restrictions;
    public String type;
    public String uri;
    public List<Copyright> copyrights;
    public ExternalIds external_ids;
    public List<String> genres;
    public String label;
    public int popularity;
    public String album_group;
    public List<Artist> artists;
    public Tracks tracks;

}
