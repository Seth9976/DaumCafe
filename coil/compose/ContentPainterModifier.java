package coil.compose;

import B.e;
import O.r;
import O.s;
import U7.l;
import U7.p;
import androidx.compose.ui.draw.h;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.U0;
import androidx.compose.ui.layout.U;
import androidx.compose.ui.layout.V0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.platform.O0;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import g0.c;
import g0.d;
import g0.u;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class ContentPainterModifier extends O0 implements h, U {
    public final Painter d;
    public final g e;
    public final B f;
    public final float g;
    public final d0 h;

    public ContentPainterModifier(Painter painter0, g g0, B b0, float f, d0 d00) {
        l l0 = InspectableValueKt.isDebugInspectorInfoEnabled() ? new l(g0, b0, f, d00) {
            final g $alignment$inlined;
            final float $alpha$inlined;
            final d0 $colorFilter$inlined;
            final B $contentScale$inlined;
            final Painter $painter$inlined;

            {
                this.$painter$inlined = painter0;
                this.$alignment$inlined = g0;
                this.$contentScale$inlined = b0;
                this.$alpha$inlined = f;
                this.$colorFilter$inlined = d00;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                A.checkNotNullParameter(n00, "$this$null");
                n00.setName("content");
                n00.getProperties().set("painter", this.$painter$inlined);
                n00.getProperties().set("alignment", this.$alignment$inlined);
                n00.getProperties().set("contentScale", this.$contentScale$inlined);
                n00.getProperties().set("alpha", this.$alpha$inlined);
                n00.getProperties().set("colorFilter", this.$colorFilter$inlined);
            }
        } : InspectableValueKt.getNoInspectorInfo();
        super(l0);
        this.d = painter0;
        this.e = g0;
        this.f = b0;
        this.g = f;
        this.h = d00;
    }

    @Override  // androidx.compose.ui.layout.U, androidx.compose.ui.draw.h
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.layout.U, androidx.compose.ui.draw.h
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final long b(long v) {
        if(r.isEmpty-impl(v)) {
            return r.Companion.getZero-NH-jbRc();
        }
        long v1 = this.d.getIntrinsicSize-NH-jbRc();
        if(v1 == r.Companion.getUnspecified-NH-jbRc()) {
            return v;
        }
        float f = r.getWidth-impl(v1);
        if(Float.isInfinite(f) || Float.isNaN(f)) {
            f = r.getWidth-impl(v);
        }
        float f1 = r.getHeight-impl(v1);
        if(Float.isInfinite(f1) || Float.isNaN(f1)) {
            f1 = r.getHeight-impl(v);
        }
        long v2 = s.Size(f, f1);
        long v3 = this.f.computeScaleFactor-H7hwNQA(v2, v);
        float f2 = U0.getScaleX-impl(v3);
        if(!Float.isInfinite(f2) && !Float.isNaN(f2)) {
            float f3 = U0.getScaleY-impl(v3);
            return Float.isInfinite(f3) || Float.isNaN(f3) ? v : V0.times-m-w2e94(v3, v2);
        }
        return v;
    }

    public final long c(long v) {
        float f1;
        float f;
        boolean z = c.getHasFixedWidth-impl(v);
        boolean z1 = c.getHasFixedHeight-impl(v);
        if(z && z1) {
            return v;
        }
        boolean z2 = c.getHasBoundedWidth-impl(v) && c.getHasBoundedHeight-impl(v);
        long v1 = this.d.getIntrinsicSize-NH-jbRc();
        if(v1 == r.Companion.getUnspecified-NH-jbRc()) {
            return z2 ? c.copy-Zbe2FdA$default(v, c.getMaxWidth-impl(v), 0, c.getMaxHeight-impl(v), 0, 10, null) : v;
        }
        if(!z2 || !z && !z1) {
            float f2 = r.getWidth-impl(v1);
            float f3 = r.getHeight-impl(v1);
            f = Float.isInfinite(f2) || Float.isNaN(f2) ? ((float)c.getMinWidth-impl(v)) : UtilsKt.constrainWidth-K40F9xA(v, f2);
            f1 = Float.isInfinite(f3) || Float.isNaN(f3) ? ((float)c.getMinHeight-impl(v)) : UtilsKt.constrainHeight-K40F9xA(v, f3);
        }
        else {
            f = (float)c.getMaxWidth-impl(v);
            f1 = (float)c.getMaxHeight-impl(v);
        }
        long v2 = this.b(s.Size(f, f1));
        float f4 = r.getWidth-impl(v2);
        float f5 = r.getHeight-impl(v2);
        return c.copy-Zbe2FdA$default(v, d.constrainWidth-K40F9xA(v, W7.d.roundToInt(f4)), 0, d.constrainHeight-K40F9xA(v, W7.d.roundToInt(f5)), 0, 10, null);
    }

    public final ContentPainterModifier copy(Painter painter0, g g0, B b0, float f, d0 d00) {
        return new ContentPainterModifier(painter0, g0, b0, f, d00);
    }

    public static ContentPainterModifier copy$default(ContentPainterModifier contentPainterModifier0, Painter painter0, g g0, B b0, float f, d0 d00, int v, Object object0) {
        if((v & 1) != 0) {
            painter0 = contentPainterModifier0.d;
        }
        if((v & 2) != 0) {
            g0 = contentPainterModifier0.e;
        }
        if((v & 4) != 0) {
            b0 = contentPainterModifier0.f;
        }
        if((v & 8) != 0) {
            f = contentPainterModifier0.g;
        }
        if((v & 16) != 0) {
            d00 = contentPainterModifier0.h;
        }
        return contentPainterModifier0.copy(painter0, g0, b0, f, d00);
    }

    @Override  // androidx.compose.ui.draw.h
    public void draw(f f0) {
        long v = this.b(((Y)f0).getSize-NH-jbRc());
        long v1 = UtilsKt.toIntSize-uvyYCjk(v);
        long v2 = UtilsKt.toIntSize-uvyYCjk(((Y)f0).getSize-NH-jbRc());
        LayoutDirection layoutDirection0 = ((Y)f0).getLayoutDirection();
        long v3 = this.e.align-KFBX0sM(v1, v2, layoutDirection0);
        float f1 = (float)u.component1-impl(v3);
        float f2 = (float)u.component2-impl(v3);
        ((androidx.compose.ui.graphics.drawscope.d)((b)((Y)f0).getDrawContext()).getTransform()).translate(f1, f2);
        this.d.draw-x_KDEd0(((Y)f0), v, this.g, this.h);
        ((androidx.compose.ui.graphics.drawscope.d)((b)((Y)f0).getDrawContext()).getTransform()).translate(-f1, -f2);
        ((Y)f0).drawContent();
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ContentPainterModifier)) {
            return false;
        }
        if(!A.areEqual(this.d, ((ContentPainterModifier)object0).d)) {
            return false;
        }
        if(!A.areEqual(this.e, ((ContentPainterModifier)object0).e)) {
            return false;
        }
        if(!A.areEqual(this.f, ((ContentPainterModifier)object0).f)) {
            return false;
        }
        return Float.compare(this.g, ((ContentPainterModifier)object0).g) == 0 ? A.areEqual(this.h, ((ContentPainterModifier)object0).h) : false;
    }

    @Override  // androidx.compose.ui.layout.U, androidx.compose.ui.draw.h
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.layout.U, androidx.compose.ui.draw.h
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    @Override
    public int hashCode() {
        int v = e.a(this.g, (this.f.hashCode() + (this.e.hashCode() + this.d.hashCode() * 0x1F) * 0x1F) * 0x1F, 0x1F);
        return this.h == null ? v : v + this.h.hashCode();
    }

    @Override  // androidx.compose.ui.layout.U
    public int maxIntrinsicHeight(K k0, J j0, int v) {
        if(this.d.getIntrinsicSize-NH-jbRc() != r.Companion.getUnspecified-NH-jbRc()) {
            int v1 = j0.maxIntrinsicHeight(c.getMaxWidth-impl(this.c(d.Constraints$default(0, v, 0, 0, 13, null))));
            return Math.max(W7.d.roundToInt(r.getHeight-impl(this.b(s.Size(v, v1)))), v1);
        }
        return j0.maxIntrinsicHeight(v);
    }

    @Override  // androidx.compose.ui.layout.U
    public int maxIntrinsicWidth(K k0, J j0, int v) {
        if(this.d.getIntrinsicSize-NH-jbRc() != r.Companion.getUnspecified-NH-jbRc()) {
            int v1 = j0.maxIntrinsicWidth(c.getMaxHeight-impl(this.c(d.Constraints$default(0, 0, 0, v, 7, null))));
            return Math.max(W7.d.roundToInt(r.getWidth-impl(this.b(s.Size(v1, v)))), v1);
        }
        return j0.maxIntrinsicWidth(v);
    }

    @Override  // androidx.compose.ui.layout.U
    public o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        androidx.compose.ui.layout.N0 n00 = m00.measure-BRTryo0(this.c(v));
        return q0.layout$default(q00, n00.getWidth(), n00.getHeight(), null, new l() {
            final androidx.compose.ui.layout.N0 $placeable;

            {
                this.$placeable = n00;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                M0.placeRelative$default(m00, this.$placeable, 0, 0, 0.0f, 4, null);
            }
        }, 4, null);
    }

    @Override  // androidx.compose.ui.layout.U
    public int minIntrinsicHeight(K k0, J j0, int v) {
        if(this.d.getIntrinsicSize-NH-jbRc() != r.Companion.getUnspecified-NH-jbRc()) {
            int v1 = j0.minIntrinsicHeight(c.getMaxWidth-impl(this.c(d.Constraints$default(0, v, 0, 0, 13, null))));
            return Math.max(W7.d.roundToInt(r.getHeight-impl(this.b(s.Size(v, v1)))), v1);
        }
        return j0.minIntrinsicHeight(v);
    }

    @Override  // androidx.compose.ui.layout.U
    public int minIntrinsicWidth(K k0, J j0, int v) {
        if(this.d.getIntrinsicSize-NH-jbRc() != r.Companion.getUnspecified-NH-jbRc()) {
            int v1 = j0.minIntrinsicWidth(c.getMaxHeight-impl(this.c(d.Constraints$default(0, 0, 0, v, 7, null))));
            return Math.max(W7.d.roundToInt(r.getWidth-impl(this.b(s.Size(v1, v)))), v1);
        }
        return j0.minIntrinsicWidth(v);
    }

    @Override  // androidx.compose.ui.layout.U, androidx.compose.ui.draw.h
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        return "ContentPainterModifier(painter=" + this.d + ", alignment=" + this.e + ", contentScale=" + this.f + ", alpha=" + this.g + ", colorFilter=" + this.h + ')';
    }
}

