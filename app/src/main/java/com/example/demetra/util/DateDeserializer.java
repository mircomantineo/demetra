package com.example.demetra.util;

import com.google.gson.*;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class DateDeserializer implements JsonDeserializer<Date> {
    private static final String DATE_FORMAT = "EEE, dd MMM yyyy HH:mm:ss z"; // "Fri, 21 Mar 2025 00:00:00 GMT"

    @Override
    public Date deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context)
            throws JsonParseException {
        String dateString = json.getAsString();
        SimpleDateFormat formatter = new SimpleDateFormat(DATE_FORMAT, Locale.ENGLISH);
        formatter.setTimeZone(TimeZone.getTimeZone("GMT"));

        try {
            return formatter.parse(dateString);
        } catch (ParseException e) {
            throw new JsonParseException("Errore nel parsing della data: " + dateString, e);
        }
    }
}