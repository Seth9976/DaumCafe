package com.google.android.material.internal;

import G0.u;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.b;

public final class d extends b {
    public final CheckableImageButton d;

    public d(CheckableImageButton checkableImageButton0) {
        this.d = checkableImageButton0;
        super();
    }

    @Override  // androidx.core.view.b
    public void onInitializeAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
        super.onInitializeAccessibilityEvent(view0, accessibilityEvent0);
        accessibilityEvent0.setChecked(this.d.isChecked());
    }

    @Override  // androidx.core.view.b
    public void onInitializeAccessibilityNodeInfo(View view0, u u0) {
        super.onInitializeAccessibilityNodeInfo(view0, u0);
        u0.setCheckable(this.d.isCheckable());
        u0.setChecked(this.d.isChecked());
    }
}

