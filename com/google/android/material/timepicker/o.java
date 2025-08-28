package com.google.android.material.timepicker;

import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.MotionEvent;

public final class o extends GestureDetector.SimpleOnGestureListener {
    public final TimePickerView b;

    public o(TimePickerView timePickerView0) {
        this.b = timePickerView0;
        super();
    }

    @Override  // android.view.GestureDetector$SimpleOnGestureListener
    public boolean onDoubleTap(MotionEvent motionEvent0) {
        this.b.getClass();
        return false;
    }
}

