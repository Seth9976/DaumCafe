package me.saket.telephoto.zoomable;

import kotlin.jvm.internal.s;

public final class i {
    public static final int $stable;
    public final float a;
    public final boolean b;
    public final h c;

    public i() {
        this(0.0f, false, 3, null);
    }

    public i(float f, boolean z) {
        super();
        this.a = f;
        this.b = z;
        this.c = new h(0.0f, f, 1, null);
    }

    public i(float f, boolean z, int v, s s0) {
        if((v & 1) != 0) {
            f = 2.0f;
        }
        if((v & 2) != 0) {
            z = true;
        }
        this(f, z);
    }

    public final float component1() {
        return this.a;
    }

    public final boolean component2() {
        return this.b;
    }

    public final i copy(float f, boolean z) {
        return new i(f, z);
    }

    public static i copy$default(i i0, float f, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            f = i0.a;
        }
        if((v & 2) != 0) {
            z = i0.b;
        }
        return i0.copy(f, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof i)) {
            return false;
        }
        return Float.compare(this.a, ((i)object0).a) == 0 ? this.b == ((i)object0).b : false;
    }

    public final float getMaxZoomFactor() {
        return this.a;
    }

    public final boolean getPreventOverOrUnderZoom() {
        return this.b;
    }

    public final h getRange$zoomable_release() {
        return this.c;
    }

    @Override
    public int hashCode() {
        int v = Float.hashCode(this.a);
        int v1 = this.b;
        if(v1) {
            v1 = 1;
        }
        return v * 0x1F + v1;
    }

    @Override
    public String toString() {
        return "ZoomSpec(maxZoomFactor=" + this.a + ", preventOverOrUnderZoom=" + this.b + ")";
    }
}

