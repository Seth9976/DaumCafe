package com.google.android.material.timepicker;

import android.view.ViewTreeObserver.OnPreDrawListener;

public final class b implements ViewTreeObserver.OnPreDrawListener {
    public final ClockFaceView b;

    public b(ClockFaceView clockFaceView0) {
        super();
        this.b = clockFaceView0;
    }

    @Override  // android.view.ViewTreeObserver$OnPreDrawListener
    public boolean onPreDraw() {
        ClockFaceView clockFaceView0 = this.b;
        if(!clockFaceView0.isShown()) {
            return true;
        }
        clockFaceView0.getViewTreeObserver().removeOnPreDrawListener(this);
        clockFaceView0.setRadius(clockFaceView0.getHeight() / 2 - clockFaceView0.e.getSelectorRadius() - clockFaceView0.m);
        return true;
    }
}

