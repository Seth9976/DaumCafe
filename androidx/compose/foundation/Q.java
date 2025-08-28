package androidx.compose.foundation;

import O.l;
import O.p;
import androidx.compose.ui.draw.CacheDrawModifierNodeImpl;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.e;
import androidx.compose.ui.draw.i;
import androidx.compose.ui.draw.j;
import androidx.compose.ui.graphics.A0;
import androidx.compose.ui.graphics.C0;
import androidx.compose.ui.graphics.D0;
import androidx.compose.ui.graphics.J;
import androidx.compose.ui.graphics.K;
import androidx.compose.ui.graphics.L0;
import androidx.compose.ui.graphics.N0;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.V;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.graphics.c1;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.a;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.c;
import androidx.compose.ui.graphics.drawscope.d;
import androidx.compose.ui.graphics.r;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.node.m;
import androidx.compose.ui.unit.LayoutDirection;
import g0.B;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.jvm.internal.s;

public final class q extends m {
    public static final int $stable = 8;
    public o q;
    public float r;
    public P s;
    public w1 t;
    public final e u;

    public q(float f, P p0, w1 w10, s s0) {
        super();
        this.r = f;
        this.s = p0;
        this.t = w10;
        this.u = (e)this.b(i.CacheDrawModifierNode(new BorderModifierNode.drawWithCacheModifierNode.1(this)));
    }

    public static final j access$drawGenericBorder(q q0, CacheDrawScope cacheDrawScope0, P p0, L0 l00, boolean z, float f) {
        b b1;
        long v9;
        int v8;
        long v7;
        b b0;
        long v6;
        float f5;
        float f4;
        float f3;
        androidx.compose.ui.graphics.drawscope.o o2;
        T t1;
        A0 a01;
        d0 d00;
        int v2;
        C0 c00 = null;
        q0.getClass();
        if(z) {
            return cacheDrawScope0.onDrawWithContent(new BorderModifierNode.drawGenericBorder.1(l00, p0));
        }
        if(p0 instanceof x1) {
            int v = C0.Companion.getAlpha8-_sVssgQ();
            long v1 = ((x1)p0).getValue-0d7_KjU();
            v2 = v;
            d00 = c0.tint-xETnrds$default(d0.Companion, v1, 0, 2, null);
        }
        else {
            v2 = C0.Companion.getArgb8888-_sVssgQ();
            d00 = null;
        }
        l l0 = ((r)l00.getPath()).getBounds();
        if(q0.q == null) {
            q0.q = new o(null, null, null, null, 15, null);
        }
        o o0 = q0.q;
        A.checkNotNull(o0);
        U0 u00 = o0.obtainPath();
        ((r)u00).reset();
        U0.addRect$default(((r)u00), l0, null, 2, null);
        ((r)u00).op-N5in7k0(((r)u00), l00.getPath(), c1.Companion.getDifference-b3I0S0c());
        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
        long v3 = B.IntSize(((int)(((float)Math.ceil(l0.getWidth())))), ((int)(((float)Math.ceil(l0.getHeight())))));
        o o1 = q0.q;
        A.checkNotNull(o1);
        A0 a00 = o1.a;
        T t0 = o1.b;
        C0 c01 = a00 == null ? null : C0.box-impl(((androidx.compose.ui.graphics.l)a00).getConfig-_sVssgQ());
        boolean z1 = false;
        if((c01 == null ? false : C0.equals-impl0(c01.unbox-impl(), C0.Companion.getArgb8888-_sVssgQ()))) {
            z1 = true;
        }
        else {
            if(a00 != null) {
                c00 = C0.box-impl(((androidx.compose.ui.graphics.l)a00).getConfig-_sVssgQ());
            }
            if(C0.equals-impl(v2, c00)) {
                z1 = true;
            }
        }
        if(a00 == null || t0 == null || O.r.getWidth-impl(cacheDrawScope0.getSize-NH-jbRc()) > ((float)((androidx.compose.ui.graphics.l)a00).getWidth()) || O.r.getHeight-impl(cacheDrawScope0.getSize-NH-jbRc()) > ((float)((androidx.compose.ui.graphics.l)a00).getHeight()) || !z1) {
            A0 a02 = D0.ImageBitmap-x__-hDU$default(g0.A.getWidth-impl(v3), g0.A.getHeight-impl(v3), v2, false, null, 24, null);
            o1.a = a02;
            T t2 = V.Canvas(a02);
            o1.b = t2;
            a01 = a02;
            t1 = t2;
        }
        else {
            a01 = a00;
            t1 = t0;
        }
        c c0 = o1.c;
        if(c0 == null) {
            c0 = new c();
            o1.c = c0;
        }
        long v4 = B.toSize-ozmzZPI(v3);
        LayoutDirection layoutDirection0 = cacheDrawScope0.getLayoutDirection();
        a a0 = c0.getDrawParams();
        g0.e e0 = a0.component1();
        LayoutDirection layoutDirection1 = a0.component2();
        T t3 = a0.component3();
        long v5 = a0.component4-NH-jbRc();
        a a1 = c0.getDrawParams();
        a1.setDensity(cacheDrawScope0);
        a1.setLayoutDirection(layoutDirection0);
        a1.setCanvas(t1);
        a1.setSize-uvyYCjk(v4);
        t1.save();
        J j0 = K.Companion;
        DrawScope.drawRect-n-J9OG0$default(c0, b0.Companion.getBlack-0d7_KjU(), 0L, v4, 0.0f, null, null, j0.getClear-0nO6VwU(), 58, null);
        float f1 = l0.getLeft();
        float f2 = -l0.getTop();
        ((d)((b)c0.getDrawContext()).getTransform()).translate(-f1, f2);
        try {
            o2 = new androidx.compose.ui.graphics.drawscope.o(f * 2.0f, 0.0f, 0, 0, null, 30, null);
        }
        catch(Throwable throwable0) {
            f3 = -f1;
            ((d)((b)c0.getDrawContext()).getTransform()).translate(-f3, -f2);
            throw throwable0;
        }
        try {
            DrawScope.drawPath-GBMwjPU$default(c0, l00.getPath(), p0, 0.0f, o2, null, 0, 52, null);
            f4 = (O.r.getWidth-impl(c0.getSize-NH-jbRc()) + 1.0f) / O.r.getWidth-impl(c0.getSize-NH-jbRc());
            f5 = (O.r.getHeight-impl(c0.getSize-NH-jbRc()) + 1.0f) / O.r.getHeight-impl(c0.getSize-NH-jbRc());
            v6 = c0.getCenter-F1C5BW0();
            b0 = (b)c0.getDrawContext();
            v7 = b0.getSize-NH-jbRc();
            b0.getCanvas().save();
        }
        catch(Throwable throwable0) {
            f3 = -f1;
            ((d)((b)c0.getDrawContext()).getTransform()).translate(-f3, -f2);
            throw throwable0;
        }
        try {
            ((d)b0.getTransform()).scale-0AR0LA0(f4, f5, v6);
            v8 = j0.getClear-0nO6VwU();
        }
        catch(Throwable throwable1) {
            v9 = v7;
            b1 = b0;
            f3 = -f1;
            goto label_95;
        }
        r r0 = (r)u00;
        b1 = b0;
        try {
            DrawScope.drawPath-GBMwjPU$default(c0, r0, p0, 0.0f, null, null, v8, 28, null);
            goto label_100;
        }
        catch(Throwable throwable1) {
            f3 = -f1;
            v9 = v7;
        }
        try {
        label_95:
            b1.getCanvas().restore();
            b1.setSize-uvyYCjk(v9);
            throw throwable1;
        }
        catch(Throwable throwable0) {
            ((d)((b)c0.getDrawContext()).getTransform()).translate(-f3, -f2);
            throw throwable0;
        }
        try {
        label_100:
            b1.getCanvas().restore();
            b1.setSize-uvyYCjk(v7);
        }
        catch(Throwable throwable0) {
            f3 = -f1;
            ((d)((b)c0.getDrawContext()).getTransform()).translate(-f3, -f2);
            throw throwable0;
        }
        ((d)((b)c0.getDrawContext()).getTransform()).translate(--f1, -f2);
        t1.restore();
        a a2 = c0.getDrawParams();
        a2.setDensity(e0);
        a2.setLayoutDirection(layoutDirection1);
        a2.setCanvas(t3);
        a2.setSize-uvyYCjk(v5);
        ((androidx.compose.ui.graphics.l)a01).prepareToDraw();
        ref$ObjectRef0.element = (androidx.compose.ui.graphics.l)a01;
        return cacheDrawScope0.onDrawWithContent(new BorderModifierNode.drawGenericBorder.3(l0, ref$ObjectRef0, v3, d00));
    }

    public static final j access$drawRoundRectBorder-JqoCqck(q q0, CacheDrawScope cacheDrawScope0, P p0, N0 n00, long v, long v1, boolean z, float f) {
        q0.getClass();
        if(p.isSimple(n00.getRoundRect())) {
            return cacheDrawScope0.onDrawWithContent(new BorderModifierNode.drawRoundRectBorder.1(z, p0, n00.getRoundRect().getTopLeftCornerRadius-kKHJgLs(), f / 2.0f, f, v, v1, new androidx.compose.ui.graphics.drawscope.o(f, 0.0f, 0, 0, null, 30, null)));
        }
        if(q0.q == null) {
            q0.q = new o(null, null, null, null, 15, null);
        }
        o o0 = q0.q;
        A.checkNotNull(o0);
        return cacheDrawScope0.onDrawWithContent(new BorderModifierNode.drawRoundRectBorder.2(androidx.compose.foundation.p.access$createRoundRectPath(o0.obtainPath(), n00.getRoundRect(), f, z), p0));
    }

    public final P getBrush() {
        return this.s;
    }

    public final w1 getShape() {
        return this.t;
    }

    public final float getWidth-D9Ej5fM() {
        return this.r;
    }

    public final void setBrush(P p0) {
        if(!A.areEqual(this.s, p0)) {
            this.s = p0;
            ((CacheDrawModifierNodeImpl)this.u).invalidateDrawCache();
        }
    }

    public final void setShape(w1 w10) {
        if(!A.areEqual(this.t, w10)) {
            this.t = w10;
            ((CacheDrawModifierNodeImpl)this.u).invalidateDrawCache();
        }
    }

    public final void setWidth-0680j_4(float f) {
        if(!g0.j.equals-impl0(this.r, f)) {
            this.r = f;
            ((CacheDrawModifierNodeImpl)this.u).invalidateDrawCache();
        }
    }
}

