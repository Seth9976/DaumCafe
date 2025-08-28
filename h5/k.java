package H5;

import kotlin.jvm.internal.A;

public final class k {
    public final h a;

    public k(h h0) {
        A.checkNotNullParameter(h0, "crashlytics");
        super();
        this.a = h0;
    }

    public final void key(String s, double f) {
        A.checkNotNullParameter(s, "key");
        this.a.setCustomKey(s, f);
    }

    public final void key(String s, float f) {
        A.checkNotNullParameter(s, "key");
        this.a.setCustomKey(s, f);
    }

    public final void key(String s, int v) {
        A.checkNotNullParameter(s, "key");
        this.a.setCustomKey(s, v);
    }

    public final void key(String s, long v) {
        A.checkNotNullParameter(s, "key");
        this.a.setCustomKey(s, v);
    }

    public final void key(String s, String s1) {
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(s1, "value");
        this.a.setCustomKey(s, s1);
    }

    public final void key(String s, boolean z) {
        A.checkNotNullParameter(s, "key");
        this.a.setCustomKey(s, z);
    }
}

