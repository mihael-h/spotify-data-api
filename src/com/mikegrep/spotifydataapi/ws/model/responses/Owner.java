package com.mikegrep.spotifydataapi.ws.model.responses;

import lombok.Getter;

@Getter
public class Owner {
    public ExternalUrls external_urls;
    public Followers followers;
    public String href;
    public String id;
    public String type;
    public String uri;
    public String display_name;
}
