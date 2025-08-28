package androidx.compose.ui.graphics.drawscope;

import O.i;
import O.r;
import U7.l;
import androidx.compose.ui.graphics.A0;
import androidx.compose.ui.graphics.B1;
import androidx.compose.ui.graphics.D1;
import androidx.compose.ui.graphics.K;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.Q0;
import androidx.compose.ui.graphics.S0;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.W0;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.o;
import androidx.compose.ui.graphics.q0;
import androidx.compose.ui.graphics.q;
import androidx.compose.ui.unit.LayoutDirection;
import g0.e;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.f;
import kotlin.jvm.internal.A;

public final class c implements DrawScope {
    public final a b;
    public final b c;
    public o d;
    public o e;

    public c() {
        super();
        this.b = new a(null, null, null, 0L, 15, null);
        this.c = new b(this);
    }

    public static Q0 b(c c0, long v, j j0, float f, d0 d00, int v1) {
        int v2 = DrawScope.Companion.getDefaultFilterQuality-f-v9h1I();
        Q0 q00 = c0.h(j0);
        if(f != 1.0f) {
            v = b0.copy-wmQWz5c$default(v, b0.getAlpha-impl(v) * f, 0.0f, 0.0f, 0.0f, 14, null);
        }
        if(!b0.equals-impl0(((o)q00).getColor-0d7_KjU(), v)) {
            ((o)q00).setColor-8_81llA(v);
        }
        if(((o)q00).getShader() != null) {
            ((o)q00).setShader(null);
        }
        if(!A.areEqual(((o)q00).getColorFilter(), d00)) {
            ((o)q00).setColorFilter(d00);
        }
        if(!K.equals-impl0(((o)q00).getBlendMode-0nO6VwU(), v1)) {
            ((o)q00).setBlendMode-s9anfk8(v1);
        }
        if(!q0.equals-impl0(((o)q00).getFilterQuality-f-v9h1I(), v2)) {
            ((o)q00).setFilterQuality-vDHp3xo(v2);
        }
        return q00;
    }

    public final Q0 c(P p0, j j0, float f, d0 d00, int v, int v1) {
        Q0 q00 = this.h(j0);
        if(p0 == null) {
            if(((o)q00).getShader() != null) {
                ((o)q00).setShader(null);
            }
            long v2 = ((o)q00).getColor-0d7_KjU();
            a0 a00 = b0.Companion;
            if(!b0.equals-impl0(v2, a00.getBlack-0d7_KjU())) {
                ((o)q00).setColor-8_81llA(a00.getBlack-0d7_KjU());
            }
            if(((o)q00).getAlpha() != f) {
                ((o)q00).setAlpha(f);
            }
        }
        else {
            p0.applyTo-Pq9zytI(this.getSize-NH-jbRc(), q00, f);
        }
        if(!A.areEqual(((o)q00).getColorFilter(), d00)) {
            ((o)q00).setColorFilter(d00);
        }
        if(!K.equals-impl0(((o)q00).getBlendMode-0nO6VwU(), v)) {
            ((o)q00).setBlendMode-s9anfk8(v);
        }
        if(!q0.equals-impl0(((o)q00).getFilterQuality-f-v9h1I(), v1)) {
            ((o)q00).setFilterQuality-vDHp3xo(v1);
        }
        return q00;
    }

    public static Q0 d(c c0, P p0, j j0, float f, d0 d00, int v) {
        return c0.c(p0, j0, f, d00, v, DrawScope.Companion.getDefaultFilterQuality-f-v9h1I());
    }

    public final void draw-yzxVdVo(e e0, LayoutDirection layoutDirection0, T t0, long v, l l0) {
        a a0 = this.getDrawParams();
        a a1 = this.getDrawParams();
        a1.setDensity(e0);
        a1.setLayoutDirection(layoutDirection0);
        a1.setCanvas(t0);
        a1.setSize-uvyYCjk(v);
        t0.save();
        l0.invoke(this);
        t0.restore();
        a a2 = this.getDrawParams();
        a2.setDensity(a0.component1());
        a2.setLayoutDirection(a0.component2());
        a2.setCanvas(a0.component3());
        a2.setSize-uvyYCjk(a0.component4-NH-jbRc());
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public void drawArc-illE91I(P p0, float f, float f1, boolean z, long v, long v1, float f2, j j0, d0 d00, int v2) {
        this.b.getCanvas().drawArc(i.getX-impl(v), i.getY-impl(v), r.getWidth-impl(v1) + i.getX-impl(v), r.getHeight-impl(v1) + i.getY-impl(v), f, f1, z, c.d(this, p0, j0, f2, d00, v2));
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public void drawArc-yD3GUKo(long v, float f, float f1, boolean z, long v1, long v2, float f2, j j0, d0 d00, int v3) {
        float f3 = r.getWidth-impl(v2);
        float f4 = r.getHeight-impl(v2);
        Q0 q00 = c.b(this, v, j0, f2, d00, v3);
        this.b.getCanvas().drawArc(i.getX-impl(v1), i.getY-impl(v1), f3 + i.getX-impl(v1), f4 + i.getY-impl(v1), f, f1, z, q00);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public void drawCircle-V9BoPsw(P p0, float f, long v, float f1, j j0, d0 d00, int v1) {
        Q0 q00 = c.d(this, p0, j0, f1, d00, v1);
        this.b.getCanvas().drawCircle-9KIMszo(v, f, q00);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public void drawCircle-VaOC9Bg(long v, float f, long v1, float f1, j j0, d0 d00, int v2) {
        Q0 q00 = c.b(this, v, j0, f1, d00, v2);
        this.b.getCanvas().drawCircle-9KIMszo(v1, f, q00);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    @f
    public void drawImage-9jGpkUE(A0 a00, long v, long v1, long v2, long v3, float f, j j0, d0 d00, int v4) {
        Q0 q00 = c.d(this, null, j0, f, d00, v4);
        this.b.getCanvas().drawImageRect-HPBpro0(a00, v, v1, v2, v3, q00);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public void drawImage-AZ2fEMs(A0 a00, long v, long v1, long v2, long v3, float f, j j0, d0 d00, int v4, int v5) {
        Q0 q00 = this.c(null, j0, f, d00, v4, v5);
        this.b.getCanvas().drawImageRect-HPBpro0(a00, v, v1, v2, v3, q00);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public void drawImage-gbVJVH8(A0 a00, long v, float f, j j0, d0 d00, int v1) {
        Q0 q00 = c.d(this, null, j0, f, d00, v1);
        this.b.getCanvas().drawImage-d-4ec7I(a00, v, q00);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public void drawLine-1RTmtNc(P p0, long v, long v1, float f, int v2, W0 w00, float f1, d0 d00, int v3) {
        Q0 q00 = c.f(this, p0, f, v2, D1.Companion.getMiter-LxFBmk8(), w00, f1, d00, v3);
        this.b.getCanvas().drawLine-Wko1d7g(v, v1, q00);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public void drawLine-NGM6Ib0(long v, long v1, long v2, float f, int v3, W0 w00, float f1, d0 d00, int v4) {
        Q0 q00 = c.e(this, v, f, v3, D1.Companion.getMiter-LxFBmk8(), w00, f1, d00, v4);
        this.b.getCanvas().drawLine-Wko1d7g(v1, v2, q00);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public void drawOval-AsUm42w(P p0, long v, long v1, float f, j j0, d0 d00, int v2) {
        float f1 = r.getWidth-impl(v1);
        float f2 = r.getHeight-impl(v1);
        Q0 q00 = c.d(this, p0, j0, f, d00, v2);
        this.b.getCanvas().drawOval(i.getX-impl(v), i.getY-impl(v), f1 + i.getX-impl(v), f2 + i.getY-impl(v), q00);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public void drawOval-n-J9OG0(long v, long v1, long v2, float f, j j0, d0 d00, int v3) {
        float f1 = r.getWidth-impl(v2);
        float f2 = r.getHeight-impl(v2);
        Q0 q00 = c.b(this, v, j0, f, d00, v3);
        this.b.getCanvas().drawOval(i.getX-impl(v1), i.getY-impl(v1), f1 + i.getX-impl(v1), f2 + i.getY-impl(v1), q00);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public void drawPath-GBMwjPU(U0 u00, P p0, float f, j j0, d0 d00, int v) {
        Q0 q00 = c.d(this, p0, j0, f, d00, v);
        this.b.getCanvas().drawPath(u00, q00);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public void drawPath-LG529CI(U0 u00, long v, float f, j j0, d0 d00, int v1) {
        Q0 q00 = c.b(this, v, j0, f, d00, v1);
        this.b.getCanvas().drawPath(u00, q00);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public void drawPoints-F8ZwMP8(List list0, int v, long v1, float f, int v2, W0 w00, float f1, d0 d00, int v3) {
        Q0 q00 = c.e(this, v1, f, v2, D1.Companion.getMiter-LxFBmk8(), w00, f1, d00, v3);
        this.b.getCanvas().drawPoints-O7TthRY(v, list0, q00);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public void drawPoints-Gsft0Ws(List list0, int v, P p0, float f, int v1, W0 w00, float f1, d0 d00, int v2) {
        Q0 q00 = c.f(this, p0, f, v1, D1.Companion.getMiter-LxFBmk8(), w00, f1, d00, v2);
        this.b.getCanvas().drawPoints-O7TthRY(v, list0, q00);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public void drawRect-AsUm42w(P p0, long v, long v1, float f, j j0, d0 d00, int v2) {
        float f1 = r.getWidth-impl(v1);
        float f2 = r.getHeight-impl(v1);
        Q0 q00 = c.d(this, p0, j0, f, d00, v2);
        this.b.getCanvas().drawRect(i.getX-impl(v), i.getY-impl(v), f1 + i.getX-impl(v), f2 + i.getY-impl(v), q00);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public void drawRect-n-J9OG0(long v, long v1, long v2, float f, j j0, d0 d00, int v3) {
        float f1 = r.getWidth-impl(v2);
        float f2 = r.getHeight-impl(v2);
        Q0 q00 = c.b(this, v, j0, f, d00, v3);
        this.b.getCanvas().drawRect(i.getX-impl(v1), i.getY-impl(v1), f1 + i.getX-impl(v1), f2 + i.getY-impl(v1), q00);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public void drawRoundRect-ZuiqVtQ(P p0, long v, long v1, long v2, float f, j j0, d0 d00, int v3) {
        float f1 = r.getWidth-impl(v1);
        float f2 = r.getHeight-impl(v1);
        Q0 q00 = c.d(this, p0, j0, f, d00, v3);
        this.b.getCanvas().drawRoundRect(i.getX-impl(v), i.getY-impl(v), i.getX-impl(v) + f1, i.getY-impl(v) + f2, O.b.getX-impl(v2), O.b.getY-impl(v2), q00);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public void drawRoundRect-u-Aw5IA(long v, long v1, long v2, long v3, j j0, float f, d0 d00, int v4) {
        float f1 = r.getWidth-impl(v2);
        float f2 = r.getHeight-impl(v2);
        Q0 q00 = c.b(this, v, j0, f, d00, v4);
        this.b.getCanvas().drawRoundRect(i.getX-impl(v1), i.getY-impl(v1), f1 + i.getX-impl(v1), f2 + i.getY-impl(v1), O.b.getX-impl(v3), O.b.getY-impl(v3), q00);
    }

    public static Q0 e(c c0, long v, float f, int v1, int v2, W0 w00, float f1, d0 d00, int v3) {
        int v4 = DrawScope.Companion.getDefaultFilterQuality-f-v9h1I();
        Q0 q00 = c0.g();
        long v5 = f1 == 1.0f ? v : b0.copy-wmQWz5c$default(v, b0.getAlpha-impl(v) * f1, 0.0f, 0.0f, 0.0f, 14, null);
        o o0 = (o)q00;
        if(!b0.equals-impl0(o0.getColor-0d7_KjU(), v5)) {
            o0.setColor-8_81llA(v5);
        }
        if(o0.getShader() != null) {
            o0.setShader(null);
        }
        if(!A.areEqual(o0.getColorFilter(), d00)) {
            o0.setColorFilter(d00);
        }
        if(!K.equals-impl0(o0.getBlendMode-0nO6VwU(), v3)) {
            o0.setBlendMode-s9anfk8(v3);
        }
        if(o0.getStrokeWidth() != f) {
            o0.setStrokeWidth(f);
        }
        if(o0.getStrokeMiterLimit() != 4.0f) {
            o0.setStrokeMiterLimit(4.0f);
        }
        if(!B1.equals-impl0(o0.getStrokeCap-KaPHkGw(), v1)) {
            o0.setStrokeCap-BeK7IIE(v1);
        }
        if(!D1.equals-impl0(o0.getStrokeJoin-LxFBmk8(), v2)) {
            o0.setStrokeJoin-Ww9F2mQ(v2);
        }
        if(!A.areEqual(o0.getPathEffect(), w00)) {
            o0.setPathEffect(w00);
        }
        if(!q0.equals-impl0(o0.getFilterQuality-f-v9h1I(), v4)) {
            o0.setFilterQuality-vDHp3xo(v4);
        }
        return q00;
    }

    public static Q0 f(c c0, P p0, float f, int v, int v1, W0 w00, float f1, d0 d00, int v2) {
        int v3 = DrawScope.Companion.getDefaultFilterQuality-f-v9h1I();
        Q0 q00 = c0.g();
        if(p0 != null) {
            p0.applyTo-Pq9zytI(c0.getSize-NH-jbRc(), q00, f1);
        }
        else if(((o)q00).getAlpha() != f1) {
            ((o)q00).setAlpha(f1);
        }
        if(!A.areEqual(((o)q00).getColorFilter(), d00)) {
            ((o)q00).setColorFilter(d00);
        }
        if(!K.equals-impl0(((o)q00).getBlendMode-0nO6VwU(), v2)) {
            ((o)q00).setBlendMode-s9anfk8(v2);
        }
        if(((o)q00).getStrokeWidth() != f) {
            ((o)q00).setStrokeWidth(f);
        }
        if(((o)q00).getStrokeMiterLimit() != 4.0f) {
            ((o)q00).setStrokeMiterLimit(4.0f);
        }
        if(!B1.equals-impl0(((o)q00).getStrokeCap-KaPHkGw(), v)) {
            ((o)q00).setStrokeCap-BeK7IIE(v);
        }
        if(!D1.equals-impl0(((o)q00).getStrokeJoin-LxFBmk8(), v1)) {
            ((o)q00).setStrokeJoin-Ww9F2mQ(v1);
        }
        if(!A.areEqual(((o)q00).getPathEffect(), w00)) {
            ((o)q00).setPathEffect(w00);
        }
        if(!q0.equals-impl0(((o)q00).getFilterQuality-f-v9h1I(), v3)) {
            ((o)q00).setFilterQuality-vDHp3xo(v3);
        }
        return q00;
    }

    public final Q0 g() {
        o o0 = this.e;
        if(o0 == null) {
            Q0 q00 = q.Paint();
            int v = S0.Companion.getStroke-TiuSbCo();
            o0 = (o)q00;
            o0.setStyle-k9PVt8s(v);
            this.e = o0;
        }
        return o0;
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public long getCenter-F1C5BW0() {
        return DrawScope.super.getCenter-F1C5BW0();
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public float getDensity() {
        return this.b.getDensity().getDensity();
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public g getDrawContext() {
        return this.c;
    }

    public final a getDrawParams() {
        return this.b;
    }

    public static void getDrawParams$annotations() {
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public float getFontScale() {
        return this.b.getDensity().getFontScale();
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public LayoutDirection getLayoutDirection() {
        return this.b.getLayoutDirection();
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public long getSize-NH-jbRc() {
        return DrawScope.super.getSize-NH-jbRc();
    }

    public final Q0 h(j j0) {
        if(A.areEqual(j0, m.INSTANCE)) {
            o o0 = this.d;
            if(o0 == null) {
                o0 = (o)q.Paint();
                o0.setStyle-k9PVt8s(S0.Companion.getFill-TiuSbCo());
                this.d = o0;
                return o0;
            }
            return o0;
        }
        if(!(j0 instanceof androidx.compose.ui.graphics.drawscope.o)) {
            throw new NoWhenBranchMatchedException();
        }
        Q0 q00 = this.g();
        if(((o)q00).getStrokeWidth() != ((androidx.compose.ui.graphics.drawscope.o)j0).getWidth()) {
            ((o)q00).setStrokeWidth(((androidx.compose.ui.graphics.drawscope.o)j0).getWidth());
        }
        if(!B1.equals-impl0(((o)q00).getStrokeCap-KaPHkGw(), ((androidx.compose.ui.graphics.drawscope.o)j0).getCap-KaPHkGw())) {
            ((o)q00).setStrokeCap-BeK7IIE(((androidx.compose.ui.graphics.drawscope.o)j0).getCap-KaPHkGw());
        }
        if(((o)q00).getStrokeMiterLimit() != ((androidx.compose.ui.graphics.drawscope.o)j0).getMiter()) {
            ((o)q00).setStrokeMiterLimit(((androidx.compose.ui.graphics.drawscope.o)j0).getMiter());
        }
        if(!D1.equals-impl0(((o)q00).getStrokeJoin-LxFBmk8(), ((androidx.compose.ui.graphics.drawscope.o)j0).getJoin-LxFBmk8())) {
            ((o)q00).setStrokeJoin-Ww9F2mQ(((androidx.compose.ui.graphics.drawscope.o)j0).getJoin-LxFBmk8());
        }
        if(!A.areEqual(((o)q00).getPathEffect(), ((androidx.compose.ui.graphics.drawscope.o)j0).getPathEffect())) {
            ((o)q00).setPathEffect(((androidx.compose.ui.graphics.drawscope.o)j0).getPathEffect());
        }
        return q00;
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public void record-JVtK1S4(GraphicsLayer graphicsLayer0, long v, l l0) {
        DrawScope.super.record-JVtK1S4(graphicsLayer0, v, l0);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public int roundToPx--R2X_6o(long v) {
        return super.roundToPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public int roundToPx-0680j_4(float f) {
        return super.roundToPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public float toDp-GaN1DYA(long v) {
        return super.toDp-GaN1DYA(v);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public float toDp-u2uoSUM(float f) {
        return super.toDp-u2uoSUM(f);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public float toDp-u2uoSUM(int v) {
        return super.toDp-u2uoSUM(v);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public long toDpSize-k-rfVVM(long v) {
        return super.toDpSize-k-rfVVM(v);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public float toPx--R2X_6o(long v) {
        return super.toPx--R2X_6o(v);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public float toPx-0680j_4(float f) {
        return super.toPx-0680j_4(f);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public O.l toRect(g0.o o0) {
        return super.toRect(o0);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public long toSize-XkaWNTQ(long v) {
        return super.toSize-XkaWNTQ(v);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public long toSp-0xMU5do(float f) {
        return super.toSp-0xMU5do(f);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public long toSp-kPz2Gy4(float f) {
        return super.toSp-kPz2Gy4(f);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.DrawScope
    public long toSp-kPz2Gy4(int v) {
        return super.toSp-kPz2Gy4(v);
    }
}

