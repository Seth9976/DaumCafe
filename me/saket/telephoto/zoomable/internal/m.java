package me.saket.telephoto.zoomable.internal;

import kotlin.jvm.internal.s;

public final class m extends p {
    public static final int $stable;
    public final float a;
    public final long b;
    public final float c;
    public final long d;

    public m(float f, long v, float f1, long v1, s s0) {
        super(null);
        this.a = f;
        this.b = v;
        this.c = f1;
        this.d = v1;
    }

    public final long getCentroid-F1C5BW0() {
        return this.d;
    }

    public final long getPanChange-F1C5BW0() {
        return this.b;
    }

    public final float getRotationChange() {
        return this.c;
    }

    public final float getZoomChange() {
        return this.a;
    }
}

