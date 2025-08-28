package androidx.compose.foundation.text.input.internal;

import O.i;
import O.l;
import U7.a;
import U7.p;
import androidx.compose.foundation.relocation.b;
import androidx.compose.foundation.relocation.c;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.S1;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.e;
import g0.j;

public final class TextLayoutState {
    public static final int $stable = 8;
    public final A0 a;
    public p b;
    public final A0 c;
    public final D0 d;
    public final D0 e;
    public final D0 f;
    public final D0 g;
    public final b h;

    public TextLayoutState() {
        super();
        A0 a00 = new A0();
        this.a = a00;
        this.c = a00;
        this.d = N1.mutableStateOf(null, N1.neverEqualPolicy());
        this.e = N1.mutableStateOf(null, N1.neverEqualPolicy());
        this.f = N1.mutableStateOf(null, N1.neverEqualPolicy());
        this.g = S1.mutableStateOf$default(j.box-impl(0.0f), null, 2, null);
        this.h = c.BringIntoViewRequester();
    }

    public final long coercedInVisibleBoundsOfInputText-MK-Hz9U$foundation_release(long v) {
        l l0;
        N n0 = this.getTextLayoutNodeCoordinates();
        if(n0 != null) {
            if(n0.isAttached()) {
                N n1 = this.getDecoratorNodeCoordinates();
                l0 = null;
                if(n1 != null) {
                    l0 = N.localBoundingBoxOf$default(n1, n0, false, 2, null);
                    return l0 == null ? C0.coerceIn-3MmeM6k(v, l.Companion.getZero()) : C0.coerceIn-3MmeM6k(v, l0);
                }
            }
            else {
                l0 = l.Companion.getZero();
            }
            return l0 == null ? C0.coerceIn-3MmeM6k(v, l.Companion.getZero()) : C0.coerceIn-3MmeM6k(v, l0);
        }
        return C0.coerceIn-3MmeM6k(v, l.Companion.getZero());
    }

    public final b getBringIntoViewRequester() {
        return this.h;
    }

    public final N getCoreNodeCoordinates() {
        return (N)this.e.getValue();
    }

    public final N getDecoratorNodeCoordinates() {
        return (N)this.f.getValue();
    }

    public final a0 getLayoutResult() {
        return (a0)this.c.getValue();
    }

    public final float getMinHeightForSingleLineField-D9Ej5fM() {
        return ((j)this.g.getValue()).unbox-impl();
    }

    public final int getOffsetForPosition-3MmeM6k(long v, boolean z) {
        a0 a00 = this.getLayoutResult();
        if(a00 == null) {
            return -1;
        }
        if(z) {
            v = this.coercedInVisibleBoundsOfInputText-MK-Hz9U$foundation_release(v);
        }
        return a00.getOffsetForPosition-k-4lQ0M(C0.fromDecorationToTextLayout-Uv8p0NA(this, v));
    }

    public static int getOffsetForPosition-3MmeM6k$default(TextLayoutState textLayoutState0, long v, boolean z, int v1, Object object0) {
        if((v1 & 2) != 0) {
            z = true;
        }
        return textLayoutState0.getOffsetForPosition-3MmeM6k(v, z);
    }

    public final p getOnTextLayout() {
        return this.b;
    }

    public final N getTextLayoutNodeCoordinates() {
        return (N)this.d.getValue();
    }

    public final boolean isPositionOnText-k-4lQ0M(long v) {
        a0 a00 = this.getLayoutResult();
        if(a00 == null) {
            return false;
        }
        long v1 = C0.fromDecorationToTextLayout-Uv8p0NA(this, this.coercedInVisibleBoundsOfInputText-MK-Hz9U$foundation_release(v));
        int v2 = a00.getLineForVerticalPosition(i.getY-impl(v1));
        return i.getX-impl(v1) >= a00.getLineLeft(v2) && i.getX-impl(v1) <= a00.getLineRight(v2);
    }

    public final a0 layoutWithNewMeasureInputs--hBUhpc(e e0, LayoutDirection layoutDirection0, s s0, long v) {
        a0 a00 = this.a.layoutWithNewMeasureInputs--hBUhpc(e0, layoutDirection0, s0, v);
        p p0 = this.b;
        if(p0 != null) {
            p0.invoke(e0, new a() {
                {
                    TextLayoutState.this = textLayoutState0;
                    super(0);
                }

                public final a0 invoke() {
                    return TextLayoutState.this.a.getValue();
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            });
        }
        return a00;
    }

    public final void setCoreNodeCoordinates(N n0) {
        this.e.setValue(n0);
    }

    public final void setDecoratorNodeCoordinates(N n0) {
        this.f.setValue(n0);
    }

    public final void setMinHeightForSingleLineField-0680j_4(float f) {
        j j0 = j.box-impl(f);
        this.g.setValue(j0);
    }

    public final void setOnTextLayout(p p0) {
        this.b = p0;
    }

    public final void setTextLayoutNodeCoordinates(N n0) {
        this.d.setValue(n0);
    }

    public final void updateNonMeasureInputs(TransformedTextFieldState transformedTextFieldState0, k0 k00, boolean z, boolean z1) {
        this.a.updateNonMeasureInputs(transformedTextFieldState0, k00, z, z1);
    }
}

