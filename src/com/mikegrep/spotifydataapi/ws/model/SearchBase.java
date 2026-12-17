package com.mikegrep.spotifydataapi.ws.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.List;
@AllArgsConstructor
@Getter
@Setter
@Builder
@NoArgsConstructor
public class SearchBase {

     private int totalCount;
     private List<? extends Data> items;


}
