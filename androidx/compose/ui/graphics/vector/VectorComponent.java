package androidx.compose.ui.graphics.vector;

import B.e;
import O.i;
import O.r;
import U7.l;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.ui.graphics.A0;
import androidx.compose.ui.graphics.C0;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.d;
import androidx.compose.ui.unit.LayoutDirection;
import g0.B;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class VectorComponent extends F {
    public static final int $stable = 8;
    public final GroupComponent b;
    public String c;
    public boolean d;
    public final a e;
    public U7.a f;
    public final D0 g;
    public d0 h;
    public final D0 i;
    public long j;
    public float k;
    public float l;
    public final l m;

    public VectorComponent(GroupComponent groupComponent0) {
        super(null);
        this.b = groupComponent0;
        groupComponent0.setInvalidateListener$ui_release(new l() {
            {
                VectorComponent.this = vectorComponent0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((F)object0));
                return L.INSTANCE;
            }

            public final void invoke(F f0) {
                VectorComponent.access$doInvalidate(VectorComponent.this);
            }
        });
        this.c = "";
        this.d = true;
        this.e = new a();
        this.f = androidx.compose.ui.graphics.vector.VectorComponent.invalidateCallback.1.INSTANCE;
        this.g = S1.mutableStateOf$default(null, null, 2, null);
        this.i = S1.mutableStateOf$default(r.box-impl(r.Companion.getZero-NH-jbRc()), null, 2, null);
        this.j = r.Companion.getUnspecified-NH-jbRc();
        this.k = 1.0f;
        this.l = 1.0f;
        this.m = new l() {
            {
                VectorComponent.this = vectorComponent0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((DrawScope)object0));
                return L.INSTANCE;
            }

            public final void invoke(DrawScope drawScope0) {
                GroupComponent groupComponent0 = VectorComponent.this.getRoot();
                long v = i.Companion.getZero-F1C5BW0();
                b b0 = (b)drawScope0.getDrawContext();
                long v1 = b0.getSize-NH-jbRc();
                b0.getCanvas().save();
                try {
                    ((d)b0.getTransform()).scale-0AR0LA0(VectorComponent.access$getRootScaleX$p(VectorComponent.this), VectorComponent.access$getRootScaleY$p(VectorComponent.this), v);
                    groupComponent0.draw(drawScope0);
                }
                catch(Throwable throwable0) {
                    e.A(b0, v1);
                    throw throwable0;
                }
                e.A(b0, v1);
            }
        };

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.graphics.vector.VectorComponent.invalidateCallback.1 extends Lambda implements U7.a {
            public static final androidx.compose.ui.graphics.vector.VectorComponent.invalidateCallback.1 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.VectorComponent.invalidateCallback.1.INSTANCE = new androidx.compose.ui.graphics.vector.VectorComponent.invalidateCallback.1();
            }

            public androidx.compose.ui.graphics.vector.VectorComponent.invalidateCallback.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }

    public static final void access$doInvalidate(VectorComponent vectorComponent0) {
        vectorComponent0.d = true;
        vectorComponent0.f.invoke();
    }

    public static final float access$getRootScaleX$p(VectorComponent vectorComponent0) {
        return vectorComponent0.k;
    }

    public static final float access$getRootScaleY$p(VectorComponent vectorComponent0) {
        return vectorComponent0.l;
    }

    @Override  // androidx.compose.ui.graphics.vector.F
    public void draw(DrawScope drawScope0) {
        this.draw(drawScope0, 1.0f, null);
    }

    public final void draw(DrawScope drawScope0, float f, d0 d00) {
        GroupComponent groupComponent0 = this.b;
        int v = !groupComponent0.isTintable() || groupComponent0.getTintColor-0d7_KjU() == 16L || !K.tintableWithAlphaMask(this.getIntrinsicColorFilter$ui_release()) || !K.tintableWithAlphaMask(d00) ? C0.Companion.getArgb8888-_sVssgQ() : C0.Companion.getAlpha8-_sVssgQ();
        if(this.d || !r.equals-impl0(this.j, drawScope0.getSize-NH-jbRc()) || !C0.equals-impl0(v, this.getCacheBitmapConfig-_sVssgQ$ui_release())) {
            this.h = C0.equals-impl0(v, C0.Companion.getAlpha8-_sVssgQ()) ? c0.tint-xETnrds$default(d0.Companion, groupComponent0.getTintColor-0d7_KjU(), 0, 2, null) : null;
            this.k = r.getWidth-impl(drawScope0.getSize-NH-jbRc()) / r.getWidth-impl(this.getViewportSize-NH-jbRc$ui_release());
            this.l = r.getHeight-impl(drawScope0.getSize-NH-jbRc()) / r.getHeight-impl(this.getViewportSize-NH-jbRc$ui_release());
            long v1 = B.IntSize(((int)(((float)Math.ceil(r.getWidth-impl(drawScope0.getSize-NH-jbRc()))))), ((int)(((float)Math.ceil(r.getHeight-impl(drawScope0.getSize-NH-jbRc()))))));
            LayoutDirection layoutDirection0 = drawScope0.getLayoutDirection();
            this.e.drawCachedImage-FqjB98A(v, v1, drawScope0, layoutDirection0, this.m);
            this.d = false;
            this.j = drawScope0.getSize-NH-jbRc();
        }
        if(d00 == null) {
            d00 = this.getIntrinsicColorFilter$ui_release() == null ? this.h : this.getIntrinsicColorFilter$ui_release();
        }
        this.e.drawInto(drawScope0, f, d00);
    }

    public final int getCacheBitmapConfig-_sVssgQ$ui_release() {
        A0 a00 = this.e.getMCachedImage();
        return a00 == null ? C0.Companion.getArgb8888-_sVssgQ() : ((androidx.compose.ui.graphics.l)a00).getConfig-_sVssgQ();
    }

    public final d0 getIntrinsicColorFilter$ui_release() {
        return (d0)this.g.getValue();
    }

    public final U7.a getInvalidateCallback$ui_release() {
        return this.f;
    }

    public final String getName() {
        return this.c;
    }

    public final GroupComponent getRoot() {
        return this.b;
    }

    public final long getViewportSize-NH-jbRc$ui_release() {
        return ((r)this.i.getValue()).unbox-impl();
    }

    public final void setIntrinsicColorFilter$ui_release(d0 d00) {
        this.g.setValue(d00);
    }

    public final void setInvalidateCallback$ui_release(U7.a a0) {
        this.f = a0;
    }

    public final void setName(String s) {
        this.c = s;
    }

    public final void setViewportSize-uvyYCjk$ui_release(long v) {
        r r0 = r.box-impl(v);
        this.i.setValue(r0);
    }

    @Override
    public String toString() {
        String s = "Params: \tname: " + this.c + "\n\tviewportWidth: " + r.getWidth-impl(this.getViewportSize-NH-jbRc$ui_release()) + "\n\tviewportHeight: " + r.getHeight-impl(this.getViewportSize-NH-jbRc$ui_release()) + "\n";
        A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
        return s;
    }
}

