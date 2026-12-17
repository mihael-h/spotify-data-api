package com.mikegrep.spotifydataapi.ws.model.responses;

import lombok.Getter;

import java.util.List;

@Getter
public class Audiobooks {
    public String href;
    public int limit;
    public String next;
    public int offset;
    public String previous;
    public int total;
    public List<Item> items;
}
