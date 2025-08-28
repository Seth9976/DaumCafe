package com.google.android.material.datepicker;

import G0.u;
import O4.j;
import android.view.View;
import androidx.core.view.b;

public final class l extends b {
    public final MaterialCalendar d;

    public l(MaterialCalendar materialCalendar0) {
        this.d = materialCalendar0;
        super();
    }

    @Override  // androidx.core.view.b
    public void onInitializeAccessibilityNodeInfo(View view0, u u0) {
        super.onInitializeAccessibilityNodeInfo(view0, u0);
        u0.setHintText((this.d.n.getVisibility() == 0 ? this.d.getString(j.mtrl_picker_toggle_to_year_selection) : this.d.getString(j.mtrl_picker_toggle_to_day_selection)));
    }
}

