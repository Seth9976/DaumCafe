package S5;

import H5.h;
import kotlin.f;
import kotlin.jvm.internal.A;

public final class c {
    public final h a;

    public c(h h0) {
        A.checkNotNullParameter(h0, "crashlytics");
        super();
        this.a = h0;
    }

    @f
    public final void key(String s, double f) {
        A.checkNotNullParameter(s, "key");
        this.a.setCustomKey(s, f);
    }

    @f
    public final void key(String s, float f) {
        A.checkNotNullParameter(s, "key");
        this.a.setCustomKey(s, f);
    }

    @f
    public final void key(String s, int v) {
        A.checkNotNullParameter(s, "key");
        this.a.setCustomKey(s, v);
    }

    @f
    public final void key(String s, long v) {
        A.checkNotNullParameter(s, "key");
        this.a.setCustomKey(s, v);
    }

    @f
    public final void key(String s, String s1) {
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(s1, "value");
        this.a.setCustomKey(s, s1);
    }

    @f
    public final void key(String s, boolean z) {
        A.checkNotNullParameter(s, "key");
        this.a.setCustomKey(s, z);
    }
}

