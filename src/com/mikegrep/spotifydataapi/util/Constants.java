package com.mikegrep.spotifydataapi.util;

import org.springframework.stereotype.Component;

import java.util.*;
import java.util.regex.Pattern;

import static java.util.Map.entry;

public final class Constants {
    public final static Set<String> ARTIST_ALBUMS_GROUP = new HashSet<>(Arrays.asList("album", "single", "appears_on", "compilation"));
    public final static Set<String> SEARCH_TYPE_PARAMETERS = new HashSet<>(Arrays.asList("album", "artist", "playlist", "track", "show", "episode"));
    public final static String MARKET = "US";

}
