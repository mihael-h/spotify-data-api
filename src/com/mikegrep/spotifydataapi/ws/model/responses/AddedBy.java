package com.mikegrep.spotifydataapi.ws.model.responses;

import lombok.Getter;

@Getter
public class AddedBy {

    public ExternalUrls external_urls;
    public Followers followers;
    public String href;
    public String id;
    public String type;
    public String uri;
}
