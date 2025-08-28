package com.google.android.material.timepicker;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import android.widget.Checkable;

public final class p implements View.OnTouchListener {
    public final GestureDetector b;

    public p(GestureDetector gestureDetector0) {
        super();
        this.b = gestureDetector0;
    }

    // 去混淆评级： 低(20)
    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
        return ((Checkable)view0).isChecked() ? this.b.onTouchEvent(motionEvent0) : false;
    }
}

