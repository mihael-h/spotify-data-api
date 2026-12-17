package com.mikegrep.spotifydataapi.converter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mikegrep.spotifydataapi.util.Helper;
import com.mikegrep.spotifydataapi.ws.model.*;
import com.mikegrep.spotifydataapi.ws.model.responses.*;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class SearchConverter {



    public List<SearchBase> toSearchBase(SearchBaseResponse searchBaseResponse, Set<String> types) {
        List<SearchBase> converted = new ArrayList<>();
        ObjectMapper mapper = Helper.getMapper();

        for (String type : types) {
            switch (type) {
                case "artist":
                    Artist artists = searchBaseResponse.getArtists();
                    List<Item> items = artists.getItems();
                    List<ArtistDto> artistDtoList = new ArrayList<>();

                    items.stream().forEach(x -> artistDtoList.add(ArtistDto.builder()
                            .id(x.getId())
                            .uri(x.getUri())
                            .name(x.getName())
                            .images(x.getImages().stream().map(n -> mapper.convertValue(n, ImageDto.class)).collect(Collectors.toList()))
                            .build()));

                    SearchBase build = SearchBase.builder()
                            .totalCount(artists.getTotal())
                            .items(artistDtoList)
                            .build();
                    converted.add(build);
                    break;

                case "album":
                    Albums albums = searchBaseResponse.getAlbums();
                    List<AlbumDto> albumDtoList = new ArrayList<>();

                    albums.getItems().stream().forEach(x -> albumDtoList.add(AlbumDto.builder()
                            .id(x.getId())
                            .name(x.getName())
                            .uri(x.getUri())
                            .release_date(x.getRelease_date())
                            .artists(x.getArtists().stream().map(y -> new ArtistDto(y.getUri(), y.getName())).collect(Collectors.toList()))
                            .images(x.getImages().stream().map(n -> mapper.convertValue(n, ImageDto.class)).collect(Collectors.toList()))
                            .build()));

                    SearchBase build1 = SearchBase.builder()
                            .totalCount(albums.getTotal())
                            .items(albumDtoList)
                            .build();

                    converted.add(build1);
                    break;
                case "playlist":
                    Playlists playlists = searchBaseResponse.getPlaylists();
                    List<Item> items1 = playlists.getItems();
                    List<PlaylistDto> playlistDtoList = new ArrayList<>();

                    items1.stream().forEach(x -> playlistDtoList.add(PlaylistDto.builder()
                            .name(x.getName())
                            .id(x.getId())
                            .uri(x.getUri())
                            .description(x.getDescription())
                            .images(x.getImages().stream().map(y -> new ImageDto(y.getUrl())).collect(Collectors.toList()))
                            .owner(OwnerDto.builder().display_name(x.getOwner().getDisplay_name()).build())
                            .build()));

                    SearchBase build2 = SearchBase.builder()
                            .totalCount(playlists.getTotal())
                            .items(playlistDtoList)
                            .build();
                    converted.add(build2);
                    break;
                case "track":
                    List<TrackDto> trackDtoList = new ArrayList<>();
                    Tracks tracks = searchBaseResponse.getTracks();

                    tracks.getItems().stream().forEach(x -> trackDtoList.add(TrackDto.builder()
                            .id(x.getId())
                            .name(x.getName())
                            .uri(x.getUri())
                            .duration_ms(x.getDuration_ms())
                            .artists(x.getArtists().stream().map(y -> new ArtistDto(y.getUri(), y.getName())).collect(Collectors.toList()))
                            .album(new AlbumDto(x.getId(), x.getAlbum().getUri(), x.getAlbum().getName(),
                                    x.getAlbum().getImages().stream().map(y -> mapper.convertValue(y, ImageDto.class)).collect(Collectors.toList())))
                            .build()
                    ));

                    SearchBase build3 = SearchBase.builder()
                            .totalCount(tracks.getTotal())
                            .items(trackDtoList)
                            .build();

                    converted.add(build3);
                    break;
                case "show":
                    List<ShowDto> showDtoList = new ArrayList<>();
                    Shows shows = searchBaseResponse.getShows();
                    shows.getItems().stream().forEach(x -> showDtoList.add(ShowDto.builder()
                            .id(x.getId())
                            .name(x.getName())
                            .uri(x.getUri())
                            .media_type(x.getMedia_type())
                            .description(x.getDescription())
                            .publisher(x.getPublisher())
                            .total_episodes(x.getTotal_episodes())
                            .images(x.getImages().stream().map(y -> mapper.convertValue(y, ImageDto.class)).collect(Collectors.toList()))
                            .build()));

                    SearchBase build4 = SearchBase.builder()
                            .totalCount(shows.getTotal())
                            .items(showDtoList)
                            .build();
                    converted.add(build4);
                    break;
                case "episode":
                    List<EpisodeDto> episodeDtoList = new ArrayList<>();
                    Episodes episodes = searchBaseResponse.getEpisodes();
                    episodes.getItems().stream().forEach(x -> episodeDtoList.add(EpisodeDto.builder()
                            .id(x.getId())
                            .uri(x.getUri())
                            .name(x.getName())
                            .description(x.getDescription())
                            .duration_ms(x.getDuration_ms())
                            .explicit(x.isExplicit())
                            .release_date(x.getRelease_date())
                            .images(x.getImages().stream().map(y -> mapper.convertValue(y, ImageDto.class)).collect(Collectors.toList()))
                            .build()));

                    SearchBase build5 = SearchBase.builder()
                            .totalCount(episodes.getTotal())
                            .items(episodeDtoList)
                            .build();

                    converted.add(build5);
                    break;
            }

        }

        return converted;

    }


}
