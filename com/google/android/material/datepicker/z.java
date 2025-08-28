package com.google.android.material.datepicker;

import O4.f;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.G0;
import androidx.recyclerview.widget.z1;

public final class z extends z1 {
    public final TextView b;
    public final MaterialCalendarGridView c;

    public z(LinearLayout linearLayout0, boolean z) {
        super(linearLayout0);
        TextView textView0 = (TextView)linearLayout0.findViewById(f.month_title);
        this.b = textView0;
        G0.setAccessibilityHeading(textView0, true);
        this.c = (MaterialCalendarGridView)linearLayout0.findViewById(f.month_grid);
        if(!z) {
            textView0.setVisibility(8);
        }
    }
}

