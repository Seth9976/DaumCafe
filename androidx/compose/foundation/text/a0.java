package androidx.compose.foundation.text;

import O.l;
import Z7.B;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.U0;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.i;
import androidx.compose.runtime.z0;
import androidx.compose.ui.text.h0;
import kotlin.jvm.internal.s;

public final class a0 {
    public static final int $stable;
    public static final Z Companion;
    public final z0 a;
    public final z0 b;
    public l c;
    public long d;
    public final D0 e;
    public static final i f;

    static {
        a0.Companion = new Z(null);
        a0.f = ListSaverKt.listSaver(TextFieldScrollerPosition.Companion.Saver.1.INSTANCE, TextFieldScrollerPosition.Companion.Saver.2.INSTANCE);
    }

    public a0() {
        this(Orientation.Vertical, 0.0f, 2, null);
    }

    public a0(Orientation orientation0, float f) {
        super();
        this.a = U0.mutableFloatStateOf(f);
        this.b = U0.mutableFloatStateOf(0.0f);
        this.c = l.Companion.getZero();
        this.d = h0.Companion.getZero-d9O1mEE();
        this.e = N1.mutableStateOf(orientation0, N1.structuralEqualityPolicy());
    }

    public a0(Orientation orientation0, float f, int v, s s0) {
        if((v & 2) != 0) {
            f = 0.0f;
        }
        this(orientation0, f);
    }

    public static final i access$getSaver$cp() {
        return a0.f;
    }

    public final void coerceOffset$foundation_release(float f, float f1, int v) {
        float f4;
        float f2 = this.getOffset();
        float f3 = f2 + ((float)v);
        if(f1 <= f3) {
            int v1 = Float.compare(f, f2);
            if(v1 < 0 && f1 - f > ((float)v)) {
                f4 = f1 - f3;
            }
            else {
                f4 = v1 >= 0 || f1 - f > ((float)v) ? 0.0f : f - f2;
            }
        }
        else {
            f4 = f1 - f3;
        }
        this.setOffset(this.getOffset() + f4);
    }

    public final float getMaximum() {
        return this.b.getFloatValue();
    }

    public final float getOffset() {
        return this.a.getFloatValue();
    }

    public final int getOffsetToFollow-5zc-tL8(long v) {
        if(h0.getStart-impl(v) != h0.getStart-impl(this.d)) {
            return h0.getStart-impl(v);
        }
        return h0.getEnd-impl(v) == h0.getEnd-impl(this.d) ? h0.getMin-impl(v) : h0.getEnd-impl(v);
    }

    public final Orientation getOrientation() {
        return (Orientation)this.e.getValue();
    }

    public final long getPreviousSelection-d9O1mEE() {
        return this.d;
    }

    public final void setOffset(float f) {
        this.a.setFloatValue(f);
    }

    public final void setOrientation(Orientation orientation0) {
        this.e.setValue(orientation0);
    }

    public final void setPreviousSelection-5zc-tL8(long v) {
        this.d = v;
    }

    public final void update(Orientation orientation0, l l0, int v, int v1) {
        float f = (float)(v1 - v);
        this.b.setFloatValue(f);
        if(l0.getLeft() != this.c.getLeft() || l0.getTop() != this.c.getTop()) {
            boolean z = orientation0 == Orientation.Vertical;
            this.coerceOffset$foundation_release((z ? l0.getTop() : l0.getLeft()), (z ? l0.getBottom() : l0.getRight()), v);
            this.c = l0;
        }
        this.setOffset(B.coerceIn(this.getOffset(), 0.0f, f));
    }
}

