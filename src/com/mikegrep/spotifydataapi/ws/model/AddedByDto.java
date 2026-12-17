package com.mikegrep.spotifydataapi.ws.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class AddedByDto {

    public ExternalUrlsDto external_urls;
    public FollowersDto followers;
    public String href;
    public String id;
    public String type;
    public String uri;
}