package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.C;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;
import androidx.lifecycle.y;

public final class k0 implements C {
    public final String b;
    public final I0 c;
    public final y d;
    public final A0 e;

    public k0(A0 a00, String s, I0 i00, y y0) {
        super();
        this.e = a00;
        this.b = s;
        this.c = i00;
        this.d = y0;
    }

    @Override  // androidx.lifecycle.C
    public void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        A0 a00 = this.e;
        String s = this.b;
        if(lifecycle$Event0 == Lifecycle.Event.ON_START) {
            Bundle bundle0 = (Bundle)a00.m.get(s);
            if(bundle0 != null) {
                this.c.onFragmentResult(s, bundle0);
                a00.clearFragmentResult(s);
            }
        }
        if(lifecycle$Event0 == Lifecycle.Event.ON_DESTROY) {
            this.d.removeObserver(this);
            a00.n.remove(s);
        }
    }
}

