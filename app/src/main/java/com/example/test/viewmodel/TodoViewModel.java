package com.example.test.viewmodel;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.test.dto.TodoRequest;
import com.example.test.model.TodoItem;
import com.example.test.repository.TodoRepository;

import java.util.List;

public class TodoViewModel extends AndroidViewModel {

    private final TodoRepository repository;
    private final MutableLiveData<List<TodoItem>> todosLiveData = new MutableLiveData<>();
    private final MutableLiveData<String> errorLiveData = new MutableLiveData<>();
    private final MutableLiveData<Boolean> loadingLiveData = new MutableLiveData<>();

    public TodoViewModel(Application app) {
        super(app);
        repository = new TodoRepository();
    }

    public LiveData<List<TodoItem>> getTodos()   { return todosLiveData; }
    public LiveData<String>         getError()   { return errorLiveData; }
    public LiveData<Boolean>        getLoading() { return loadingLiveData; }

    public void loadAll() {
        loadingLiveData.setValue(true);
        repository.getAll(
                todos -> {
                    todosLiveData.setValue(todos);
                    loadingLiveData.setValue(false);
                },
                err -> {
                    errorLiveData.setValue(err);
                    loadingLiveData.setValue(false);
                }
        );
    }

    public void loadByStatus(String status) {
        loadingLiveData.setValue(true);
        repository.getByStatus(status,
                todos -> {
                    todosLiveData.setValue(todos);
                    loadingLiveData.setValue(false);
                },
                err -> {
                    errorLiveData.setValue(err);
                    loadingLiveData.setValue(false);
                }
        );
    }

    public void create(TodoRequest request) {
        repository.create(request, item -> loadAll(), errorLiveData::setValue);
    }

    public void update(Long id, TodoRequest request) {
        repository.update(id, request, item -> loadAll(), errorLiveData::setValue);
    }

    public void markCompleted(Long id) {
        repository.markCompleted(id, item -> loadAll(), errorLiveData::setValue);
    }

    public void delete(Long id) {
        repository.delete(id, this::loadAll, errorLiveData::setValue);
    }
}