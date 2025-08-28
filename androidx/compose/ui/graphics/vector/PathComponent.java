package androidx.compose.ui.graphics.vector;

import U7.a;
import androidx.compose.ui.graphics.B;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.a1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.o;
import androidx.compose.ui.graphics.r;
import androidx.compose.ui.graphics.y;
import androidx.compose.ui.graphics.z;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.n;

public final class PathComponent extends F {
    public static final int $stable = 8;
    public String b;
    public P c;
    public float d;
    public List e;
    public int f;
    public float g;
    public float h;
    public P i;
    public int j;
    public int k;
    public float l;
    public float m;
    public float n;
    public float o;
    public boolean p;
    public boolean q;
    public boolean r;
    public o s;
    public final U0 t;
    public U0 u;
    public final l v;

    public PathComponent() {
        super(null);
        this.b = "";
        this.d = 1.0f;
        this.e = K.getEmptyPath();
        this.f = K.getDefaultFillType();
        this.g = 1.0f;
        this.j = K.getDefaultStrokeLineCap();
        this.k = K.getDefaultStrokeLineJoin();
        this.l = 4.0f;
        this.n = 1.0f;
        this.p = true;
        this.q = true;
        U0 u00 = B.Path();
        this.t = u00;
        this.u = u00;
        this.v = n.lazy(LazyThreadSafetyMode.NONE, androidx.compose.ui.graphics.vector.PathComponent.pathMeasure.2.INSTANCE);

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/graphics/a1;", "invoke", "()Landroidx/compose/ui/graphics/a1;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.graphics.vector.PathComponent.pathMeasure.2 extends Lambda implements a {
            public static final androidx.compose.ui.graphics.vector.PathComponent.pathMeasure.2 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.PathComponent.pathMeasure.2.INSTANCE = new androidx.compose.ui.graphics.vector.PathComponent.pathMeasure.2();
            }

            public androidx.compose.ui.graphics.vector.PathComponent.pathMeasure.2() {
                super(0);
            }

            public final a1 invoke() {
                return z.PathMeasure();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }

    public final void a() {
        U0 u00 = this.t;
        if(Float.compare(this.m, 0.0f) == 0 && this.n == 1.0f) {
            this.u = u00;
            return;
        }
        if(A.areEqual(this.u, u00)) {
            this.u = B.Path();
        }
        else {
            int v = ((r)this.u).getFillType-Rg-k1Os();
            ((r)this.u).rewind();
            ((r)this.u).setFillType-oQ8Xj4U(v);
        }
        l l0 = this.v;
        ((y)(((a1)l0.getValue()))).setPath(u00, false);
        float f = ((y)(((a1)l0.getValue()))).getLength();
        float f1 = (this.m + this.o) % 1.0f * f;
        float f2 = (this.n + this.o) % 1.0f * f;
        if(Float.compare(f1, f2) > 0) {
            ((y)(((a1)l0.getValue()))).getSegment(f1, f, this.u, true);
            ((y)(((a1)l0.getValue()))).getSegment(0.0f, f2, this.u, true);
            return;
        }
        ((y)(((a1)l0.getValue()))).getSegment(f1, f2, this.u, true);
    }

    @Override  // androidx.compose.ui.graphics.vector.F
    public void draw(DrawScope drawScope0) {
        if(this.p) {
            E.toPath(this.e, this.t);
            this.a();
        }
        else if(this.r) {
            this.a();
        }
        this.p = false;
        this.r = false;
        P p0 = this.c;
        if(p0 != null) {
            DrawScope.drawPath-GBMwjPU$default(drawScope0, this.u, p0, this.d, null, null, 0, 56, null);
        }
        P p1 = this.i;
        if(p1 != null) {
            o o0 = this.s;
            if(this.q || o0 == null) {
                o0 = new o(this.h, this.l, this.j, this.k, null, 16, null);
                this.s = o0;
                this.q = false;
            }
            DrawScope.drawPath-GBMwjPU$default(drawScope0, this.u, p1, this.g, o0, null, 0, 0x30, null);
        }
    }

    public final P getFill() {
        return this.c;
    }

    public final float getFillAlpha() {
        return this.d;
    }

    public final String getName() {
        return this.b;
    }

    public final List getPathData() {
        return this.e;
    }

    public final int getPathFillType-Rg-k1Os() {
        return this.f;
    }

    public final P getStroke() {
        return this.i;
    }

    public final float getStrokeAlpha() {
        return this.g;
    }

    public final int getStrokeLineCap-KaPHkGw() {
        return this.j;
    }

    public final int getStrokeLineJoin-LxFBmk8() {
        return this.k;
    }

    public final float getStrokeLineMiter() {
        return this.l;
    }

    public final float getStrokeLineWidth() {
        return this.h;
    }

    public final float getTrimPathEnd() {
        return this.n;
    }

    public final float getTrimPathOffset() {
        return this.o;
    }

    public final float getTrimPathStart() {
        return this.m;
    }

    public final void setFill(P p0) {
        this.c = p0;
        this.invalidate();
    }

    public final void setFillAlpha(float f) {
        this.d = f;
        this.invalidate();
    }

    public final void setName(String s) {
        this.b = s;
        this.invalidate();
    }

    public final void setPathData(List list0) {
        this.e = list0;
        this.p = true;
        this.invalidate();
    }

    public final void setPathFillType-oQ8Xj4U(int v) {
        this.f = v;
        ((r)this.u).setFillType-oQ8Xj4U(v);
        this.invalidate();
    }

    public final void setStroke(P p0) {
        this.i = p0;
        this.invalidate();
    }

    public final void setStrokeAlpha(float f) {
        this.g = f;
        this.invalidate();
    }

    public final void setStrokeLineCap-BeK7IIE(int v) {
        this.j = v;
        this.q = true;
        this.invalidate();
    }

    public final void setStrokeLineJoin-Ww9F2mQ(int v) {
        this.k = v;
        this.q = true;
        this.invalidate();
    }

    public final void setStrokeLineMiter(float f) {
        this.l = f;
        this.q = true;
        this.invalidate();
    }

    public final void setStrokeLineWidth(float f) {
        this.h = f;
        this.q = true;
        this.invalidate();
    }

    public final void setTrimPathEnd(float f) {
        this.n = f;
        this.r = true;
        this.invalidate();
    }

    public final void setTrimPathOffset(float f) {
        this.o = f;
        this.r = true;
        this.invalidate();
    }

    public final void setTrimPathStart(float f) {
        this.m = f;
        this.r = true;
        this.invalidate();
    }

    @Override
    public String toString() {
        return this.t.toString();
    }
}

