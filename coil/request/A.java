package coil.request;

import androidx.lifecycle.F;
import androidx.lifecycle.y;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;

public final class a implements u {
    public final y b;
    public final N0 c;

    public a(y y0, N0 n00) {
        super();
        this.b = y0;
        this.c = n00;
    }

    @Override  // coil.request.u
    public void assertActive() {
        u.super.assertActive();
    }

    @Override  // coil.request.u
    public void complete() {
        this.b.removeObserver(this);
    }

    @Override  // coil.request.u
    public void dispose() {
        L0.cancel$default(this.c, null, 1, null);
    }

    @Override  // coil.request.u
    public void onCreate(F f0) {
        super.onCreate(f0);
    }

    @Override  // coil.request.u
    public void onDestroy(F f0) {
        this.dispose();
    }

    @Override  // coil.request.u
    public void onPause(F f0) {
        super.onPause(f0);
    }

    @Override  // coil.request.u
    public void onResume(F f0) {
        super.onResume(f0);
    }

    @Override  // coil.request.u
    public void onStart(F f0) {
        super.onStart(f0);
    }

    @Override  // coil.request.u
    public void onStop(F f0) {
        super.onStop(f0);
    }

    @Override  // coil.request.u
    public void start() {
        this.b.addObserver(this);
    }
}

