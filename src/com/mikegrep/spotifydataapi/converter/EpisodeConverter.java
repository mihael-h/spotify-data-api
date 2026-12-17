package com.mikegrep.spotifydataapi.converter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mikegrep.spotifydataapi.util.Helper;
import com.mikegrep.spotifydataapi.ws.model.EpisodeDto;
import com.mikegrep.spotifydataapi.ws.model.ExternalUrlsDto;
import com.mikegrep.spotifydataapi.ws.model.ImageDto;
import com.mikegrep.spotifydataapi.ws.model.ShowDto;
import com.mikegrep.spotifydataapi.ws.model.responses.Item;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class EpisodeConverter {

    private ObjectMapper mapper = Helper.getMapper();

    public EpisodeDto toEpisodeDto(Item item) {
        return item.getId() != null ? EpisodeDto.builder()
                .id(item.getId())
                .uri(item.getUri())
                .name(item.getName())
                .explicit(item.isExplicit())
                .release_date(item.getRelease_date())
                .duration_ms(item.getDuration_ms())
                .description(item.getDescription())
                .images(item.getImages().stream().map(x -> mapper.convertValue(x, ImageDto.class)).collect(Collectors.toList()))
                .audio_preview_url(item.getAudio_preview_url())
                .html_description(item.getHtml_description())
                .media_type(item.getMedia_type())
                .external_urls( mapper.convertValue(item.getExternal_urls(), ExternalUrlsDto.class))
                .release_date_precision(item.getRelease_date_precision())
                .restrictions(item.getRestrictions())
                .languages(item.getLanguages())
                .show(new ShowDto(item.getShow().getUri(), item.getShow().getId(), item.getShow().getName(), item.getShow().getDescription(),
                        item.getShow().getImages().stream().map(x -> mapper.convertValue(x, ImageDto.class)).collect(Collectors.toList())))
                .build() : null;
    }
}
