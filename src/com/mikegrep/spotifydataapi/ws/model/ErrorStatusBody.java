package com.mikegrep.spotifydataapi.ws.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;
@AllArgsConstructor
@Getter
public class ErrorStatusBody {

    private String status;
    private String description;
}
