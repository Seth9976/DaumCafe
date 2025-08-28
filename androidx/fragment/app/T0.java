package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.y;

public final class t0 implements I0 {
    public final y b;
    public final I0 c;
    public final k0 d;

    public t0(y y0, I0 i00, k0 k00) {
        super();
        this.b = y0;
        this.c = i00;
        this.d = k00;
    }

    public boolean isAtLeast(Lifecycle.State lifecycle$State0) {
        return this.b.getCurrentState().isAtLeast(lifecycle$State0);
    }

    @Override  // androidx.fragment.app.I0
    public void onFragmentResult(String s, Bundle bundle0) {
        this.c.onFragmentResult(s, bundle0);
    }

    public void removeObserver() {
        this.b.removeObserver(this.d);
    }
}

