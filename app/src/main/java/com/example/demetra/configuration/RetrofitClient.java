package com.example.demetra.configuration;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
public class RetrofitClient {
    private static final String BASE_URL = "http://100.90.251.20:9090/"; // Sostituisci con il tuo URL
    private static Retrofit retrofit;

    public static Retrofit getClient() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL) // URL principale dell'API
                    .addConverterFactory(GsonConverterFactory.create()) // Converter per JSON
                    .build();
        }
        return retrofit;
    }
}
