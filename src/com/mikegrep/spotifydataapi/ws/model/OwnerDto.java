package com.mikegrep.spotifydataapi.ws.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.mikegrep.spotifydataapi.ws.model.responses.ExternalUrls;
import com.mikegrep.spotifydataapi.ws.model.responses.Followers;
import lombok.*;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OwnerDto {

    public ExternalUrls external_urls;
    public Followers followers;
    public String id;
    //public String type;
    public String uri;
    public String display_name;
}
