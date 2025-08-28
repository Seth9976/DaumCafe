package com.google.android.material.timepicker;

import android.text.Editable;
import android.text.TextUtils;
import com.google.android.material.internal.J;

public final class a extends J {
    public final ChipTextInputComboView b;

    public a(ChipTextInputComboView chipTextInputComboView0) {
        this.b = chipTextInputComboView0;
        super();
    }

    @Override  // com.google.android.material.internal.J
    public void afterTextChanged(Editable editable0) {
        boolean z = TextUtils.isEmpty(editable0);
        ChipTextInputComboView chipTextInputComboView0 = this.b;
        if(z) {
            String s = TimeModel.formatText(chipTextInputComboView0.getResources(), "00");
            chipTextInputComboView0.b.setText(s);
            return;
        }
        String s1 = TimeModel.formatText(chipTextInputComboView0.getResources(), editable0);
        if(TextUtils.isEmpty(s1)) {
            s1 = TimeModel.formatText(chipTextInputComboView0.getResources(), "00");
        }
        chipTextInputComboView0.b.setText(s1);
    }
}

