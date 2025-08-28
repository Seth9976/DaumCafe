package androidx.compose.ui.graphics.vector;

import B.e;
import O.r;
import U7.a;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.D1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.u;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.d;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.L;
import kotlin.jvm.internal.s;

public final class VectorPainter extends Painter {
    public static final int $stable = 8;
    public final D0 g;
    public final D0 h;
    public final VectorComponent i;
    public u j;
    public final A0 k;
    public float l;
    public d0 m;
    public int n;

    public VectorPainter() {
        this(null, 1, null);
    }

    public VectorPainter(GroupComponent groupComponent0) {
        super();
        this.g = S1.mutableStateOf$default(r.box-impl(r.Companion.getZero-NH-jbRc()), null, 2, null);
        this.h = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        VectorComponent vectorComponent0 = new VectorComponent(groupComponent0);
        vectorComponent0.setInvalidateCallback$ui_release(new a() {
            {
                VectorPainter.this = vectorPainter0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                if(VectorPainter.access$getDrawCount$p(VectorPainter.this) == VectorPainter.access$getInvalidateCount(VectorPainter.this)) {
                    int v = VectorPainter.access$getInvalidateCount(VectorPainter.this);
                    VectorPainter.access$setInvalidateCount(VectorPainter.this, v + 1);
                }
            }
        });
        this.i = vectorComponent0;
        this.k = D1.mutableIntStateOf(0);
        this.l = 1.0f;
        this.n = -1;
    }

    public VectorPainter(GroupComponent groupComponent0, int v, s s0) {
        if((v & 1) != 0) {
            groupComponent0 = new GroupComponent();
        }
        this(groupComponent0);
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public final boolean a(float f) {
        this.l = f;
        return true;
    }

    public static final int access$getDrawCount$p(VectorPainter vectorPainter0) {
        return vectorPainter0.n;
    }

    public static final int access$getInvalidateCount(VectorPainter vectorPainter0) {
        return vectorPainter0.k.getIntValue();
    }

    public static final void access$setInvalidateCount(VectorPainter vectorPainter0, int v) {
        vectorPainter0.k.setIntValue(v);
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public final boolean b(d0 d00) {
        this.m = d00;
        return true;
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public final void d(DrawScope drawScope0) {
        d0 d00 = this.m;
        VectorComponent vectorComponent0 = this.i;
        if(d00 == null) {
            d00 = vectorComponent0.getIntrinsicColorFilter$ui_release();
        }
        if(!this.getAutoMirror$ui_release() || drawScope0.getLayoutDirection() != LayoutDirection.Rtl) {
            vectorComponent0.draw(drawScope0, this.l, d00);
        }
        else {
            long v = drawScope0.getCenter-F1C5BW0();
            b b0 = (b)drawScope0.getDrawContext();
            long v1 = b0.getSize-NH-jbRc();
            b0.getCanvas().save();
            try {
                ((d)b0.getTransform()).scale-0AR0LA0(-1.0f, 1.0f, v);
                vectorComponent0.draw(drawScope0, this.l, d00);
            }
            catch(Throwable throwable0) {
                e.A(b0, v1);
                throw throwable0;
            }
            e.A(b0, v1);
        }
        this.n = this.k.getIntValue();
    }

    public final boolean getAutoMirror$ui_release() {
        return ((Boolean)this.h.getValue()).booleanValue();
    }

    public final int getBitmapConfig-_sVssgQ$ui_release() {
        return this.i.getCacheBitmapConfig-_sVssgQ$ui_release();
    }

    public final u getComposition$ui_release() {
        return this.j;
    }

    public final d0 getIntrinsicColorFilter$ui_release() {
        return this.i.getIntrinsicColorFilter$ui_release();
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public long getIntrinsicSize-NH-jbRc() {
        return this.getSize-NH-jbRc$ui_release();
    }

    public final String getName$ui_release() {
        return this.i.getName();
    }

    public final long getSize-NH-jbRc$ui_release() {
        return ((r)this.g.getValue()).unbox-impl();
    }

    public final VectorComponent getVector$ui_release() {
        return this.i;
    }

    public final long getViewportSize-NH-jbRc$ui_release() {
        return this.i.getViewportSize-NH-jbRc$ui_release();
    }

    public final void setAutoMirror$ui_release(boolean z) {
        this.h.setValue(Boolean.valueOf(z));
    }

    public final void setComposition$ui_release(u u0) {
        this.j = u0;
    }

    public final void setIntrinsicColorFilter$ui_release(d0 d00) {
        this.i.setIntrinsicColorFilter$ui_release(d00);
    }

    public final void setName$ui_release(String s) {
        this.i.setName(s);
    }

    public final void setSize-uvyYCjk$ui_release(long v) {
        r r0 = r.box-impl(v);
        this.g.setValue(r0);
    }

    public final void setViewportSize-uvyYCjk$ui_release(long v) {
        this.i.setViewportSize-uvyYCjk$ui_release(v);
    }
}

