package com.mikegrep.spotifydataapi.ws.model.responses;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

import java.util.List;

@Getter
public class Item {
    public Album album;
    public List<Artist> artists;
    public List<String> available_markets;
    public int disc_number;
    public int duration_ms;
    public boolean explicit;
    public ExternalIds external_ids;
    public ExternalUrls external_urls;
    public String href;
    public String id;
    public boolean is_playable;
    public LinkedFrom linked_from;
    public Restrictions restrictions;
    public String name;
    public int popularity;
    public String preview_url;
    public int track_number;
    public String type;
    public String uri;
    public boolean is_local;
    public Followers followers;
    public String display_name;
    public List<String> genres;
    public List<Image> images;
    public String album_type;
    public int total_tracks;
    public String release_date;
    public String release_date_precision;
    public List<Copyright> copyrights;
    public String label;
    public String album_group;
    public boolean collaborative;
    public String description;
    public Owner owner;
    @JsonProperty("public")
    public boolean mypublic;
    public String snapshot_id;
    public Tracks tracks;
    public String html_description;
    public boolean is_externally_hosted;
    public List<String> languages;
    public String media_type;
    public String publisher;
    public int total_episodes;
    public String audio_preview_url;
    public String language;
    public ResumePoint resume_point;
    public List<Author> authors;
    public String edition;
    public List<Narrator> narrators;
    public int total_chapters;
    public Track track;
    public String added_at;
    public AddedBy added_by;
    public Item show;
    public Episodes episodes;


}
