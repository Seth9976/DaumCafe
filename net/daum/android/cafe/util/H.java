package net.daum.android.cafe.util;

import androidx.lifecycle.F;
import androidx.lifecycle.i;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.o;

public final class h implements i {
    public final net.daum.android.cafe.util.i b;

    public h(net.daum.android.cafe.util.i i0) {
        super();
        this.b = i0;
    }

    @Override  // androidx.lifecycle.i
    public void onCreate(F f0) {
        A.checkNotNullParameter(f0, "owner");
        this.b.getFragment().getViewLifecycleOwnerLiveData().observe(this.b.getFragment(), new j(new o(this.b, 26)));
    }

    @Override  // androidx.lifecycle.i
    public void onDestroy(F f0) {
        i.super.onDestroy(f0);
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

