package androidx.compose.foundation.layout;

import U7.l;
import U7.p;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.U;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.modifier.d;
import androidx.compose.ui.modifier.i;
import androidx.compose.ui.modifier.j;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class InsetsPaddingModifier implements U, d, i {
    public static final int $stable;
    public final p1 b;
    public final D0 c;
    public final D0 d;

    public InsetsPaddingModifier(p1 p10) {
        super();
        this.b = p10;
        this.c = S1.mutableStateOf$default(p10, null, 2, null);
        this.d = S1.mutableStateOf$default(p10, null, 2, null);
    }

    @Override  // androidx.compose.ui.layout.U, androidx.compose.ui.modifier.d, androidx.compose.ui.modifier.i
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.layout.U, androidx.compose.ui.modifier.d, androidx.compose.ui.modifier.i
    public boolean any(l l0) {
        return super.any(l0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof InsetsPaddingModifier ? A.areEqual(((InsetsPaddingModifier)object0).b, this.b) : false;
    }

    @Override  // androidx.compose.ui.layout.U, androidx.compose.ui.modifier.d, androidx.compose.ui.modifier.i
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.layout.U, androidx.compose.ui.modifier.d, androidx.compose.ui.modifier.i
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    @Override  // androidx.compose.ui.modifier.i
    public androidx.compose.ui.modifier.l getKey() {
        return WindowInsetsPaddingKt.getModifierLocalConsumedWindowInsets();
    }

    public p1 getValue() {
        return (p1)this.d.getValue();
    }

    @Override  // androidx.compose.ui.modifier.i
    public Object getValue() {
        return this.getValue();
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }

    @Override  // androidx.compose.ui.layout.U
    public int maxIntrinsicHeight(K k0, J j0, int v) {
        return U.super.maxIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.layout.U
    public int maxIntrinsicWidth(K k0, J j0, int v) {
        return U.super.maxIntrinsicWidth(k0, j0, v);
    }

    @Override  // androidx.compose.ui.layout.U
    public o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        int v1 = ((p1)this.c.getValue()).getLeft(q00, q00.getLayoutDirection());
        int v2 = ((p1)this.c.getValue()).getTop(q00);
        int v3 = ((p1)this.c.getValue()).getRight(q00, q00.getLayoutDirection()) + v1;
        int v4 = ((p1)this.c.getValue()).getBottom(q00) + v2;
        N0 n00 = m00.measure-BRTryo0(g0.d.offset-NN6Ew-U(v, -v3, -v4));
        return q0.layout$default(q00, g0.d.constrainWidth-K40F9xA(v, n00.getWidth() + v3), g0.d.constrainHeight-K40F9xA(v, n00.getHeight() + v4), null, new l(v1, v2) {
            final int $left;
            final N0 $placeable;
            final int $top;

            {
                this.$placeable = n00;
                this.$left = v;
                this.$top = v1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                M0.place$default(m00, this.$placeable, this.$left, this.$top, 0.0f, 4, null);
            }
        }, 4, null);
    }

    @Override  // androidx.compose.ui.layout.U
    public int minIntrinsicHeight(K k0, J j0, int v) {
        return U.super.minIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.layout.U
    public int minIntrinsicWidth(K k0, J j0, int v) {
        return U.super.minIntrinsicWidth(k0, j0, v);
    }

    @Override  // androidx.compose.ui.modifier.d
    public void onModifierLocalsUpdated(j j0) {
        p1 p10 = (p1)j0.getCurrent(WindowInsetsPaddingKt.getModifierLocalConsumedWindowInsets());
        p1 p11 = t1.exclude(this.b, p10);
        this.c.setValue(p11);
        p1 p12 = t1.union(p10, this.b);
        this.d.setValue(p12);
    }

    @Override  // androidx.compose.ui.layout.U, androidx.compose.ui.modifier.d, androidx.compose.ui.modifier.i
    public w then(w w0) {
        return super.then(w0);
    }
}

