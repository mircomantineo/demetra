package com.example.demetra.retrofit;

import com.example.demetra.entity.Crops;
import com.example.demetra.entity.MlModelExecution;
import com.example.demetra.entity.Plants;
import com.example.demetra.request.LoginRequest;
import com.example.demetra.request.RegistrationRequest;
import com.example.demetra.response.LoginResponse;
import com.example.demetra.response.RegistrationResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ApiService {
    @POST("/register")
// L'endpoint
    Call<RegistrationResponse> registerUser(@Body RegistrationRequest data);

    @POST("/login")
    Call<LoginResponse> loginUser(@Body LoginRequest data);

    @GET("/getcrops")
    Call<List<Crops>> getCrops(@Query("id_user") int idUser);

    @GET("/getplants")
    Call<List<Plants>> getPlants();

    @GET("/getmlmodelexecution")
    Call<List<MlModelExecution>> getMlModelExecutionByFilter(@Query("cropId") Integer cropId,
                                                             @Query("userId") Integer id);
}
