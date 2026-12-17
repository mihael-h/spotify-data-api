package com.mikegrep.spotifydataapi.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mikegrep.spotifydataapi.converter.ArtistConverter;
import com.mikegrep.spotifydataapi.spotifyapi.*;
import com.mikegrep.spotifydataapi.util.Constants;
import com.mikegrep.spotifydataapi.util.Helper;
import com.mikegrep.spotifydataapi.util.RestPreconditions;
import com.mikegrep.spotifydataapi.ws.model.ErrorStatusBody;
import com.mikegrep.spotifydataapi.ws.model.responses.*;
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
import java.util.Set;

@Controller
@RequestMapping(value = "/artists")
public class ArtistController {

    private final ArtistGetRequest artistGetRequest;
    private final MultipleArtistGetRequest multipleArtistGetRequest;
    private final ArtistAlbumsGetRequest artistAlbumsGetRequest;
    private final ArtistTopTracksRequest artistTopTracksRequest;
    private final ArtistConverter artistConverter;
    private ObjectMapper mapper;


    public ArtistController(ArtistGetRequest artistGetRequest, MultipleArtistGetRequest multipleArtistGetRequest, ArtistAlbumsGetRequest artistAlbumsGetRequest, ArtistTopTracksRequest artistTopTracksRequest, ArtistConverter artistConverter) {
        this.artistGetRequest = artistGetRequest;
        this.multipleArtistGetRequest = multipleArtistGetRequest;
        this.artistAlbumsGetRequest = artistAlbumsGetRequest;
        this.artistTopTracksRequest = artistTopTracksRequest;
        this.artistConverter = artistConverter;
        this.mapper = Helper.getMapper();
    }


    @GetMapping(path = "/{id}")
    public ResponseEntity<Object> getArtist(@PathVariable("id") String id) throws IOException {
        Response response = artistGetRequest.artistGetResponse(id);

        Artist artist = mapper.readValue(response.body().string(), Artist.class);
        Object artistDto = RestPreconditions.checkFound(artistConverter.toArtistDto(artist));

        return ResponseEntity.ok(artistDto);
    }

    @GetMapping
    public ResponseEntity<Object> getMultipleArtists(@RequestParam Set<String> ids) throws IOException {
        if (ids.size() > 5) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorStatusBody(HttpStatus.BAD_REQUEST.getReasonPhrase(), "Too many ids"));
        }
        Response response = multipleArtistGetRequest.artistGetResponse(ids);

        List<Artist> artists = mapper.readValue(response.body().string(), ArtistsWrapper.class).getArtists();
        Object multipleArtistDto = RestPreconditions.checkFound(artistConverter.toMultipleArtistDto(artists));

        return ResponseEntity.ok(multipleArtistDto);
    }


    @GetMapping(path = "/{id}/albums")
    public ResponseEntity<Object> getArtistDiscography(@PathVariable("id") String id, @RequestParam("group") String group, @RequestParam("limit") Optional<Integer> limit, @RequestParam("offset") Optional<Integer> offset) throws IOException {
        if (!Constants.ARTIST_ALBUMS_GROUP.contains(group)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorStatusBody(HttpStatus.BAD_REQUEST.getReasonPhrase(), "Wrong group parameter"));
        }
        Response response = artistAlbumsGetRequest.artistGetDiscographyResponse(id, group, limit, offset);

        Albums albums = mapper.readValue(response.body().string(), Albums.class);
        Object artistsAlbumsDiscographyDto = RestPreconditions.checkFound(artistConverter.toArtistAlbumDto(albums));

        return ResponseEntity.ok(artistsAlbumsDiscographyDto);
    }

    @GetMapping(path = "/{id}/top-tracks")
    public ResponseEntity<Object> getArtistTopTracks(@PathVariable("id") String id) throws IOException {
        Response response = artistTopTracksRequest.artistTopTracksGetResponse(id);

        List<Item> tracks = mapper.readValue(response.body().string(), NestedListWrapper.class).getItems();
        Object trackDtoList = RestPreconditions.checkFound(artistConverter.toArtistTopTracksDto(tracks));

        return ResponseEntity.ok(trackDtoList);
    }

}
