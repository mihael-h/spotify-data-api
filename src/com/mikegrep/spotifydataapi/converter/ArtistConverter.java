package com.mikegrep.spotifydataapi.converter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mikegrep.spotifydataapi.util.Helper;
import com.mikegrep.spotifydataapi.ws.model.*;
import com.mikegrep.spotifydataapi.ws.model.responses.Albums;
import com.mikegrep.spotifydataapi.ws.model.responses.Artist;
import com.mikegrep.spotifydataapi.ws.model.responses.Item;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class ArtistConverter {
    private ObjectMapper mapper = Helper.getMapper();

    public ArtistDto toArtistDto(Artist artist) {

        return artist.getUri() != null ? ArtistDto.builder()
                .uri(artist.getUri())
                .name(artist.getName())
                .id(artist.getId())
                .followers(new FollowersDto(artist.getFollowers().getHref(), artist.getFollowers().getTotal()))
                .genres(artist.getGenres())
                .popularity(artist.getPopularity())
                .type(artist.getType())
                .images(artist.getImages().stream().map(x -> mapper.convertValue(x, ImageDto.class)).collect(Collectors.toList()))
                .external_urls(mapper.convertValue(artist.getExternal_urls(), ExternalUrlsDto.class))
                .build() : null;
    }

    public List<ArtistDto> toMultipleArtistDto(List<Artist> artists) {
        List<ArtistDto> artistDtoList = new ArrayList<>();

        artists.stream().forEach(x -> artistDtoList.add(x != null ? ArtistDto.builder()
                .uri(x.getUri())
                .name(x.getName())
                .id(x.getId())
                .followers(new FollowersDto(x.getFollowers().getHref(), x.getFollowers().getTotal()))
                .genres(x.getGenres())
                .popularity(x.getPopularity())
                .type(x.getType())
                .images(x.getImages().stream().map(y -> mapper.convertValue(y, ImageDto.class)).collect(Collectors.toList()))
                .external_urls(mapper.convertValue(x.getExternal_urls(), ExternalUrlsDto.class))
                .build() : null));

        return artistDtoList;
    }

    public List<ArtistAlbumDto> toArtistAlbumDto(Albums albums) {

        List<Item> items = albums.getItems();
        return items != null ? items.stream().collect(Collectors.groupingBy(Item::getName)).values().stream()
                .map(x -> x.stream().map(y -> mapper.convertValue(y, AlbumDto.class)).collect(Collectors.toList()))
                .map(j -> ArtistAlbumDto.builder()
                        .releases(j)
                        .build()).collect(Collectors.toList()) : null;
    }

    public List<TrackDto> toArtistTopTracksDto(List<Item> tracks) {
        return tracks != null ? tracks.stream().map(x -> mapper.convertValue(x, TrackDto.class)).collect(Collectors.toList()) : null;
    }

    public List<ArtistDto> toArtistRelated(List<Item> artists) {
        return artists != null ? artists.stream().map(x -> mapper.convertValue(x, ArtistDto.class)).collect(Collectors.toList()) : null;
    }

}
