package com.mikegrep.spotifydataapi.ws.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class PlaylistTracksDto {

    private String added_at;
    private AddedByDto added_by;
    private boolean is_local;
    private TrackDto track;
}
