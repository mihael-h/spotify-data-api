package com.mikegrep.spotifydataapi.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mikegrep.spotifydataapi.converter.SearchConverter;
import com.mikegrep.spotifydataapi.spotifyapi.SearchGetRequest;
import com.mikegrep.spotifydataapi.util.Constants;
import com.mikegrep.spotifydataapi.util.Helper;
import com.mikegrep.spotifydataapi.util.RestPreconditions;
import com.mikegrep.spotifydataapi.ws.model.ErrorStatusBody;
import com.mikegrep.spotifydataapi.ws.model.responses.SearchBaseResponse;
import okhttp3.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.Set;

@RestController
@RequestMapping(value = "/search")
public class SearchController {

    private final SearchConverter searchConverter;
    private final SearchGetRequest searchGetRequest;
    private ObjectMapper mapper;

    public SearchController(SearchConverter searchConverter, SearchGetRequest searchGetRequest) {
        this.searchConverter = searchConverter;
        this.searchGetRequest = searchGetRequest;
        this.mapper = Helper.getMapper();
    }


    @GetMapping
    public ResponseEntity<Object> search(@RequestParam String query, @RequestParam Set<String> types, @RequestParam int limitSearchResults, @RequestParam int offset) throws IOException {
        if(!types.stream().allMatch(x -> Constants.SEARCH_TYPE_PARAMETERS.contains(x))){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorStatusBody(HttpStatus.BAD_REQUEST.getReasonPhrase(), "Wrong search parameter/s"));
        }
        Response response = searchGetRequest.searchGetResponse(query, types, limitSearchResults, offset);
        SearchBaseResponse searchResult = mapper.readValue(response.body().string(), SearchBaseResponse.class);

        Object searchBase = RestPreconditions.checkFound(searchConverter.toSearchBase(searchResult, types));

        return ResponseEntity.ok(searchBase);
    }
}
