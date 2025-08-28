package androidx.compose.foundation.text;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.U;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.text.input.i0;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import g0.c;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class HorizontalScrollLayoutModifier implements U {
    public final a0 b;
    public final int c;
    public final i0 d;
    public final a e;

    public HorizontalScrollLayoutModifier(a0 a00, int v, i0 i00, a a0) {
        super();
        this.b = a00;
        this.c = v;
        this.d = i00;
        this.e = a0;
    }

    @Override  // androidx.compose.ui.layout.U
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.layout.U
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final a0 component1() {
        return this.b;
    }

    public final int component2() {
        return this.c;
    }

    public final i0 component3() {
        return this.d;
    }

    public final a component4() {
        return this.e;
    }

    public final HorizontalScrollLayoutModifier copy(a0 a00, int v, i0 i00, a a0) {
        return new HorizontalScrollLayoutModifier(a00, v, i00, a0);
    }

    public static HorizontalScrollLayoutModifier copy$default(HorizontalScrollLayoutModifier horizontalScrollLayoutModifier0, a0 a00, int v, i0 i00, a a0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            a00 = horizontalScrollLayoutModifier0.b;
        }
        if((v1 & 2) != 0) {
            v = horizontalScrollLayoutModifier0.c;
        }
        if((v1 & 4) != 0) {
            i00 = horizontalScrollLayoutModifier0.d;
        }
        if((v1 & 8) != 0) {
            a0 = horizontalScrollLayoutModifier0.e;
        }
        return horizontalScrollLayoutModifier0.copy(a00, v, i00, a0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HorizontalScrollLayoutModifier)) {
            return false;
        }
        if(!A.areEqual(this.b, ((HorizontalScrollLayoutModifier)object0).b)) {
            return false;
        }
        if(this.c != ((HorizontalScrollLayoutModifier)object0).c) {
            return false;
        }
        return A.areEqual(this.d, ((HorizontalScrollLayoutModifier)object0).d) ? A.areEqual(this.e, ((HorizontalScrollLayoutModifier)object0).e) : false;
    }

    @Override  // androidx.compose.ui.layout.U
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.layout.U
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final int getCursorOffset() {
        return this.c;
    }

    public final a0 getScrollerPosition() {
        return this.b;
    }

    public final a getTextLayoutResultProvider() {
        return this.e;
    }

    public final i0 getTransformedText() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return this.e.hashCode() + (this.d.hashCode() + j0.c(this.c, this.b.hashCode() * 0x1F, 0x1F)) * 0x1F;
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
        N0 n00 = m00.measure-BRTryo0((m00.maxIntrinsicWidth(c.getMaxHeight-impl(v)) >= c.getMaxWidth-impl(v) ? c.copy-Zbe2FdA$default(v, 0, 0x7FFFFFFF, 0, 0, 13, null) : v));
        int v1 = Math.min(n00.getWidth(), c.getMaxWidth-impl(v));
        return q0.layout$default(q00, v1, n00.getHeight(), null, new l(this, n00, v1) {
            final N0 $placeable;
            final q0 $this_measure;
            final int $width;

            {
                this.$this_measure = q00;
                HorizontalScrollLayoutModifier.this = horizontalScrollLayoutModifier0;
                this.$placeable = n00;
                this.$width = v;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                d0 d00 = (d0)HorizontalScrollLayoutModifier.this.getTextLayoutResultProvider().invoke();
                O.l l0 = TextFieldScrollKt.access$getCursorRectInScroller(this.$this_measure, HorizontalScrollLayoutModifier.this.getCursorOffset(), HorizontalScrollLayoutModifier.this.getTransformedText(), (d00 == null ? null : d00.getValue()), this.$this_measure.getLayoutDirection() == LayoutDirection.Rtl, this.$placeable.getWidth());
                HorizontalScrollLayoutModifier.this.getScrollerPosition().update(Orientation.Horizontal, l0, this.$width, this.$placeable.getWidth());
                int v = Math.round(-HorizontalScrollLayoutModifier.this.getScrollerPosition().getOffset());
                M0.placeRelative$default(m00, this.$placeable, v, 0, 0.0f, 4, null);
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

    @Override  // androidx.compose.ui.layout.U
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.b + ", cursorOffset=" + this.c + ", transformedText=" + this.d + ", textLayoutResultProvider=" + this.e + ')';
    }
}

