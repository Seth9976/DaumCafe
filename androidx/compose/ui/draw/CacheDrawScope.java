package androidx.compose.ui.draw;

import O.s;
import U7.a;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.unit.LayoutDirection;
import g0.B;
import g0.e;
import g0.o;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class CacheDrawScope implements e {
    public static final int $stable;
    public d b;
    public j c;
    public f d;
    public a e;

    public CacheDrawScope() {
        super();
        this.b = l.INSTANCE;
    }

    public final d getCacheParams$ui_release() {
        return this.b;
    }

    public final f getContentDrawScope$ui_release() {
        return this.d;
    }

    @Override  // g0.e
    public float getDensity() {
        return this.b.getDensity().getDensity();
    }

    public final j getDrawResult$ui_release() {
        return this.c;
    }

    @Override  // g0.e
    public float getFontScale() {
        return this.b.getDensity().getFontScale();
    }

    public final a getGraphicsContextProvider$ui_release() {
        return this.e;
    }

    public final LayoutDirection getLayoutDirection() {
        return this.b.getLayoutDirection();
    }

    public final long getSize-NH-jbRc() {
        return this.b.getSize-NH-jbRc();
    }

    public final GraphicsLayer obtainGraphicsLayer() {
        a a0 = this.e;
        A.checkNotNull(a0);
        return ((u0)a0.invoke()).createGraphicsLayer();
    }

    public final j onDrawBehind(U7.l l0) {
        return this.onDrawWithContent(new U7.l() {
            final U7.l $block;

            {
                this.$block = l0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((f)object0));
                return L.INSTANCE;
            }

            public final void invoke(f f0) {
                this.$block.invoke(f0);
                ((Y)f0).drawContent();
            }
        });
    }

    public final j onDrawWithContent(U7.l l0) {
        j j0 = new j(l0);
        this.c = j0;
        return j0;
    }

    public final void record-TdoYBX4(GraphicsLayer graphicsLayer0, e e0, LayoutDirection layoutDirection0, long v, U7.l l0) {
        graphicsLayer0.record-mL-hObY(e0, layoutDirection0, v, new U7.l(e0, layoutDirection0, v, l0) {
            final U7.l $block;
            final e $density;
            final LayoutDirection $layoutDirection;
            final long $size;

            {
                CacheDrawScope.this = cacheDrawScope0;
                this.$density = e0;
                this.$layoutDirection = layoutDirection0;
                this.$size = v;
                this.$block = l0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((DrawScope)object0));
                return L.INSTANCE;
            }

            public final void invoke(DrawScope drawScope0) {
                f f0 = CacheDrawScope.this.getContentDrawScope$ui_release();
                A.checkNotNull(f0);
                T t0 = ((b)drawScope0.getDrawContext()).getCanvas();
                e e0 = ((b)f0.getDrawContext()).getDensity();
                LayoutDirection layoutDirection0 = ((b)f0.getDrawContext()).getLayoutDirection();
                T t1 = ((b)f0.getDrawContext()).getCanvas();
                long v = ((b)f0.getDrawContext()).getSize-NH-jbRc();
                GraphicsLayer graphicsLayer0 = ((b)f0.getDrawContext()).getGraphicsLayer();
                b b0 = (b)f0.getDrawContext();
                b0.setDensity(this.$density);
                b0.setLayoutDirection(this.$layoutDirection);
                b0.setCanvas(t0);
                b0.setSize-uvyYCjk(s.Size(g0.A.getWidth-impl(this.$size), g0.A.getHeight-impl(this.$size)));
                b0.setGraphicsLayer(null);
                t0.save();
                try {
                    this.$block.invoke(f0);
                }
                catch(Throwable throwable0) {
                    t0.restore();
                    b b1 = (b)f0.getDrawContext();
                    b1.setDensity(e0);
                    b1.setLayoutDirection(layoutDirection0);
                    b1.setCanvas(t1);
                    b1.setSize-uvyYCjk(v);
                    b1.setGraphicsLayer(graphicsLayer0);
                    throw throwable0;
                }
                t0.restore();
                b b2 = (b)f0.getDrawContext();
                b2.setDensity(e0);
                b2.setLayoutDirection(layoutDirection0);
                b2.setCanvas(t1);
                b2.setSize-uvyYCjk(v);
                b2.setGraphicsLayer(graphicsLayer0);
            }
        });
    }

    public static void record-TdoYBX4$default(CacheDrawScope cacheDrawScope0, GraphicsLayer graphicsLayer0, e e0, LayoutDirection layoutDirection0, long v, U7.l l0, int v1, Object object0) {
        e e1 = (v1 & 1) == 0 ? e0 : cacheDrawScope0;
        if((v1 & 2) != 0) {
            layoutDirection0 = cacheDrawScope0.getLayoutDirection();
        }
        if((v1 & 4) != 0) {
            v = B.toIntSize-uvyYCjk(cacheDrawScope0.getSize-NH-jbRc());
        }
        cacheDrawScope0.record-TdoYBX4(graphicsLayer0, e1, layoutDirection0, v, l0);
    }

    @Override  // g0.e
    public int roundToPx--R2X_6o(long v) {
        return e.super.roundToPx--R2X_6o(v);
    }

    @Override  // g0.e
    public int roundToPx-0680j_4(float f) {
        return e.super.roundToPx-0680j_4(f);
    }

    public final void setCacheParams$ui_release(d d0) {
        this.b = d0;
    }

    public final void setContentDrawScope$ui_release(f f0) {
        this.d = f0;
    }

    public final void setDrawResult$ui_release(j j0) {
        this.c = j0;
    }

    public final void setGraphicsContextProvider$ui_release(a a0) {
        this.e = a0;
    }

    @Override  // g0.e
    public float toDp-GaN1DYA(long v) {
        return super.toDp-GaN1DYA(v);
    }

    @Override  // g0.e
    public float toDp-u2uoSUM(float f) {
        return e.super.toDp-u2uoSUM(f);
    }

    @Override  // g0.e
    public float toDp-u2uoSUM(int v) {
        return e.super.toDp-u2uoSUM(v);
    }

    @Override  // g0.e
    public long toDpSize-k-rfVVM(long v) {
        return e.super.toDpSize-k-rfVVM(v);
    }

    @Override  // g0.e
    public float toPx--R2X_6o(long v) {
        return e.super.toPx--R2X_6o(v);
    }

    @Override  // g0.e
    public float toPx-0680j_4(float f) {
        return e.super.toPx-0680j_4(f);
    }

    @Override  // g0.e
    public O.l toRect(o o0) {
        return e.super.toRect(o0);
    }

    @Override  // g0.e
    public long toSize-XkaWNTQ(long v) {
        return e.super.toSize-XkaWNTQ(v);
    }

    @Override  // g0.e
    public long toSp-0xMU5do(float f) {
        return super.toSp-0xMU5do(f);
    }

    @Override  // g0.e
    public long toSp-kPz2Gy4(float f) {
        return e.super.toSp-kPz2Gy4(f);
    }

    @Override  // g0.e
    public long toSp-kPz2Gy4(int v) {
        return e.super.toSp-kPz2Gy4(v);
    }
}

