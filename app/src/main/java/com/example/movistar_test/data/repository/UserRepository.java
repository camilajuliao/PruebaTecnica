package com.example.movistar_test.data.repository;

import com.example.movistar_test.data.endpoint.ApiService;
import com.example.movistar_test.data.model.ApiResponse;
import com.example.movistar_test.data.model.Cupos;
import com.example.movistar_test.data.model.User;

import java.util.List;
import javax.inject.Inject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UserRepository {

    private final ApiService apiService;

    @Inject
    public UserRepository(ApiService apiService) {
        this.apiService = apiService;
    }

    public void getUsers(final ApiCallback<List<User>> callback) {
        apiService.getAllUsers().enqueue(new Callback<ApiResponse>() {
            @Override
            public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    ApiResponse apiResponse = response.body();
                    if (apiResponse.isSuccess() && apiResponse.getData() != null) {
                        List<com.example.movistar_test.data.model.User> users = apiResponse.getData().getUsers();
                        callback.onSuccess(users);
                    } else {
                        callback.onError(apiResponse.getMessage());
                    }
                } else {
                    callback.onError("Error en la respuesta: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<ApiResponse> call, Throwable t) {
                callback.onError("Error de conexión: " + t.getMessage());
            }
        });
    }

    public interface ApiCallback<T> {
        void onSuccess(T result);
        void onError(String error);
    }
}