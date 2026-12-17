package com.mikegrep.spotifydataapi.converter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mikegrep.spotifydataapi.util.Helper;
import com.mikegrep.spotifydataapi.ws.model.*;
import com.mikegrep.spotifydataapi.ws.model.responses.Item;
import com.mikegrep.spotifydataapi.ws.model.responses.Tracks;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PlaylistConverter {
    private ObjectMapper mapper = Helper.getMapper();

    public PlaylistDto toPlaylistDto(Item playlist) {

        return playlist.getId() != null ? PlaylistDto.builder()
                .id(playlist.getId())
                .name(playlist.getName())
                .owner(mapper.convertValue(playlist.getOwner(), OwnerDto.class))
                .description(playlist.getDescription())
                .uri(playlist.getUri())
                .followers(mapper.convertValue(playlist.getFollowers(), FollowersDto.class))
                .type(playlist.getType())
                .images(playlist.getImages().stream().map(x -> mapper.convertValue(x, ImageDto.class)).collect(Collectors.toList()))
                .external_urls(playlist.getExternal_urls())
                .isPublic(playlist.isMypublic())
                .collaborative(playlist.isCollaborative())
                .tracks(playlist.getTracks() != null ? playlist.getTracks().getItems().stream().filter(x -> x.getTrack() != null)
                        .map(x -> new TrackDto(x.getTrack().getId(), x.getTrack().getName(), x.getTrack().getUri(), x.getTrack().getType(), x.getTrack().getDuration_ms()))
                        .collect(Collectors.toList()) : null)
                .build() : null;
    }

    public List<PlaylistTracksDto> toPlaylistTracksDto(Tracks item){
        return item.getItems() != null ? item.getItems().stream().map(x -> mapper.convertValue(x, PlaylistTracksDto.class)).collect(Collectors.toList()) : null;
    }
    public List<PlaylistDto> toPlaylistsDto(List<Item> playlists) {

        return playlists.stream().map(x -> new PlaylistDto(x.getId(), x.getDescription(), x.isCollaborative(), mapper.convertValue(x.getOwner(), OwnerDto.class), x.getExternal_urls(), x.getName(),
                x.getUri(), x.getTracks().getTotal(), x.getImages().stream().map(y -> mapper.convertValue(y, ImageDto.class)).collect(Collectors.toList())))
                .collect(Collectors.toList());
    }

}
