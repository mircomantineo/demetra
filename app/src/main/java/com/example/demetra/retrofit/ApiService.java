package com.example.demetra.retrofit;

import com.example.demetra.model.Crops;
import com.example.demetra.model.MlModelExecution;
import com.example.demetra.model.Plants;
import com.example.demetra.model.LoginRequest;
import com.example.demetra.model.RegistrationRequest;
import com.example.demetra.model.User;
import com.example.demetra.model.RegistrationResponse;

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
    Call<User> loginUser(@Body LoginRequest data);

    @GET("/getcrops")
    Call<List<Crops>> getCrops(@Query("id_user") int idUser);

    @GET("/getplants")
    Call<List<Plants>> getPlants();

    @GET("/getmlmodelexecution")
    Call<List<MlModelExecution>> getMlModelExecutionByFilter(@Query("cropId") Integer cropId,
                                                             @Query("userId") Integer id);
}
