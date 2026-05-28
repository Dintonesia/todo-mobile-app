package com.example.test.repository;

import com.example.test.dto.TodoRequest;
import com.example.test.model.TodoItem;
import com.example.test.network.RetrofitClient;
import com.example.test.network.TodoApiService;

import java.util.List;
import java.util.function.Consumer;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TodoRepository {

    private final TodoApiService api;

    public TodoRepository() {
        this.api = RetrofitClient.getInstance().getApi();
    }

    public void getAll(Consumer<List<TodoItem>> onSuccess, Consumer<String> onError) {
        api.getAll().enqueue(new Callback<List<TodoItem>>() {
            @Override
            public void onResponse(Call<List<TodoItem>> call, Response<List<TodoItem>> response) {
                if (response.isSuccessful() && response.body() != null)
                    onSuccess.accept(response.body());
                else onError.accept("Error " + response.code());
            }
            @Override
            public void onFailure(Call<List<TodoItem>> call, Throwable t) {
                onError.accept("Network error: " + t.getMessage());
            }
        });
    }

    public void getByStatus(String status, Consumer<List<TodoItem>> onSuccess,
                            Consumer<String> onError) {
        api.getByStatus(status).enqueue(new Callback<List<TodoItem>>() {
            @Override
            public void onResponse(Call<List<TodoItem>> call, Response<List<TodoItem>> response) {
                if (response.isSuccessful() && response.body() != null)
                    onSuccess.accept(response.body());
                else onError.accept("Error " + response.code());
            }
            @Override
            public void onFailure(Call<List<TodoItem>> call, Throwable t) {
                onError.accept("Network error: " + t.getMessage());
            }
        });
    }

    public void create(TodoRequest request, Consumer<TodoItem> onSuccess,
                       Consumer<String> onError) {
        api.create(request).enqueue(new Callback<TodoItem>() {
            @Override
            public void onResponse(Call<TodoItem> call, Response<TodoItem> response) {
                if (response.isSuccessful() && response.body() != null)
                    onSuccess.accept(response.body());
                else onError.accept("Error " + response.code());
            }
            @Override
            public void onFailure(Call<TodoItem> call, Throwable t) {
                onError.accept("Network error: " + t.getMessage());
            }
        });
    }

    public void update(Long id, TodoRequest request, Consumer<TodoItem> onSuccess,
                       Consumer<String> onError) {
        api.update(id, request).enqueue(new Callback<TodoItem>() {
            @Override
            public void onResponse(Call<TodoItem> call, Response<TodoItem> response) {
                if (response.isSuccessful() && response.body() != null)
                    onSuccess.accept(response.body());
                else onError.accept("Error " + response.code());
            }
            @Override
            public void onFailure(Call<TodoItem> call, Throwable t) {
                onError.accept("Network error: " + t.getMessage());
            }
        });
    }

    public void markCompleted(Long id, Consumer<TodoItem> onSuccess, Consumer<String> onError) {
        api.markCompleted(id).enqueue(new Callback<TodoItem>() {
            @Override
            public void onResponse(Call<TodoItem> call, Response<TodoItem> response) {
                if (response.isSuccessful() && response.body() != null)
                    onSuccess.accept(response.body());
                else onError.accept("Error " + response.code());
            }
            @Override
            public void onFailure(Call<TodoItem> call, Throwable t) {
                onError.accept("Network error: " + t.getMessage());
            }
        });
    }

    public void delete(Long id, Runnable onSuccess, Consumer<String> onError) {
        api.delete(id).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) onSuccess.run();
                else onError.accept("Error " + response.code());
            }
            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                onError.accept("Network error: " + t.getMessage());
            }
        });
    }
}