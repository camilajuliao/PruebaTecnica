package com.example.movistar_test.data.endpoint;

import com.example.movistar_test.data.model.ApiResponse;
import retrofit2.Call;
import retrofit2.http.GET;


public interface ApiService {
    @GET("api/v1/user/get-all-users")
    Call<ApiResponse> getAllUsers();
}
