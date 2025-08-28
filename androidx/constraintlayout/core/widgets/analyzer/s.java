package androidx.constraintlayout.core.widgets.analyzer;

import java.lang.ref.WeakReference;
import n0.f;

public final class s {
    public WeakReference a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    public void apply() {
        Object object0 = this.a.get();
        if(((f)object0) != null) {
            ((f)object0).setFinalFrame(this.b, this.c, this.d, this.e, this.f, this.g);
        }
    }
}

