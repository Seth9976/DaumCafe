package androidx.compose.ui.platform;

import kotlin.jvm.internal.s;

public final class j extends b {
    public static final int $stable;
    public static final i Companion;
    public static j c;

    static {
        j.Companion = new i(null);
    }

    public j(s s0) {
        super();
    }

    public static final j access$getInstance$cp() {
        return j.c;
    }

    public static final void access$setInstance$cp(j j0) {
        j.c = j0;
    }

    public final boolean c(int v) {
        return v > 0 && this.b().charAt(v - 1) != 10 && (v == this.b().length() || this.b().charAt(v) == 10);
    }

    public final boolean d(int v) {
        return this.b().charAt(v) != 10 && (v == 0 || this.b().charAt(v - 1) == 10);
    }

    @Override  // androidx.compose.ui.platform.b
    public int[] following(int v) {
        int v1 = this.b().length();
        if(v1 <= 0) {
            return null;
        }
        if(v >= v1) {
            return null;
        }
        if(v < 0) {
            v = 0;
        }
        while(v < v1 && this.b().charAt(v) == 10 && !this.d(v)) {
            ++v;
        }
        if(v >= v1) {
            return null;
        }
        int v2;
        for(v2 = v + 1; v2 < v1 && !this.c(v2); ++v2) {
        }
        return this.a(v, v2);
    }

    @Override  // androidx.compose.ui.platform.b
    public int[] preceding(int v) {
        int v1 = this.b().length();
        if(v1 <= 0) {
            return null;
        }
        if(v <= 0) {
            return null;
        }
        if(v > v1) {
            v = v1;
        }
        while(v > 0 && this.b().charAt(v - 1) == 10 && !this.c(v)) {
            --v;
        }
        if(v <= 0) {
            return null;
        }
        int v2;
        for(v2 = v - 1; v2 > 0 && !this.d(v2); --v2) {
        }
        return this.a(v2, v);
    }
}

