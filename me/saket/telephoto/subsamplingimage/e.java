package me.saket.telephoto.subsamplingimage;

import androidx.compose.ui.graphics.C0;
import kotlin.jvm.internal.s;

public final class e {
    public static final int $stable;
    public static final d Companion;
    public final int a;
    public static final e b;

    static {
        e.Companion = new d(null);
        e.b = new e(0, 1, null);
    }

    public e(int v, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = C0.Companion.getArgb8888-_sVssgQ();
        }
        this(v, null);
    }

    public e(int v, s s0) {
        super();
        this.a = v;
    }

    public static final e access$getDefault$cp() {
        return e.b;
    }

    public final int component1-_sVssgQ() {
        return this.a;
    }

    public final e copy-1JJdX4A(int v) {
        return new e(v, null);
    }

    public static e copy-1JJdX4A$default(e e0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = e0.a;
        }
        return e0.copy-1JJdX4A(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof e ? C0.equals-impl0(this.a, ((e)object0).a) : false;
    }

    public final int getConfig-_sVssgQ() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return C0.hashCode-impl(this.a);
    }

    @Override
    public String toString() {
        return B.e.o("ImageBitmapOptions(config=", C0.toString-impl(this.a), ")");
    }
}

