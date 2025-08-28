package com.kakao.adfit.n;

import android.view.View.AccessibilityDelegate;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import kotlin.jvm.internal.A;

public final class a {
    public static final class com.kakao.adfit.n.a.a extends View.AccessibilityDelegate {
        public com.kakao.adfit.n.a.a() {
            super();
        }

        @Override  // android.view.View$AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view0, AccessibilityNodeInfo accessibilityNodeInfo0) {
            A.checkNotNullParameter(view0, "host");
            A.checkNotNullParameter(accessibilityNodeInfo0, "info");
            super.onInitializeAccessibilityNodeInfo(view0, accessibilityNodeInfo0);
            if(accessibilityNodeInfo0.isClickable()) {
                accessibilityNodeInfo0.setClassName(Button.class.getName());
            }
        }
    }

    public static final a a;
    private static final View.AccessibilityDelegate b;

    static {
        a.a = new a();
        a.b = new com.kakao.adfit.n.a.a();
    }

    private a() {
        super();
    }

    public final View.AccessibilityDelegate a() {
        return a.b;
    }
}

