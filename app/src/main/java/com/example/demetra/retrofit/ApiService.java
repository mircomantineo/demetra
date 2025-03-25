package com.example.demetra.retrofit;

import com.example.demetra.entity.Crops;
import com.example.demetra.request.LoginRequest;
import com.example.demetra.request.RegistrationRequest;
import com.example.demetra.response.LoginResponse;
import com.example.demetra.response.RegistrationResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {
    @POST("/register")// L'endpoint
    Call<RegistrationResponse> registerUser(@Body RegistrationRequest data);

    @POST("/login")
    Call<LoginResponse> loginUser(@Body LoginRequest data);

    @POST("/getcrops")
    Call<List<Crops>> getcrops(@Body int id_user);
}
