package com.mikegrep.spotifydataapi.ws.model.responses;

import lombok.Getter;

import java.util.List;

@Getter
public class Artist {
    public ExternalUrls external_urls;
    public String href;
    public String id;
    public String name;
    public String type;
    public String uri;
    public Followers followers;
    public List<String> genres;
    public List<Image> images;
    public int popularity;
    public int limit;
    public String next;
    public int offset;
    public String previous;
    public int total;
    public List<Item> items;

}
