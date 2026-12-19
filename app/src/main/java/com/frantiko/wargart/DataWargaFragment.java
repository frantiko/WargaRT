package com.frantiko.wargart;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.frantiko.wargart.RtRepository.Resident;

public class DataWargaFragment extends RtListFragment<Resident> {
    public DataWargaFragment() {
        super(R.string.residents, RtRepository.INSTANCE.residents);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        if (!isAdmin()) {
            return;
        }
        super.onViewCreated(view, savedInstanceState);
        enableAdd(R.string.add_resident, true, Resident::new);
    }

    @Override
    void bind(Row row, Resident resident) {
        row.title.setText(resident.name);
        row.body.setText(resident.address);
        TextView phone = row.itemView.findViewById(R.id.item_phone);
        phone.setVisibility(View.VISIBLE);
        phone.setText(resident.phone);
        View delete = row.itemView.findViewById(R.id.delete_resident);
        delete.setVisibility(View.VISIBLE);
        delete.setOnClickListener(v -> confirmDelete(resident, resident.name));
    }
}
