package com.mikegrep.spotifydataapi.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mikegrep.spotifydataapi.converter.ShowConverter;
import com.mikegrep.spotifydataapi.spotifyapi.ShowEpisodesGetRequest;
import com.mikegrep.spotifydataapi.spotifyapi.ShowGetRequest;
import com.mikegrep.spotifydataapi.util.Helper;
import com.mikegrep.spotifydataapi.util.RestPreconditions;
import com.mikegrep.spotifydataapi.ws.model.responses.Item;
import com.mikegrep.spotifydataapi.ws.model.responses.Shows;
import okhttp3.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.IOException;
import java.util.Optional;

@Controller
@RequestMapping(value = "/shows")
public class ShowController {
    private final ShowEpisodesGetRequest showEpisodesGetRequest;
    private final ShowGetRequest showGetRequest;
    private final ShowConverter showConverter;
    private ObjectMapper mapper;

    public ShowController(ShowEpisodesGetRequest showEpisodesGetRequest, ShowGetRequest showGetRequest, ShowConverter showConverter) {
        this.showEpisodesGetRequest = showEpisodesGetRequest;
        this.showGetRequest = showGetRequest;
        this.showConverter = showConverter;
        this.mapper = Helper.getMapper();
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<Object> getShow(@PathVariable("id") String id) throws IOException {
        Response response = showGetRequest.showGetResponse(id);

        Item item = mapper.readValue(response.body().string(), Item.class);
        Object showDto = RestPreconditions.checkFound(showConverter.toShowDto(item));

        return ResponseEntity.ok(showDto);
    }

    @GetMapping(path = "/{id}/episodes")
    public ResponseEntity<Object> getShowEpisodes(@PathVariable("id") String id, @RequestParam("limit") Optional<Integer> limit, Optional<Integer> offset) throws IOException {
        Response response = showEpisodesGetRequest.showEpisodesGetResponse(id, limit, offset);

        Shows shows = mapper.readValue(response.body().string(), Shows.class);
        Object showEpisodesDto = RestPreconditions.checkFound(showConverter.toShowEpisodesDto(shows));

        return ResponseEntity.ok(showEpisodesDto);
    }
}
