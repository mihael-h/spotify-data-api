package com.mikegrep.spotifydataapi.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mikegrep.spotifydataapi.converter.EpisodeConverter;
import com.mikegrep.spotifydataapi.spotifyapi.EpisodeGetRequest;
import com.mikegrep.spotifydataapi.util.Helper;
import com.mikegrep.spotifydataapi.util.RestPreconditions;
import com.mikegrep.spotifydataapi.ws.model.responses.Item;
import okhttp3.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.io.IOException;

@Controller
@RequestMapping(value = "/episodes")
public class EpisodeController {

    private final EpisodeGetRequest episodeGetRequest;
    private final EpisodeConverter episodeConverter;
    private ObjectMapper mapper;

    public EpisodeController(EpisodeGetRequest episodeGetRequest, EpisodeConverter episodeConverter) {
        this.episodeGetRequest = episodeGetRequest;
        this.episodeConverter = episodeConverter;
        this.mapper = Helper.getMapper();
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<Object> getEpisode(@PathVariable("id") String id) throws IOException {
        Response response = episodeGetRequest.episodeGetResponse(id);

        Item item = mapper.readValue(response.body().string(), Item.class);
        Object episodeDto = RestPreconditions.checkFound(episodeConverter.toEpisodeDto(item));

        return ResponseEntity.ok(episodeDto);
    }
}
