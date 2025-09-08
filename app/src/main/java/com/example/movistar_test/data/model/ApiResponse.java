package com.example.movistar_test.data.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;


public class ApiResponse<T> {
    @SerializedName("success")
    private boolean success;

    @SerializedName("message")
    private String message;

    @SerializedName("data")
    private Data data;

    public static class Data {
        @SerializedName("users")
        private List<User> users;

        public List<User> getUsers() { return users; }
    }

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public Data getData() { return data; }

}
