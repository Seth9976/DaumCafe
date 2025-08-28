package com.google.android.material.timepicker;

import G0.m;
import G0.r;
import G0.u;
import O4.f;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.b;

public final class c extends b {
    public final ClockFaceView d;

    public c(ClockFaceView clockFaceView0) {
        this.d = clockFaceView0;
        super();
    }

    @Override  // androidx.core.view.b
    public void onInitializeAccessibilityNodeInfo(View view0, u u0) {
        super.onInitializeAccessibilityNodeInfo(view0, u0);
        int v = (int)(((Integer)view0.getTag(f.material_value_index)));
        if(v > 0) {
            u0.setTraversalAfter(((View)this.d.i.get(v - 1)));
        }
        u0.setCollectionItemInfo(r.obtain(0, 1, v, 1, false, view0.isSelected()));
        u0.setClickable(true);
        u0.addAction(m.ACTION_CLICK);
    }

    @Override  // androidx.core.view.b
    public boolean performAccessibilityAction(View view0, int v, Bundle bundle0) {
        if(v == 16) {
            long v1 = SystemClock.uptimeMillis();
            view0.getHitRect(this.d.f);
            float f = (float)this.d.f.centerX();
            float f1 = (float)this.d.f.centerY();
            MotionEvent motionEvent0 = MotionEvent.obtain(v1, v1, 0, f, f1, 0);
            this.d.e.onTouchEvent(motionEvent0);
            MotionEvent motionEvent1 = MotionEvent.obtain(v1, v1, 1, f, f1, 0);
            this.d.e.onTouchEvent(motionEvent1);
            return true;
        }
        return super.performAccessibilityAction(view0, v, bundle0);
    }
}

