package androidx.compose.foundation.layout;

import kotlin.jvm.internal.s;

public final class x0 {
    public static final int $stable = 8;
    public int a;
    public int b;
    public float c;
    public float d;

    public x0(int v, int v1, float f, float f1, int v2, s s0) {
        if((v2 & 4) != 0) {
            f = 0.0f;
        }
        if((v2 & 8) != 0) {
            f1 = 0.0f;
        }
        this(((v2 & 1) == 0 ? v : 0), ((v2 & 2) == 0 ? v1 : 0), f, f1, null);
    }

    public x0(int v, int v1, float f, float f1, s s0) {
        super();
        this.a = v;
        this.b = v1;
        this.c = f;
        this.d = f1;
    }

    public final int getLineIndex$foundation_layout_release() {
        return this.a;
    }

    public final float getMaxCrossAxisSize-D9Ej5fM$foundation_layout_release() {
        return this.d;
    }

    public final float getMaxMainAxisSize-D9Ej5fM$foundation_layout_release() {
        return this.c;
    }

    public final int getPositionInLine$foundation_layout_release() {
        return this.b;
    }

    public final void setLineIndex$foundation_layout_release(int v) {
        this.a = v;
    }

    public final void setMaxCrossAxisSize-0680j_4$foundation_layout_release(float f) {
        this.d = f;
    }

    public final void setMaxMainAxisSize-0680j_4$foundation_layout_release(float f) {
        this.c = f;
    }

    public final void setPositionInLine$foundation_layout_release(int v) {
        this.b = v;
    }

    public final void update-4j6BHR0$foundation_layout_release(int v, int v1, float f, float f1) {
        this.a = v;
        this.b = v1;
        this.c = f;
        this.d = f1;
    }
}

