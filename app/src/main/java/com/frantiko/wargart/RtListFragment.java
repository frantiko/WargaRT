package com.frantiko.wargart;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputLayout;

import java.util.List;

abstract class RtListFragment<T> extends Fragment {
    private final int title;
    private final List<T> items;
    private RecyclerView list;
    private AlertDialog dialog;

    RtListFragment(@StringRes int title, List<T> items) {
        super(R.layout.fragment_list);
        this.title = title;
        this.items = items;
    }

    final boolean isAdmin() {
        return ((DashboardActivity) requireActivity()).isAdmin();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        TextView heading = view.findViewById(R.id.section_title);
        heading.setText(title);
        list = view.findViewById(R.id.items);
        list.setAdapter(new ItemAdapter());
        updateEmptyState();
    }

    abstract void bind(Row row, T item);

    interface EntryFactory<T> {
        T create(String title, String body, String phone);
    }

    final void enableAdd(@StringRes int action, boolean residentForm, EntryFactory<T> factory) {
        View add = requireView().findViewById(R.id.add);
        add.setVisibility(View.VISIBLE);
        add.setContentDescription(getString(action));
        add.setOnClickListener(v -> showForm(action, residentForm, factory));
    }

    private void showForm(int action, boolean residentForm, EntryFactory<T> factory) {
        View form = getLayoutInflater().inflate(R.layout.dialog_add, null);
        EditText title = form.findViewById(R.id.input_title);
        EditText body = form.findViewById(R.id.input_body);
        EditText phone = form.findViewById(R.id.input_phone);
        if (residentForm) {
            TextInputLayout nameField = form.findViewById(R.id.title_field);
            TextInputLayout addressField = form.findViewById(R.id.body_field);
            nameField.setHint(R.string.name);
            addressField.setHint(R.string.address);
            form.findViewById(R.id.phone_field).setVisibility(View.VISIBLE);
        }
        dialog = new MaterialAlertDialogBuilder(requireContext())
                .setTitle(action)
                .setView(form)
                .setNegativeButton(R.string.cancel, null)
                .setPositiveButton(R.string.save, null)
                .show();
        // Keep the form open if any required field is empty.
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            boolean valid = residentForm ? FormInput.validate(title, body, phone)
                    : FormInput.validate(title, body);
            if (valid) {
                items.add(0, factory.create(FormInput.value(title), FormInput.value(body),
                        FormInput.value(phone)));
                list.getAdapter().notifyItemInserted(0);
                list.scrollToPosition(0);
                updateEmptyState();
                dialog.dismiss();
            }
        });
    }

    final void confirmDelete(T item, String name) {
        dialog = new MaterialAlertDialogBuilder(requireContext())
                .setTitle(R.string.delete_resident)
                .setMessage(getString(R.string.delete_named_resident, name))
                .setNegativeButton(R.string.cancel, null)
                .setPositiveButton(R.string.delete, (d, which) -> {
                    int position = items.indexOf(item);
                    if (position >= 0 && isAdmin()) {
                        items.remove(position);
                        list.getAdapter().notifyItemRemoved(position);
                        updateEmptyState();
                    }
                })
                .show();
    }

    private void updateEmptyState() {
        requireView().findViewById(R.id.empty).setVisibility(items.isEmpty() ? View.VISIBLE : View.GONE);
    }

    @Override
    public void onDestroyView() {
        if (dialog != null) {
            dialog.dismiss();
            dialog = null;
        }
        if (list != null) {
            list.setAdapter(null);
            list = null;
        }
        super.onDestroyView();
    }

    private final class ItemAdapter extends RecyclerView.Adapter<Row> {
        @NonNull
        @Override
        public Row onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return new Row(LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_rt, parent, false));
        }

        @Override
        public void onBindViewHolder(@NonNull Row row, int position) {
            bind(row, items.get(position));
        }

        @Override
        public int getItemCount() {
            return items.size();
        }
    }

    static final class Row extends RecyclerView.ViewHolder {
        final TextView title;
        final TextView body;

        Row(View view) {
            super(view);
            title = view.findViewById(R.id.item_title);
            body = view.findViewById(R.id.item_body);
        }
    }
}
