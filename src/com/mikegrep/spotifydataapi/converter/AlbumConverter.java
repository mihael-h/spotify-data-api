package com.mikegrep.spotifydataapi.converter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mikegrep.spotifydataapi.util.Helper;
import com.mikegrep.spotifydataapi.ws.model.*;
import com.mikegrep.spotifydataapi.ws.model.responses.Album;
import com.mikegrep.spotifydataapi.ws.model.responses.Albums;
import com.mikegrep.spotifydataapi.ws.model.responses.Item;
import com.mikegrep.spotifydataapi.ws.model.responses.Tracks;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class AlbumConverter {

    private ObjectMapper mapper = Helper.getMapper();
    public AlbumDto toAlbumDto(Album album) {
        List<ArtistDto> artistDtoLists = new ArrayList<>();
        List<TrackDto> trackDtoList = new ArrayList<>();

        if(album.getId() == null) {
            return null;
        }
        album.getArtists().stream().forEach(x -> artistDtoLists.add(ArtistDto.builder()
                .external_urls(mapper.convertValue(x.getExternal_urls(), ExternalUrlsDto.class))
                .id(x.getId())
                .name(x.getName())
                .uri(x.getUri())
                .build()));

        album.getTracks().getItems().stream().forEach(x -> trackDtoList.add(TrackDto.builder()
                .id(x.getId())
                .type(x.getType())
                .disc_number(x.getDisc_number())
                .preview_url(x.getPreview_url())
                .track_number(x.getTrack_number())
                .explicit(x.isExplicit())
                .isLocal(x.is_local())
                .external_urls(x.getExternal_urls())
                .duration_ms(x.getDuration_ms())
                .uri(x.getUri())
                .artists(x.getArtists().stream().map(n -> mapper.convertValue(n, ArtistDto.class)).collect(Collectors.toList()))
                .name(x.getName())
                .build()));

        return AlbumDto.builder()
                .id(album.getId())
                .name(album.getName())
                .uri(album.getUri())
                .images(album.getImages().stream().map(x -> mapper.convertValue(x, ImageDto.class)).collect(Collectors.toList()))
                .release_date(album.getRelease_date())
                .artists(artistDtoLists)
                .copyrights(album.getCopyrights().stream().map(x -> mapper.convertValue(x, CopyrightDto.class)).collect(Collectors.toList()))
                .label(album.getLabel())
                .album_type(album.getType())
                .external_ids(mapper.convertValue(album.getExternal_ids(), ExternalIdsDto.class))
                .external_urls(mapper.convertValue(album.getExternal_urls(), ExternalUrlsDto.class))
                .popularity(album.getPopularity())
                .genres(album.getGenres())
                .tracks(trackDtoList)
                .album_group(album.getAlbum_group())
                .build();
    }

    public List<TrackDto> toAlbumTracksDto(Tracks tracks) {
        List<TrackDto> trackDtoList;
        List<Item> items = tracks.getItems();

        trackDtoList = items != null ? items.stream().map(x -> TrackDto.builder()
                .uri(x.getUri())
                .name(x.getName())
                .explicit(x.isExplicit())
                .id(x.getId())
                .track_number(x.getTrack_number())
                .disc_number(x.getDisc_number())
                .duration_ms(x.getDuration_ms())
                .artists(x.getArtists().stream().map(y -> new ArtistDto(y.getUri(), y.getName())).collect(Collectors.toList()))
                .build()).collect(Collectors.toList()) : null;

        return trackDtoList;
    }

    public List<AlbumDto> toAlbumsNewReleasesDto(Albums albums) {
        List<AlbumDto> albumDtoList;
        List<Item> items = albums.getItems();
        albumDtoList = items != null ?  items.stream().map(x -> AlbumDto.builder()
                .album_type(x.getAlbum_type())
                .total_tracks(x.getTotal_tracks())
                .name(x.getName())
                .uri(x.getUri())
                .id(x.getId())
                .release_date(x.getRelease_date())
                .release_date_precision(x.getRelease_date_precision())
                .album_group(x.getAlbum_group())
                .artists(x.getArtists().stream().map(y -> new ArtistDto(y.getUri(), y.getName())).collect(Collectors.toList()))
                .build()).collect(Collectors.toList()) : null;

        return albumDtoList;
    }
}
