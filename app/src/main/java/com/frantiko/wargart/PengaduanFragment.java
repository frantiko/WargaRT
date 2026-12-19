package com.frantiko.wargart;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.PopupMenu;

import com.frantiko.wargart.RtRepository.Complaint;
import com.frantiko.wargart.RtRepository.Status;

public class PengaduanFragment extends RtListFragment<Complaint> {
    public PengaduanFragment() {
        super(R.string.complaints, RtRepository.INSTANCE.complaints);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        if (!isAdmin()) {
            enableAdd(R.string.add_complaint, false,
                    (title, body, phone) -> new Complaint(title, body, Status.BARU));
        }
    }

    @Override
    void bind(Row row, Complaint complaint) {
        row.title.setText(complaint.title);
        row.body.setText(complaint.body);
        row.itemView.findViewById(R.id.complaint_controls).setVisibility(View.VISIBLE);
        TextView badge = row.itemView.findViewById(R.id.item_status);
        showStatus(badge, complaint.status);

        if (isAdmin()) {
            View changeStatus = row.itemView.findViewById(R.id.change_status);
            changeStatus.setVisibility(View.VISIBLE);
            changeStatus.setOnClickListener(v -> {
                PopupMenu popup = new PopupMenu(requireContext(), v);
                for (Status status : Status.values()) {
                    popup.getMenu().add(statusLabel(status)).setOnMenuItemClickListener(item -> {
                        complaint.status = status;
                        showStatus(badge, status);
                        return true;
                    });
                }
                popup.show();
            });
        }
    }

    private int statusLabel(Status status) {
        switch (status) {
            case BARU: return R.string.new_complaint;
            case DIPROSES: return R.string.in_progress;
            default: return R.string.resolved;
        }
    }

    private void showStatus(TextView badge, Status status) {
        int background;
        int foreground;
        switch (status) {
            case BARU:
                background = R.color.amber_pale;
                foreground = R.color.amber_ink;
                break;
            case DIPROSES:
                background = R.color.blue_pale;
                foreground = R.color.blue_ink;
                break;
            default:
                background = R.color.mint;
                foreground = R.color.pine_dark;
        }
        badge.setText(statusLabel(status));
        badge.setTextColor(requireContext().getColor(foreground));
        badge.getBackground().mutate().setTint(requireContext().getColor(background));
    }
}
