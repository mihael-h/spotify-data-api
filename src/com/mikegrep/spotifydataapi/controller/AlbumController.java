package com.mikegrep.spotifydataapi.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mikegrep.spotifydataapi.converter.AlbumConverter;
import com.mikegrep.spotifydataapi.spotifyapi.AlbumGetRequest;
import com.mikegrep.spotifydataapi.spotifyapi.AlbumNewReleaseGetRequest;
import com.mikegrep.spotifydataapi.spotifyapi.AlbumTracksGetRequest;
import com.mikegrep.spotifydataapi.util.Constants;
import com.mikegrep.spotifydataapi.util.Helper;
import com.mikegrep.spotifydataapi.util.RestPreconditions;
import com.mikegrep.spotifydataapi.ws.model.AlbumDto;
import com.mikegrep.spotifydataapi.ws.model.ErrorStatusBody;
import com.mikegrep.spotifydataapi.ws.model.responses.Album;
import com.mikegrep.spotifydataapi.ws.model.responses.AlbumWrapper;
import com.mikegrep.spotifydataapi.ws.model.responses.Albums;
import com.mikegrep.spotifydataapi.ws.model.responses.Tracks;
import okhttp3.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping(value = "/albums")
public class AlbumController {

    private final AlbumConverter albumConverter;
    private final AlbumGetRequest albumGetRequest;
    private final AlbumTracksGetRequest albumTracksGetRequest;
    private final AlbumNewReleaseGetRequest albumNewReleaseGetRequest;
    private ObjectMapper mapper;

    public AlbumController(AlbumConverter albumConverter, AlbumGetRequest albumGetRequest, AlbumTracksGetRequest albumTracksGetRequest, AlbumNewReleaseGetRequest albumNewReleaseGetRequest) {
        this.albumConverter = albumConverter;
        this.albumGetRequest = albumGetRequest;
        this.albumTracksGetRequest = albumTracksGetRequest;
        this.albumNewReleaseGetRequest = albumNewReleaseGetRequest;
        this.mapper = Helper.getMapper();
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<Object> getAlbum(@PathVariable("id") String id) throws IOException {
        Response response = albumGetRequest.albumGetResponse(id);

        Album album = mapper.readValue(response.body().string(), Album.class);
        Object albumDto = RestPreconditions.checkFound(albumConverter.toAlbumDto(album));

        return ResponseEntity.ok(albumDto);
    }

    @GetMapping(path = "/{id}/tracks")
    public ResponseEntity<Object> getAlbumTracks(@PathVariable("id") String id, @RequestParam("limit") int limit) throws IOException {
        Response response = albumTracksGetRequest.albumGetResponse(id, limit);

        Tracks tracks = mapper.readValue(response.body().string(), Tracks.class);
        Object albumTracksDto = RestPreconditions.checkFound(albumConverter.toAlbumTracksDto(tracks));

        return ResponseEntity.ok(albumTracksDto);
    }

    @GetMapping(path = "/browse/new-releases")
    public ResponseEntity<Object> getAlbumNewReleases(@RequestParam("limit") Optional<Integer> limit, @RequestParam("offset") Optional<Integer> offset) throws IOException {
        Response response = albumNewReleaseGetRequest.albumGetResponse(limit, offset);

        Albums albums = mapper.readValue(response.body().string(), AlbumWrapper.class).getAlbums();
        List<AlbumDto> albumsNewReleasesDto = albumConverter.toAlbumsNewReleasesDto(albums);

        return ResponseEntity.ok(albumsNewReleasesDto);
    }
}
