package me.saket.telephoto.zoomable;

import androidx.compose.runtime.Y;

public final class p implements Y {
    public final x a;

    public p(x x0) {
        this.a = x0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.setSubSamplingState$core_release(null);
    }
}

