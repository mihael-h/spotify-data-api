package com.mikegrep.spotifydataapi.util;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.springframework.context.annotation.Description;

import java.util.Iterator;
import java.util.Set;

public final class Helper {

    private Helper() {
    }

    @Description("Get Jackson mapper")
    public static ObjectMapper getMapper() {

        ObjectMapper mapper = new ObjectMapper();
        mapper.findAndRegisterModules();
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        mapper.disable(DeserializationFeature.ADJUST_DATES_TO_CONTEXT_TIME_ZONE);
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        mapper.disable(SerializationFeature.WRITE_DATES_WITH_CONTEXT_TIME_ZONE);

        return mapper;
    }

    @Description("Concat more then one request parameters to String")
    public static String getMultipleParameter(Set<String> parameters) {
        Iterator<String> iterator = parameters.iterator();
        String typeParam = iterator.next();
        while (iterator.hasNext()) {
            typeParam += "," + iterator.next();
        }
        return typeParam;
    }
}
