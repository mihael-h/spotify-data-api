package com.mikegrep.spotifydataapi.ws.model.responses;

import lombok.Getter;

@Getter
public class ResumePoint {
    public boolean fully_played;
    public int resume_position_ms;
}
