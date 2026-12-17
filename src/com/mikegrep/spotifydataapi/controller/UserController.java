package com.mikegrep.spotifydataapi.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mikegrep.spotifydataapi.converter.UserConverter;
import com.mikegrep.spotifydataapi.exception.ResourceNotFoundException;
import com.mikegrep.spotifydataapi.spotifyapi.UserPlaylistsGetRequest;
import com.mikegrep.spotifydataapi.spotifyapi.UserProfileGetRequest;
import com.mikegrep.spotifydataapi.util.Helper;
import com.mikegrep.spotifydataapi.util.RestPreconditions;
import com.mikegrep.spotifydataapi.ws.model.responses.Item;
import com.mikegrep.spotifydataapi.ws.model.responses.Playlists;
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
@RequestMapping(value = "/users")
public class UserController {

    private final UserProfileGetRequest userProfileGetRequest;
    private final UserPlaylistsGetRequest userPlaylistsGetRequest;
    private final UserConverter userConverter;
    private ObjectMapper mapper;

    public UserController(UserProfileGetRequest userProfileGetRequest, UserPlaylistsGetRequest userPlaylistsGetRequest, UserConverter userConverter) {
        this.userProfileGetRequest = userProfileGetRequest;
        this.userPlaylistsGetRequest = userPlaylistsGetRequest;
        this.userConverter = userConverter;
        this.mapper = Helper.getMapper();
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<Object> getUserProfile(@PathVariable("id") String id, @RequestParam("limit") Optional<Integer> limit, @RequestParam("offset") Optional<Integer> offset) throws IOException {
        Response response = userProfileGetRequest.userGetResponse(id);

        Item user = mapper.readValue(response.body().string(), Item.class);
        if(user.getId() == null) {
            throw new ResourceNotFoundException();
        }
        Response responsePlaylist = userPlaylistsGetRequest.userPlaylistGetResponse(user.getId(), limit, offset);

        Playlists playlists = mapper.readValue(responsePlaylist.body().string(), Playlists.class);
        Object userDto = RestPreconditions.checkFound(userConverter.toUserPlaylistProfile(user, playlists));

        return ResponseEntity.ok(userDto);
    }
}
