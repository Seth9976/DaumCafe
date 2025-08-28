package androidx.compose.ui.platform;

import O.f;
import O.i;
import O.j;
import O.s;
import U7.a;
import U7.l;
import U7.p;
import android.graphics.Canvas;
import android.os.Build.VERSION;
import androidx.compose.ui.graphics.I0;
import androidx.compose.ui.graphics.J1;
import androidx.compose.ui.graphics.L0;
import androidx.compose.ui.graphics.M0;
import androidx.compose.ui.graphics.N0;
import androidx.compose.ui.graphics.O0;
import androidx.compose.ui.graphics.Q0;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.c;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.n0;
import androidx.compose.ui.graphics.o;
import androidx.compose.ui.graphics.q;
import androidx.compose.ui.graphics.r;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.H;
import androidx.compose.ui.node.U0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.A;
import g0.B;
import g0.e;
import g0.g;
import g0.u;
import kotlin.L;

public final class GraphicsLayerOwnerLayer implements H, U0 {
    public static final int $stable = 8;
    public GraphicsLayer b;
    public final u0 c;
    public final AndroidComposeView d;
    public p e;
    public a f;
    public long g;
    public boolean h;
    public final float[] i;
    public float[] j;
    public boolean k;
    public e l;
    public LayoutDirection m;
    public final c n;
    public int o;
    public long p;
    public O0 q;
    public androidx.compose.ui.graphics.U0 r;
    public Q0 s;
    public boolean t;
    public final l u;

    public GraphicsLayerOwnerLayer(GraphicsLayer graphicsLayer0, u0 u00, AndroidComposeView androidComposeView0, p p0, a a0) {
        super();
        this.b = graphicsLayer0;
        this.c = u00;
        this.d = androidComposeView0;
        this.e = p0;
        this.f = a0;
        this.g = B.IntSize(0x7FFFFFFF, 0x7FFFFFFF);
        this.i = I0.constructor-impl$default(null, 1, null);
        this.l = g.Density$default(1.0f, 0.0f, 2, null);
        this.m = LayoutDirection.Ltr;
        this.n = new c();
        this.p = J1.Companion.getCenter-SzJe1aQ();
        this.u = new l() {
            {
                GraphicsLayerOwnerLayer.this = graphicsLayerOwnerLayer0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((DrawScope)object0));
                return L.INSTANCE;
            }

            public final void invoke(DrawScope drawScope0) {
                T t0 = ((b)drawScope0.getDrawContext()).getCanvas();
                p p0 = GraphicsLayerOwnerLayer.access$getDrawBlock$p(GraphicsLayerOwnerLayer.this);
                if(p0 != null) {
                    p0.invoke(t0, ((b)drawScope0.getDrawContext()).getGraphicsLayer());
                }
            }
        };
    }

    public final float[] a() {
        float[] arr_f = this.b();
        float[] arr_f1 = this.j;
        if(arr_f1 == null) {
            arr_f1 = I0.constructor-impl$default(null, 1, null);
            this.j = arr_f1;
        }
        return P0.invertTo-JiSxe2E(arr_f, arr_f1) ? arr_f1 : null;
    }

    public static final p access$getDrawBlock$p(GraphicsLayerOwnerLayer graphicsLayerOwnerLayer0) {
        return graphicsLayerOwnerLayer0.e;
    }

    public final float[] b() {
        GraphicsLayer graphicsLayer0 = this.b;
        long v = j.isUnspecified-k-4lQ0M(graphicsLayer0.getPivotOffset-F1C5BW0()) ? s.getCenter-uvyYCjk(B.toSize-ozmzZPI(this.g)) : graphicsLayer0.getPivotOffset-F1C5BW0();
        I0.reset-impl(this.i);
        float[] arr_f = I0.constructor-impl$default(null, 1, null);
        I0.translate-impl$default(arr_f, -i.getX-impl(v), -i.getY-impl(v), 0.0f, 4, null);
        I0.timesAssign-58bKbWc(this.i, arr_f);
        float[] arr_f1 = I0.constructor-impl$default(null, 1, null);
        I0.translate-impl$default(arr_f1, graphicsLayer0.getTranslationX(), graphicsLayer0.getTranslationY(), 0.0f, 4, null);
        I0.rotateX-impl(arr_f1, graphicsLayer0.getRotationX());
        I0.rotateY-impl(arr_f1, graphicsLayer0.getRotationY());
        I0.rotateZ-impl(arr_f1, graphicsLayer0.getRotationZ());
        I0.scale-impl$default(arr_f1, graphicsLayer0.getScaleX(), graphicsLayer0.getScaleY(), 0.0f, 4, null);
        I0.timesAssign-58bKbWc(this.i, arr_f1);
        float[] arr_f2 = I0.constructor-impl$default(null, 1, null);
        I0.translate-impl$default(arr_f2, i.getX-impl(v), i.getY-impl(v), 0.0f, 4, null);
        I0.timesAssign-58bKbWc(this.i, arr_f2);
        return this.i;
    }

    @Override  // androidx.compose.ui.node.U0
    public void destroy() {
        this.e = null;
        this.f = null;
        this.h = true;
        AndroidComposeView androidComposeView0 = this.d;
        if(this.k) {
            this.k = false;
            androidComposeView0.notifyLayerIsDirty$ui_release(this, false);
        }
        u0 u00 = this.c;
        if(u00 != null) {
            u00.releaseGraphicsLayer(this.b);
            androidComposeView0.recycle$ui_release(this);
        }
    }

    @Override  // androidx.compose.ui.node.U0
    public void drawLayer(T t0, GraphicsLayer graphicsLayer0) {
        Canvas canvas0 = androidx.compose.ui.graphics.e.getNativeCanvas(t0);
        boolean z = false;
        if(canvas0.isHardwareAccelerated()) {
            this.updateDisplayList();
            if(this.b.getShadowElevation() > 0.0f) {
                z = true;
            }
            this.t = z;
            b b0 = (b)this.n.getDrawContext();
            b0.setCanvas(t0);
            b0.setGraphicsLayer(graphicsLayer0);
            androidx.compose.ui.graphics.layer.g.drawLayer(this.n, this.b);
            return;
        }
        float f = (float)u.getX-impl(this.b.getTopLeft-nOcc-ac());
        float f1 = (float)u.getY-impl(this.b.getTopLeft-nOcc-ac());
        float f2 = f + ((float)A.getWidth-impl(this.g));
        float f3 = f1 + ((float)A.getHeight-impl(this.g));
        if(this.b.getAlpha() < 1.0f) {
            Q0 q00 = this.s;
            if(q00 == null) {
                q00 = q.Paint();
                this.s = q00;
            }
            ((o)q00).setAlpha(this.b.getAlpha());
            canvas0.saveLayer(f, f1, f2, f3, ((o)q00).asFrameworkPaint());
        }
        else {
            t0.save();
        }
        t0.translate(f, f1);
        t0.concat-58bKbWc(this.b());
        if(this.b.getClip() && this.b.getClip()) {
            O0 o00 = this.b.getOutline();
            if(o00 instanceof M0) {
                T.clipRect-mtrdD-E$default(t0, ((M0)o00).getRect(), 0, 2, null);
            }
            else if(o00 instanceof N0) {
                androidx.compose.ui.graphics.U0 u00 = this.r;
                if(u00 == null) {
                    u00 = androidx.compose.ui.graphics.B.Path();
                    this.r = u00;
                }
                ((r)u00).reset();
                androidx.compose.ui.graphics.U0.addRoundRect$default(((r)u00), ((N0)o00).getRoundRect(), null, 2, null);
                T.clipPath-mtrdD-E$default(t0, ((r)u00), 0, 2, null);
            }
            else if(o00 instanceof L0) {
                T.clipPath-mtrdD-E$default(t0, ((L0)o00).getPath(), 0, 2, null);
            }
        }
        p p0 = this.e;
        if(p0 != null) {
            p0.invoke(t0, null);
        }
        t0.restore();
    }

    @Override  // androidx.compose.ui.layout.H
    public long getLayerId() {
        return this.b.getLayerId();
    }

    @Override  // androidx.compose.ui.layout.H
    public long getOwnerViewId() {
        return this.b.getOwnerViewId();
    }

    @Override  // androidx.compose.ui.node.U0
    public void invalidate() {
        if(!this.k && !this.h) {
            AndroidComposeView androidComposeView0 = this.d;
            androidComposeView0.invalidate();
            if(!this.k) {
                this.k = true;
                androidComposeView0.notifyLayerIsDirty$ui_release(this, true);
            }
        }
    }

    @Override  // androidx.compose.ui.node.U0
    public void inverseTransform-58bKbWc(float[] arr_f) {
        float[] arr_f1 = this.a();
        if(arr_f1 != null) {
            I0.timesAssign-58bKbWc(arr_f, arr_f1);
        }
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.ui.node.U0
    public boolean isInLayer-k-4lQ0M(long v) {
        return this.b.getClip() ? q1.isInOutline$default(this.b.getOutline(), i.getX-impl(v), i.getY-impl(v), null, null, 24, null) : true;
    }

    @Override  // androidx.compose.ui.node.U0
    public void mapBounds(f f0, boolean z) {
        if(z) {
            float[] arr_f = this.a();
            if(arr_f == null) {
                f0.set(0.0f, 0.0f, 0.0f, 0.0f);
                return;
            }
            I0.map-impl(arr_f, f0);
            return;
        }
        I0.map-impl(this.b(), f0);
    }

    @Override  // androidx.compose.ui.node.U0
    public long mapOffset-8S9VItk(long v, boolean z) {
        if(z) {
            float[] arr_f = this.a();
            return arr_f == null ? i.Companion.getInfinite-F1C5BW0() : I0.map-MK-Hz9U(arr_f, v);
        }
        return I0.map-MK-Hz9U(this.b(), v);
    }

    @Override  // androidx.compose.ui.node.U0
    public void move--gyyYBs(long v) {
        this.b.setTopLeft--gyyYBs(v);
        e2.INSTANCE.onDescendantInvalidated(this.d);
    }

    @Override  // androidx.compose.ui.node.U0
    public void resize-ozmzZPI(long v) {
        if(!A.equals-impl0(v, this.g)) {
            this.g = v;
            this.invalidate();
        }
    }

    @Override  // androidx.compose.ui.node.U0
    public void reuseLayer(p p0, a a0) {
        u0 u00 = this.c;
        if(u00 == null) {
            throw new IllegalArgumentException("currently reuse is only supported when we manage the layer lifecycle");
        }
        if(!this.b.isReleased()) {
            throw new IllegalArgumentException("layer should have been released before reuse");
        }
        this.b = u00.createGraphicsLayer();
        this.h = false;
        this.e = p0;
        this.f = a0;
        this.p = J1.Companion.getCenter-SzJe1aQ();
        this.t = false;
        this.g = B.IntSize(0x7FFFFFFF, 0x7FFFFFFF);
        this.q = null;
        this.o = 0;
    }

    @Override  // androidx.compose.ui.node.U0
    public void transform-58bKbWc(float[] arr_f) {
        I0.timesAssign-58bKbWc(arr_f, this.b());
    }

    @Override  // androidx.compose.ui.node.U0
    public void updateDisplayList() {
        if(this.k) {
            if(!J1.equals-impl0(this.p, J1.Companion.getCenter-SzJe1aQ()) && !A.equals-impl0(this.b.getSize-YbymL2g(), this.g)) {
                this.b.setPivotOffset-k-4lQ0M(j.Offset(J1.getPivotFractionX-impl(this.p) * ((float)A.getWidth-impl(this.g)), J1.getPivotFractionY-impl(this.p) * ((float)A.getHeight-impl(this.g))));
            }
            this.b.record-mL-hObY(this.l, this.m, this.g, this.u);
            if(this.k) {
                this.k = false;
                this.d.notifyLayerIsDirty$ui_release(this, false);
            }
        }
    }

    @Override  // androidx.compose.ui.node.U0
    public void updateLayerProperties(androidx.compose.ui.graphics.q1 q10) {
        boolean z;
        int v = q10.getMutatedFields$ui_release() | this.o;
        this.m = q10.getLayoutDirection$ui_release();
        this.l = q10.getGraphicsDensity$ui_release();
        if((v & 0x1000) != 0) {
            this.p = q10.getTransformOrigin-SzJe1aQ();
        }
        if((v & 1) != 0) {
            this.b.setScaleX(q10.getScaleX());
        }
        if((v & 2) != 0) {
            this.b.setScaleY(q10.getScaleY());
        }
        if((v & 4) != 0) {
            this.b.setAlpha(q10.getAlpha());
        }
        if((v & 8) != 0) {
            this.b.setTranslationX(q10.getTranslationX());
        }
        if((v & 16) != 0) {
            this.b.setTranslationY(q10.getTranslationY());
        }
        if((v & 0x20) != 0) {
            this.b.setShadowElevation(q10.getShadowElevation());
            if(q10.getShadowElevation() > 0.0f && !this.t) {
                a a0 = this.f;
                if(a0 != null) {
                    a0.invoke();
                }
            }
        }
        if((v & 0x40) != 0) {
            this.b.setAmbientShadowColor-8_81llA(q10.getAmbientShadowColor-0d7_KjU());
        }
        if((v & 0x80) != 0) {
            this.b.setSpotShadowColor-8_81llA(q10.getSpotShadowColor-0d7_KjU());
        }
        if((v & 0x400) != 0) {
            this.b.setRotationZ(q10.getRotationZ());
        }
        if((v & 0x100) != 0) {
            this.b.setRotationX(q10.getRotationX());
        }
        if((v & 0x200) != 0) {
            this.b.setRotationY(q10.getRotationY());
        }
        if((v & 0x800) != 0) {
            this.b.setCameraDistance(q10.getCameraDistance());
        }
        if((v & 0x1000) != 0) {
            if(J1.equals-impl0(this.p, J1.Companion.getCenter-SzJe1aQ())) {
                this.b.setPivotOffset-k-4lQ0M(i.Companion.getUnspecified-F1C5BW0());
            }
            else {
                this.b.setPivotOffset-k-4lQ0M(j.Offset(J1.getPivotFractionX-impl(this.p) * ((float)A.getWidth-impl(this.g)), J1.getPivotFractionY-impl(this.p) * ((float)A.getHeight-impl(this.g))));
            }
        }
        if((v & 0x4000) != 0) {
            this.b.setClip(q10.getClip());
        }
        if((0x20000 & v) != 0) {
            this.b.setRenderEffect(q10.getRenderEffect());
        }
        if((0x8000 & v) != 0) {
            GraphicsLayer graphicsLayer0 = this.b;
            int v1 = q10.getCompositingStrategy--NrFUSI();
            m0 m00 = n0.Companion;
            if(n0.equals-impl0(v1, m00.getAuto--NrFUSI())) {
                graphicsLayer0.setCompositingStrategy-Wpw9cng(androidx.compose.ui.graphics.layer.c.Companion.getAuto-ke2Ky5w());
            }
            else if(n0.equals-impl0(v1, m00.getOffscreen--NrFUSI())) {
                graphicsLayer0.setCompositingStrategy-Wpw9cng(androidx.compose.ui.graphics.layer.c.Companion.getOffscreen-ke2Ky5w());
            }
            else {
                if(!n0.equals-impl0(v1, m00.getModulateAlpha--NrFUSI())) {
                    throw new IllegalStateException("Not supported composition strategy");
                }
                graphicsLayer0.setCompositingStrategy-Wpw9cng(androidx.compose.ui.graphics.layer.c.Companion.getModulateAlpha-ke2Ky5w());
            }
        }
        if(kotlin.jvm.internal.A.areEqual(this.q, q10.getOutline$ui_release())) {
            z = false;
        }
        else {
            O0 o00 = q10.getOutline$ui_release();
            this.q = o00;
            if(o00 != null) {
                androidx.compose.ui.graphics.layer.g.setOutline(this.b, o00);
                if(o00 instanceof L0 && Build.VERSION.SDK_INT < 33) {
                    a a1 = this.f;
                    if(a1 != null) {
                        a1.invoke();
                    }
                }
            }
            z = true;
        }
        this.o = q10.getMutatedFields$ui_release();
        if(v != 0 || z) {
            e2.INSTANCE.onDescendantInvalidated(this.d);
        }
    }
}

