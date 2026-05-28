package com.example.test.network;

import com.example.test.model.TodoItem;
import com.example.test.dto.TodoRequest;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface TodoApiService {
    @GET("api/todos")
    Call<List<TodoItem>> getAll();
    @GET("api/todos/{id}")
    Call<TodoItem> getById(@Path("id")Long id);
    @GET("api/todos")
    Call<List<TodoItem>> getByStatus(@Query("status")String status);
    @GET("api/todos")
    Call<List<TodoItem>> getByCompleted(@Query("completed") Boolean completed);
    @POST("api/todos")
    Call<TodoItem> create(@Body TodoRequest request);
    @PUT("api/todos/{id}")
    Call<TodoItem>update(@Path("id")Long id, @Body TodoRequest request);
    @PATCH("api/todos/{id}/complete")
    Call<TodoItem> markCompleted(@Path("id")Long id);
    @DELETE("api/todos/{id}")
    Call<Void> delete(@Path("id")Long id);
}
