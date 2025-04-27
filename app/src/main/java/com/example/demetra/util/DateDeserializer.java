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
        String[] possibleFormats = {
                "yyyy-MM-dd", // es. 2025-04-08
                "yyyy-MM.dd"  // es. 2025-04.08
        };

        for (String format : possibleFormats) {
            SimpleDateFormat formatter = new SimpleDateFormat(format, Locale.ENGLISH);
            formatter.setTimeZone(TimeZone.getTimeZone("GMT"));
            try {
                return formatter.parse(dateString);
            } catch (ParseException ignored) {
                // Proviamo il prossimo formato
            }
        }

        throw new JsonParseException("Errore nel parsing della data: " + dateString);
    }

}