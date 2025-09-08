package com.example.movistar_test.data.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;


public class ApiResponse<C> {
    @SerializedName("success")
    private boolean success;

    @SerializedName("message")
    private String message;

    @SerializedName("data")
    private Data data;

    @SerializedName("error")
    private String error;

    public static class Data {
        @SerializedName("users")
        private List<User> users;

        @SerializedName("CUPOS")
        private Cupos cupos;

        public List<User> getUsers() { return users; }
        public void setUsers(List<User> users) { this.users = users; }

        public Cupos getCupos(){return cupos;}
        public void setCupos(Cupos cupo){ this.cupos = cupo;};
    }


    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Data getData() { return data; }
    public void setData(Data data) { this.data = data; }

    public String getError() { return error; }
    public void setError(String error) { this.error = error; }
}