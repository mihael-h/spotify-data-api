package com.mikegrep.spotifydataapi.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mikegrep.spotifydataapi.converter.PlaylistConverter;
import com.mikegrep.spotifydataapi.spotifyapi.PlaylistGetRequest;
import com.mikegrep.spotifydataapi.spotifyapi.PlaylistTracksGetRequest;
import com.mikegrep.spotifydataapi.util.Helper;
import com.mikegrep.spotifydataapi.util.RestPreconditions;
import com.mikegrep.spotifydataapi.ws.model.responses.Item;
import com.mikegrep.spotifydataapi.ws.model.responses.Tracks;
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
@RequestMapping(value = "/playlists")
public class PlaylistController {

    private final PlaylistGetRequest playlistGetRequest;
    private final PlaylistTracksGetRequest playlistTracksGetRequest;
    private final PlaylistConverter playlistConverter;
    private ObjectMapper mapper;


    public PlaylistController(PlaylistGetRequest playlistGetRequest, PlaylistTracksGetRequest playlistTracksGetRequest, PlaylistConverter playlistConverter) {
        this.playlistGetRequest = playlistGetRequest;
        this.playlistTracksGetRequest = playlistTracksGetRequest;
        this.playlistConverter = playlistConverter;
        this.mapper = Helper.getMapper();
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<Object> getPlaylist(@PathVariable("id") String id) throws IOException {
        Response response = playlistGetRequest.playlistGetResponse(id);

        Item playlist = mapper.readValue(response.body().string(), Item.class);
        Object playlistDto = RestPreconditions.checkFound(playlistConverter.toPlaylistDto(playlist));

        return ResponseEntity.ok(playlistDto);

    }

    @GetMapping(path = "/{id}/tracks")
    public ResponseEntity<Object> getPlaylistTracks(@PathVariable("id") String id, @RequestParam("offset") Optional<Integer> offset, @RequestParam("limit") Optional<Integer> limit) throws IOException {
        Response response = playlistTracksGetRequest.playlistTracksGetResponse(id, offset, limit);

        Tracks tracks = mapper.readValue(response.body().string(), Tracks.class);
        Object playlistTracksDto = RestPreconditions.checkFound(playlistConverter.toPlaylistTracksDto(tracks));

        return ResponseEntity.ok(playlistTracksDto);
    }

}
