package com.mikegrep.spotifydataapi.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mikegrep.spotifydataapi.converter.TrackConverter;
import com.mikegrep.spotifydataapi.spotifyapi.TracksGetRequest;
import com.mikegrep.spotifydataapi.util.Helper;
import com.mikegrep.spotifydataapi.util.RestPreconditions;
import com.mikegrep.spotifydataapi.ws.model.responses.Item;
import com.mikegrep.spotifydataapi.ws.model.responses.NestedListWrapper;
import okhttp3.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.IOException;
import java.util.List;
import java.util.Set;

@Controller
@RequestMapping(value = "/tracks")
public class TrackController {

    private final TracksGetRequest tracksGetRequest;
    private final TrackConverter trackConverter;
    private ObjectMapper mapper;

    public TrackController(TracksGetRequest tracksGetRequest, TrackConverter trackConverter) {
        this.tracksGetRequest = tracksGetRequest;
        this.trackConverter = trackConverter;
        this.mapper = Helper.getMapper();
    }


    @GetMapping
    public ResponseEntity<Object> getTracks(@RequestParam("ids") Set<String> ids) throws IOException {
        Response response = tracksGetRequest.tracksGetResponse(ids);

        List<Item> tracks = mapper.readValue(response.body().string(), NestedListWrapper.class).getItems();
        Object trackDtoList = RestPreconditions.checkFound(trackConverter.toTracksDto(tracks));

        return ResponseEntity.ok(trackDtoList);
    }
}
