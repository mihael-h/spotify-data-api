package com.mikegrep.spotifydataapi.converter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mikegrep.spotifydataapi.util.Helper;
import com.mikegrep.spotifydataapi.ws.model.ExternalUrlsDto;
import com.mikegrep.spotifydataapi.ws.model.ImageDto;
import com.mikegrep.spotifydataapi.ws.model.PlaylistDto;
import com.mikegrep.spotifydataapi.ws.model.UserDto;
import com.mikegrep.spotifydataapi.ws.model.responses.Item;
import com.mikegrep.spotifydataapi.ws.model.responses.Playlists;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class UserConverter {
    private ObjectMapper mapper = Helper.getMapper();


    public UserDto toUserPlaylistProfile(Item user, Playlists playlist) {

        return UserDto.builder()
                .id(user.getId())
                .uri(user.getUri())
                .type(user.getType())
                .display_name(user.getDisplay_name())
                .followers_count(user.getFollowers().getTotal())
                .images(user.getImages().stream().map(x -> mapper.convertValue(x , ImageDto.class)).collect(Collectors.toList()))
                .externalUrls(mapper.convertValue(user.getExternal_urls(), ExternalUrlsDto.class))
                .playlists(playlist.getItems().stream().map(x -> new PlaylistDto(x.getId(), x.getUri(), x.getName(), x.getImages().stream()
                        .map(y -> mapper.convertValue(y , ImageDto.class))
                        .collect(Collectors.toList())))
                        .collect(Collectors.toList()))
                .build();
    }
}
