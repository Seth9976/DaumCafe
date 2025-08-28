package coil.util;

import androidx.lifecycle.F;
import androidx.lifecycle.i;
import kotlin.L;
import kotlinx.coroutines.s;

public final class l implements i {
    public final s b;

    public l(s s0) {
        super();
        this.b = s0;
    }

    @Override  // androidx.lifecycle.i
    public void onCreate(F f0) {
        i.super.onCreate(f0);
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
        this.b.resumeWith(L.INSTANCE);
    }

    @Override  // androidx.lifecycle.i
    public void onStop(F f0) {
        i.super.onStop(f0);
    }
}

