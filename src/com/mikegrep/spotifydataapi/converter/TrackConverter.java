package com.mikegrep.spotifydataapi.converter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mikegrep.spotifydataapi.util.Helper;
import com.mikegrep.spotifydataapi.ws.model.TrackAudioFuturesDto;
import com.mikegrep.spotifydataapi.ws.model.TrackDto;
import com.mikegrep.spotifydataapi.ws.model.responses.Item;
import com.mikegrep.spotifydataapi.ws.model.responses.TrackAudioFutures;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;
@Component
public class TrackConverter {

    private ObjectMapper mapper;

    public TrackConverter() {
        this.mapper = Helper.getMapper();
    }

    public List<TrackDto> toTracksDto(List<Item> tracks) {
        return tracks != null ? tracks.stream().map(x -> mapper.convertValue(x, TrackDto.class)).collect(Collectors.toList()) : null;
    }

    public TrackAudioFuturesDto toTrackAudioFuturesDto(TrackAudioFutures trackAudioFutures) {
        return trackAudioFutures.getId() != null ? mapper.convertValue(trackAudioFutures, TrackAudioFuturesDto.class) : null;
    }
}
