package com.example.test.adapter;

import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.test.R;
import com.example.test.model.TodoItem;

import java.util.function.Consumer;

public class TodoAdapter extends ListAdapter<TodoItem, TodoAdapter.TodoViewHolder> {

    private final Consumer<Long> onComplete;
    private final Consumer<Long> onDelete;
    private final Consumer<TodoItem> onEdit;

    public TodoAdapter(Consumer<Long> onComplete, Consumer<Long> onDelete, Consumer<TodoItem> onEdit) {
        super(DIFF_CALLBACK);
        this.onComplete = onComplete;
        this.onDelete = onDelete;
        this.onEdit = onEdit;
    }

    private static final DiffUtil.ItemCallback<TodoItem> DIFF_CALLBACK =
            new DiffUtil.ItemCallback<TodoItem>() {
                @Override
                public boolean areItemsTheSame(@NonNull TodoItem a, @NonNull TodoItem b) {
                    return a.getId().equals(b.getId());
                }
                @Override
                public boolean areContentsTheSame(@NonNull TodoItem a, @NonNull TodoItem b) {
                    return a.getId().equals(b.getId())
                            && a.getTitle().equals(b.getTitle())
                            && a.getCompleted().equals(b.getCompleted())
                            && a.getStatus().equals(b.getStatus());
                }
            };

    @NonNull
    @Override
    public TodoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_todo, parent, false);
        return new TodoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TodoViewHolder holder, int position) {
        holder.bind(getItem(position));
    }

    class TodoViewHolder extends RecyclerView.ViewHolder {
        private final CheckBox checkBox;
        private final TextView tvTitle;
        private final TextView tvDescription;
        private final TextView tvStatus;
        private final TextView tvDueDate;
        private final ImageButton btnEdit;
        private final ImageButton btnDelete;

        TodoViewHolder(@NonNull View itemView) {
            super(itemView);
            checkBox = itemView.findViewById(R.id.checkbox_complete);
            tvTitle = itemView.findViewById(R.id.tv_title);
            tvDescription = itemView.findViewById(R.id.tv_description);
            tvStatus = itemView.findViewById(R.id.tv_status);
            tvDueDate = itemView.findViewById(R.id.tv_due_date);
            btnEdit = itemView.findViewById(R.id.btn_edit);
            btnDelete = itemView.findViewById(R.id.btn_delete);
        }

        void bind(TodoItem item) {
            tvTitle.setText(item.getTitle());

            // Description
            if (item.getDescription() != null && !item.getDescription().isEmpty()) {
                tvDescription.setVisibility(View.VISIBLE);
                tvDescription.setText(item.getDescription());
            } else {
                tvDescription.setVisibility(View.GONE);
            }

            // Status badge
            tvStatus.setText(item.getStatus());
            switch (item.getStatus()) {
                case "DONE":
                    tvStatus.setBackgroundResource(R.drawable.badge_done);
                    break;
                case "IN_PROGRESS":
                    tvStatus.setBackgroundResource(R.drawable.badge_in_progress);
                    break;
                default:
                    tvStatus.setBackgroundResource(R.drawable.badge_pending);
                    break;
            }

            // Due date
            if (item.getDueDate() != null && !item.getDueDate().isEmpty()) {
                tvDueDate.setVisibility(View.VISIBLE);
                tvDueDate.setText("Due: " + item.getDueDate().substring(0, 10));
            } else {
                tvDueDate.setVisibility(View.GONE);
            }

            // Completed state
            checkBox.setOnCheckedChangeListener(null);
            checkBox.setChecked(Boolean.TRUE.equals(item.getCompleted()));
            if (Boolean.TRUE.equals(item.getCompleted())) {
                tvTitle.setPaintFlags(tvTitle.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
                itemView.setAlpha(0.6f);
            } else {
                tvTitle.setPaintFlags(tvTitle.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
                itemView.setAlpha(1.0f);
            }

            checkBox.setOnCheckedChangeListener((btn, isChecked) -> {
                if (isChecked && !Boolean.TRUE.equals(item.getCompleted())) {
                    onComplete.accept(item.getId());
                }
            });

            btnEdit.setOnClickListener(v -> onEdit.accept(item));
            btnDelete.setOnClickListener(v -> onDelete.accept(item.getId()));
        }
    }
}