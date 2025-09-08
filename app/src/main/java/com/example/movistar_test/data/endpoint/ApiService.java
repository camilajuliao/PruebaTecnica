package com.example.movistar_test.data.endpoint;

import com.example.movistar_test.data.model.ApiResponse;
import com.example.movistar_test.data.model.Cupos;

import retrofit2.Call;
import retrofit2.http.GET;


public interface ApiService {
    @GET("api/v1/user/get-all-users")
    Call<ApiResponse> getAllUsers();

    @GET("api/v1/users/1/cupos")
    Call<ApiResponse<Cupos>> getUserCupos();
}
