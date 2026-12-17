package com.mikegrep.spotifydataapi.converter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mikegrep.spotifydataapi.util.Helper;
import com.mikegrep.spotifydataapi.ws.model.*;
import com.mikegrep.spotifydataapi.ws.model.responses.Item;
import com.mikegrep.spotifydataapi.ws.model.responses.Shows;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class ShowConverter {
    private ObjectMapper mapper = Helper.getMapper();
    public ShowDto toShowDto(Item item) {

        return item.getId() != null ? ShowDto.builder()
                .id(item.getId())
                .name(item.getName())
                .copyrights(item.getCopyrights().stream().map(x -> mapper.convertValue(x, CopyrightDto.class)).collect(Collectors.toList()))
                .is_externally_hosted(item.is_externally_hosted())
                .uri(item.getUri())
                .externalUrls(mapper.convertValue(item.getExternal_urls(), ExternalUrlsDto.class))
                .description(item.getDescription())
                .html_description(item.getHtml_description())
                .languages(item.getLanguages())
                .publisher(item.getPublisher())
                .total_episodes(item.getTotal_episodes())
                .explicit(item.isExplicit())
                .images(item.getImages() != null ? item.getImages().stream().map(x -> mapper.convertValue(x, ImageDto.class)).collect(Collectors.toList()) : null)
                .media_type(item.getMedia_type())
                .episodes(item.getEpisodes() != null && item.getEpisodes().getItems() != null ? item.getEpisodes().getItems().stream().map(x -> new EpisodeDto(x.getId(), x.getName(), x.getUri(), x.getDescription())).collect(Collectors.toList()) : null)
                .build() : null;
    }

    public List<EpisodeDto> toShowEpisodesDto(Shows shows) {
        List<EpisodeDto> showDtoList = new ArrayList<>();
        if (shows.getItems() == null) {
            return null;
        }
        shows.getItems().stream().forEach(item -> showDtoList.add(EpisodeDto.builder()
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
                .external_urls(mapper.convertValue(item.getExternal_urls(), ExternalUrlsDto.class))
                .release_date_precision(item.getRelease_date_precision())
                .restrictions(item.getRestrictions())
                .languages(item.getLanguages())
                .build()));

        return showDtoList;
    }

}
