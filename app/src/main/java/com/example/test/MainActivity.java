package com.example.test;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.test.adapter.TodoAdapter;
import com.example.test.dto.TodoRequest;
import com.example.test.model.TodoItem;
import com.example.test.ui.TodoFormDialog;
import com.example.test.viewmodel.TodoViewModel;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MainActivity extends AppCompatActivity {

    private TodoViewModel viewModel;
    private TodoAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new TodoAdapter(
                id -> viewModel.markCompleted(id),
                id -> viewModel.delete(id),
                item -> TodoFormDialog.show(this, item, req -> viewModel.update(item.getId(), req))
        );
        recyclerView.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(TodoViewModel.class);
        viewModel.getTodos().observe(this, adapter::submitList);
        viewModel.getError().observe(this, err ->
                Toast.makeText(this, err, Toast.LENGTH_SHORT).show()
        );

        viewModel.loadAll();

        // FAB to add new todo
        FloatingActionButton fab = findViewById(R.id.fab);
        fab.setOnClickListener(v -> showAddDialog());
    }

    private void showAddDialog() {
        TodoFormDialog.show(this, null, viewModel::create);
    }
}