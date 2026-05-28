package com.example.test.ui;

import android.app.DatePickerDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;

import androidx.appcompat.app.AlertDialog;

import com.example.test.R;
import com.example.test.dto.TodoRequest;
import com.example.test.model.TodoItem;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.function.Consumer;

public class TodoFormDialog {

    private static final String[] STATUS_OPTIONS = {"PENDING", "IN_PROGRESS", "DONE"};
    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void show(Context context, TodoItem existingItem, Consumer<TodoRequest> onSave) {
        View view = LayoutInflater.from(context).inflate(R.layout.dialog_todo_form, null);

        TextInputEditText etTitle = view.findViewById(R.id.et_title);
        TextInputEditText etDescription = view.findViewById(R.id.et_description);
        AutoCompleteTextView dropdownStatus = view.findViewById(R.id.dropdown_status);
        TextInputEditText etDueDate = view.findViewById(R.id.et_due_date);
        TextInputLayout layoutDueDate = view.findViewById(R.id.layout_due_date);

        // Status dropdown
        ArrayAdapter<String> statusAdapter = new ArrayAdapter<>(
                context, android.R.layout.simple_dropdown_item_1line, STATUS_OPTIONS);
        dropdownStatus.setAdapter(statusAdapter);
        dropdownStatus.setText(STATUS_OPTIONS[0], false);

        // Date picker
        final String[] selectedDate = {null};
        layoutDueDate.setEndIconOnClickListener(v -> showDatePicker(context, etDueDate, selectedDate));
        etDueDate.setOnClickListener(v -> showDatePicker(context, etDueDate, selectedDate));

        // Pre-fill if editing
        String dialogTitle = "New Task";
        if (existingItem != null) {
            dialogTitle = "Edit Task";
            etTitle.setText(existingItem.getTitle());
            etDescription.setText(existingItem.getDescription());
            dropdownStatus.setText(existingItem.getStatus(), false);
            if (existingItem.getDueDate() != null) {
                String shortDate = existingItem.getDueDate().substring(0, 10);
                etDueDate.setText(shortDate);
                selectedDate[0] = shortDate;
            }
        }

        new AlertDialog.Builder(context, R.style.DialogStyle)
                .setTitle(dialogTitle)
                .setView(view)
                .setPositiveButton("Save", (dialog, which) -> {
                    String title = etTitle.getText() != null
                            ? etTitle.getText().toString().trim() : "";
                    if (title.isEmpty()) return;

                    String description = etDescription.getText() != null
                            ? etDescription.getText().toString().trim() : null;
                    String status = dropdownStatus.getText().toString();
                    String dueDate = selectedDate[0] != null
                            ? selectedDate[0] + "T00:00:00" : null;

                    TodoRequest request = new TodoRequest();
                    request.setTitle(title);
                    request.setDescription(description);
                    request.setStatus(status);
                    request.setCompleted(existingItem != null && existingItem.getCompleted());
                    request.setDueDate(dueDate);

                    onSave.accept(request);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private static void showDatePicker(Context context, TextInputEditText etDueDate,
                                       String[] selectedDate) {
        Calendar cal = Calendar.getInstance();
        new DatePickerDialog(context,
                (view, year, month, day) -> {
                    String date = String.format("%04d-%02d-%02d", year, month + 1, day);
                    etDueDate.setText(date);
                    selectedDate[0] = date;
                },
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
        ).show();
    }
}
