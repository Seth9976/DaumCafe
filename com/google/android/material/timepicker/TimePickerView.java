package com.google.android.material.timepicker;

import O4.f;
import O4.h;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.G0;
import androidx.core.view.b;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;

class TimePickerView extends ConstraintLayout implements l {
    public final Chip b;
    public final Chip c;
    public final ClockHandView d;
    public final ClockFaceView e;
    public final MaterialButtonToggleGroup f;
    public static final int g;

    public TimePickerView(Context context0) {
        this(context0, null);
    }

    public TimePickerView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public TimePickerView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        n n0 = new n(this);
        LayoutInflater.from(context0).inflate(h.material_timepicker, this);
        this.e = (ClockFaceView)this.findViewById(f.material_clock_face);
        MaterialButtonToggleGroup materialButtonToggleGroup0 = (MaterialButtonToggleGroup)this.findViewById(f.material_clock_period_toggle);
        this.f = materialButtonToggleGroup0;
        materialButtonToggleGroup0.addOnButtonCheckedListener(new m(this));
        Chip chip0 = (Chip)this.findViewById(f.material_minute_tv);
        this.b = chip0;
        Chip chip1 = (Chip)this.findViewById(f.material_hour_tv);
        this.c = chip1;
        this.d = (ClockHandView)this.findViewById(f.material_clock_hand);
        p p0 = new p(new GestureDetector(this.getContext(), new o(this)));
        chip0.setOnTouchListener(p0);
        chip1.setOnTouchListener(p0);
        chip0.setTag(f.selection_type, 12);
        chip1.setTag(f.selection_type, 10);
        chip0.setOnClickListener(n0);
        chip1.setOnClickListener(n0);
        chip0.setAccessibilityClassName("android.view.View");
        chip1.setAccessibilityClassName("android.view.View");
    }

    public void addOnRotateListener(g g0) {
        this.d.addOnRotateListener(g0);
    }

    @Override  // android.view.View
    public final void onVisibilityChanged(View view0, int v) {
        super.onVisibilityChanged(view0, v);
        if(view0 == this && v == 0) {
            this.c.sendAccessibilityEvent(8);
        }
    }

    @Override  // com.google.android.material.timepicker.l
    public void setActiveSelection(int v) {
        int v1 = 0;
        boolean z = true;
        this.b.setChecked(v == 12);
        G0.setAccessibilityLiveRegion(this.b, (v == 12 ? 0 : 2));
        if(v != 10) {
            z = false;
        }
        Chip chip0 = this.c;
        chip0.setChecked(z);
        if(z) {
            v1 = 2;
        }
        G0.setAccessibilityLiveRegion(chip0, v1);
    }

    public void setAnimateOnTouchUp(boolean z) {
        this.d.setAnimateOnTouchUp(z);
    }

    @Override  // com.google.android.material.timepicker.l
    public void setHandRotation(float f) {
        this.d.setHandRotation(f);
    }

    public void setHandRotation(float f, boolean z) {
        this.d.setHandRotation(f, z);
    }

    public void setHourClickDelegate(b b0) {
        G0.setAccessibilityDelegate(this.b, b0);
    }

    public void setMinuteHourDelegate(b b0) {
        G0.setAccessibilityDelegate(this.c, b0);
    }

    public void setOnActionUpListener(com.google.android.material.timepicker.f f0) {
        this.d.setOnActionUpListener(f0);
    }

    @Override  // com.google.android.material.timepicker.l
    public void setValues(String[] arr_s, int v) {
        this.e.setValues(arr_s, v);
    }

    public void showToggle() {
        this.f.setVisibility(0);
    }

    @Override  // com.google.android.material.timepicker.l
    @SuppressLint({"DefaultLocale"})
    public void updateTime(int v, int v1, int v2) {
        this.f.check((v == 1 ? f.material_clock_period_pm_button : f.material_clock_period_am_button));
        Configuration configuration0 = this.getResources().getConfiguration();
        String s = String.format(configuration0.locale, "%02d", v2);
        String s1 = String.format(configuration0.locale, "%02d", v1);
        Chip chip0 = this.b;
        if(!TextUtils.equals(chip0.getText(), s)) {
            chip0.setText(s);
        }
        Chip chip1 = this.c;
        if(!TextUtils.equals(chip1.getText(), s1)) {
            chip1.setText(s1);
        }
    }
}

