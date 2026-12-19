package com.frantiko.wargart;

import android.widget.EditText;

final class FormInput {
    private FormInput() {}

    static String value(EditText field) {
        return field.getText().toString().trim();
    }

    static boolean validate(EditText... fields) {
        EditText firstEmpty = null;
        for (EditText field : fields) {
            if (value(field).isEmpty()) {
                field.setError(field.getContext().getString(R.string.required));
                if (firstEmpty == null) {
                    firstEmpty = field;
                }
            }
        }
        if (firstEmpty != null) {
            firstEmpty.requestFocus();
            return false;
        }
        return true;
    }
}
