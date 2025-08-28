package dev.chrisbanes.haze;

import B.e;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import androidx.compose.ui.graphics.b0;
import kotlin.jvm.internal.s;

public final class j {
    public static final int $stable;
    public static final i Companion;
    public final long a;
    public final float b;
    public final float c;
    public static final j d;

    static {
        j.Companion = new i(null);
        j.d = new j(0L, 0.0f, 0.0f, 7, null);
    }

    public j(long v, float f, float f1, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = b0.Companion.getUnspecified-0d7_KjU();
        }
        if((v1 & 2) != 0) {
            f = g0.j.Companion.getUnspecified-D9Ej5fM();
        }
        if((v1 & 4) != 0) {
            f1 = -1.0f;
        }
        this(v, f, f1, null);
    }

    public j(long v, float f, float f1, s s0) {
        super();
        this.a = v;
        this.b = f;
        this.c = f1;
    }

    public static final j access$getUnspecified$cp() {
        return j.d;
    }

    public final long component1-0d7_KjU() {
        return this.a;
    }

    public final float component2-D9Ej5fM() {
        return this.b;
    }

    public final float component3() {
        return this.c;
    }

    public final j copy-5DgIosw(long v, float f, float f1) {
        return new j(v, f, f1, null);
    }

    public static j copy-5DgIosw$default(j j0, long v, float f, float f1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = j0.a;
        }
        if((v1 & 2) != 0) {
            f = j0.b;
        }
        if((v1 & 4) != 0) {
            f1 = j0.c;
        }
        return j0.copy-5DgIosw(v, f, f1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof j)) {
            return false;
        }
        if(!b0.equals-impl0(this.a, ((j)object0).a)) {
            return false;
        }
        return g0.j.equals-impl0(this.b, ((j)object0).b) ? Float.compare(this.c, ((j)object0).c) == 0 : false;
    }

    public final float getBlurRadius-D9Ej5fM() {
        return this.b;
    }

    public final float getNoiseFactor() {
        return this.c;
    }

    public final long getTint-0d7_KjU() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.c) + j0.b(this.b, b0.hashCode-impl(this.a) * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.w("HazeStyle(tint=", b0.toString-impl(this.a), ", blurRadius=", g0.j.toString-impl(this.b), ", noiseFactor=");
        return e.h(this.c, ")", stringBuilder0);
    }
}

