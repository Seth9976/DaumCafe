package net.daum.android.cafe.util;

import androidx.lifecycle.F;
import androidx.lifecycle.i;
import kotlin.jvm.internal.A;

public final class g implements i {
    public final net.daum.android.cafe.util.i b;

    public g(net.daum.android.cafe.util.i i0) {
        super();
        this.b = i0;
    }

    @Override  // androidx.lifecycle.i
    public void onCreate(F f0) {
        i.super.onCreate(f0);
    }

    @Override  // androidx.lifecycle.i
    public void onDestroy(F f0) {
        A.checkNotNullParameter(f0, "owner");
        net.daum.android.cafe.util.i.access$set_value$p(this.b, null);
    }

    @Override  // androidx.lifecycle.i
    public void onPause(F f0) {
        i.super.onPause(f0);
    }

    @Override  // androidx.lifecycle.i
    public void onResume(F f0) {
        i.super.onResume(f0);
    }

    @Override  // androidx.lifecycle.i
    public void onStart(F f0) {
        i.super.onStart(f0);
    }

    @Override  // androidx.lifecycle.i
    public void onStop(F f0) {
        i.super.onStop(f0);
    }
}

