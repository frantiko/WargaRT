package com.frantiko.wargart;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.frantiko.wargart.RtRepository.Announcement;

public class PengumumanFragment extends RtListFragment<Announcement> {
    public PengumumanFragment() {
        super(R.string.announcements, RtRepository.INSTANCE.announcements);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        if (isAdmin()) {
            enableAdd(R.string.add_announcement, false,
                    (title, body, phone) -> new Announcement(title, body));
        }
    }

    @Override
    void bind(Row row, Announcement announcement) {
        row.title.setText(announcement.title);
        row.body.setText(announcement.body);
        TextView date = row.itemView.findViewById(R.id.item_date);
        date.setVisibility(View.VISIBLE);
        date.setText(announcement.date.replace(' ', '\n'));
        date.setContentDescription(announcement.date);
    }
}
