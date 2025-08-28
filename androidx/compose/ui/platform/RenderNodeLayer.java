package androidx.compose.ui.platform;

import O.f;
import O.i;
import U7.a;
import U7.l;
import U7.p;
import android.graphics.Canvas;
import android.os.Build.VERSION;
import androidx.compose.ui.graphics.I0;
import androidx.compose.ui.graphics.J1;
import androidx.compose.ui.graphics.Q0;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.U;
import androidx.compose.ui.graphics.e0;
import androidx.compose.ui.graphics.e;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.m1;
import androidx.compose.ui.graphics.o;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.q;
import androidx.compose.ui.layout.H;
import androidx.compose.ui.node.U0;
import g0.A;
import g0.u;
import kotlin.L;

public final class RenderNodeLayer implements H, U0 {
    public static final int $stable;
    public static final i1 Companion;
    public final AndroidComposeView b;
    public p c;
    public a d;
    public boolean e;
    public final X0 f;
    public boolean g;
    public boolean h;
    public Q0 i;
    public final R0 j;
    public final U k;
    public long l;
    public final B0 m;
    public int n;
    public static final p o;

    static {
        RenderNodeLayer.Companion = new i1(null);
        RenderNodeLayer.$stable = 8;
        RenderNodeLayer.o = RenderNodeLayer.Companion.getMatrix.1.INSTANCE;
    }

    public RenderNodeLayer(AndroidComposeView androidComposeView0, p p0, a a0) {
        super();
        this.b = androidComposeView0;
        this.c = p0;
        this.d = a0;
        this.f = new X0();
        this.j = new R0(RenderNodeLayer.o);
        this.k = new U();
        this.l = J1.Companion.getCenter-SzJe1aQ();
        g1 g10 = Build.VERSION.SDK_INT >= 29 ? new g1(androidComposeView0) : new e1(androidComposeView0);
        g10.setHasOverlappingRendering(true);
        g10.setClipToBounds(false);
        this.m = g10;
    }

    public final void a(boolean z) {
        if(z != this.e) {
            this.e = z;
            this.b.notifyLayerIsDirty$ui_release(this, z);
        }
    }

    @Override  // androidx.compose.ui.node.U0
    public void destroy() {
        B0 b00 = this.m;
        if(b00.getHasDisplayList()) {
            b00.discardDisplayList();
        }
        this.c = null;
        this.d = null;
        this.g = true;
        this.a(false);
        this.b.requestClearInvalidObservations();
        this.b.recycle$ui_release(this);
    }

    @Override  // androidx.compose.ui.node.U0
    public void drawLayer(T t0, GraphicsLayer graphicsLayer0) {
        Canvas canvas0 = e.getNativeCanvas(t0);
        boolean z = canvas0.isHardwareAccelerated();
        boolean z1 = false;
        B0 b00 = this.m;
        if(z) {
            this.updateDisplayList();
            if(b00.getElevation() > 0.0f) {
                z1 = true;
            }
            this.h = z1;
            if(z1) {
                t0.enableZ();
            }
            b00.drawInto(canvas0);
            if(this.h) {
                t0.disableZ();
            }
        }
        else {
            float f = (float)b00.getLeft();
            float f1 = (float)b00.getTop();
            float f2 = (float)b00.getRight();
            float f3 = (float)b00.getBottom();
            if(b00.getAlpha() < 1.0f) {
                Q0 q00 = this.i;
                if(q00 == null) {
                    q00 = q.Paint();
                    this.i = q00;
                }
                ((o)q00).setAlpha(b00.getAlpha());
                canvas0.saveLayer(f, f1, f2, f3, ((o)q00).asFrameworkPaint());
            }
            else {
                t0.save();
            }
            t0.translate(f, f1);
            t0.concat-58bKbWc(this.j.calculateMatrix-GrdbGEg(b00));
            if(b00.getClipToOutline() || b00.getClipToBounds()) {
                this.f.clipToOutline(t0);
            }
            p p0 = this.c;
            if(p0 != null) {
                p0.invoke(t0, null);
            }
            t0.restore();
            this.a(false);
        }
    }

    @Override  // androidx.compose.ui.layout.H
    public long getLayerId() {
        return this.m.getUniqueId();
    }

    public final AndroidComposeView getOwnerView() {
        return this.b;
    }

    @Override  // androidx.compose.ui.layout.H
    public long getOwnerViewId() {
        return Build.VERSION.SDK_INT < 29 ? -1L : j1.getUniqueDrawingId(this.b);
    }

    @Override  // androidx.compose.ui.node.U0
    public void invalidate() {
        if(!this.e && !this.g) {
            this.b.invalidate();
            this.a(true);
        }
    }

    @Override  // androidx.compose.ui.node.U0
    public void inverseTransform-58bKbWc(float[] arr_f) {
        float[] arr_f1 = this.j.calculateInverseMatrix-bWbORWo(this.m);
        if(arr_f1 != null) {
            I0.timesAssign-58bKbWc(arr_f, arr_f1);
        }
    }

    @Override  // androidx.compose.ui.node.U0
    public boolean isInLayer-k-4lQ0M(long v) {
        float f = i.getX-impl(v);
        float f1 = i.getY-impl(v);
        B0 b00 = this.m;
        if(b00.getClipToBounds()) {
            return 0.0f <= f && f < ((float)b00.getWidth()) && 0.0f <= f1 && f1 < ((float)b00.getHeight());
        }
        return b00.getClipToOutline() ? this.f.isInOutline-k-4lQ0M(v) : true;
    }

    @Override  // androidx.compose.ui.node.U0
    public void mapBounds(f f0, boolean z) {
        B0 b00 = this.m;
        R0 r00 = this.j;
        if(z) {
            float[] arr_f = r00.calculateInverseMatrix-bWbORWo(b00);
            if(arr_f == null) {
                f0.set(0.0f, 0.0f, 0.0f, 0.0f);
                return;
            }
            I0.map-impl(arr_f, f0);
            return;
        }
        I0.map-impl(r00.calculateMatrix-GrdbGEg(b00), f0);
    }

    @Override  // androidx.compose.ui.node.U0
    public long mapOffset-8S9VItk(long v, boolean z) {
        B0 b00 = this.m;
        R0 r00 = this.j;
        if(z) {
            float[] arr_f = r00.calculateInverseMatrix-bWbORWo(b00);
            return arr_f == null ? i.Companion.getInfinite-F1C5BW0() : I0.map-MK-Hz9U(arr_f, v);
        }
        return I0.map-MK-Hz9U(r00.calculateMatrix-GrdbGEg(b00), v);
    }

    @Override  // androidx.compose.ui.node.U0
    public void move--gyyYBs(long v) {
        B0 b00 = this.m;
        int v1 = b00.getLeft();
        int v2 = b00.getTop();
        int v3 = u.getX-impl(v);
        int v4 = u.getY-impl(v);
        if(v1 != v3 || v2 != v4) {
            if(v1 != v3) {
                b00.offsetLeftAndRight(v3 - v1);
            }
            if(v2 != v4) {
                b00.offsetTopAndBottom(v4 - v2);
            }
            e2.INSTANCE.onDescendantInvalidated(this.b);
            this.j.invalidate();
        }
    }

    @Override  // androidx.compose.ui.node.U0
    public void resize-ozmzZPI(long v) {
        int v1 = A.getWidth-impl(v);
        int v2 = A.getHeight-impl(v);
        B0 b00 = this.m;
        b00.setPivotX(J1.getPivotFractionX-impl(this.l) * ((float)v1));
        b00.setPivotY(J1.getPivotFractionY-impl(this.l) * ((float)v2));
        if(b00.setPosition(b00.getLeft(), b00.getTop(), b00.getLeft() + v1, b00.getTop() + v2)) {
            b00.setOutline(this.f.getAndroidOutline());
            this.invalidate();
            this.j.invalidate();
        }
    }

    @Override  // androidx.compose.ui.node.U0
    public void reuseLayer(p p0, a a0) {
        this.a(false);
        this.g = false;
        this.h = false;
        this.l = J1.Companion.getCenter-SzJe1aQ();
        this.c = p0;
        this.d = a0;
    }

    @Override  // androidx.compose.ui.node.U0
    public void transform-58bKbWc(float[] arr_f) {
        I0.timesAssign-58bKbWc(arr_f, this.j.calculateMatrix-GrdbGEg(this.m));
    }

    @Override  // androidx.compose.ui.node.U0
    public void updateDisplayList() {
        androidx.compose.ui.graphics.U0 u00;
        B0 b00 = this.m;
        if(this.e || !b00.getHasDisplayList()) {
            if(b00.getClipToOutline()) {
                X0 x00 = this.f;
                u00 = x00.getOutlineClipSupported() ? null : x00.getClipPath();
            }
            else {
                u00 = null;
            }
            p p0 = this.c;
            if(p0 != null) {
                androidx.compose.ui.platform.RenderNodeLayer.updateDisplayList.1.1 renderNodeLayer$updateDisplayList$1$10 = new l() {
                    final p $drawBlock;

                    {
                        this.$drawBlock = p0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((T)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(T t0) {
                        this.$drawBlock.invoke(t0, null);
                    }
                };
                b00.record(this.k, u00, renderNodeLayer$updateDisplayList$1$10);
            }
            this.a(false);
        }
    }

    @Override  // androidx.compose.ui.node.U0
    public void updateLayerProperties(q1 q10) {
        int v = q10.getMutatedFields$ui_release() | this.n;
        if((v & 0x1000) != 0) {
            this.l = q10.getTransformOrigin-SzJe1aQ();
        }
        B0 b00 = this.m;
        boolean z = b00.getClipToOutline();
        int v1 = 1;
        X0 x00 = this.f;
        int v2 = !z || x00.getOutlineClipSupported() ? 0 : 1;
        if((v & 1) != 0) {
            b00.setScaleX(q10.getScaleX());
        }
        if((v & 2) != 0) {
            b00.setScaleY(q10.getScaleY());
        }
        if((v & 4) != 0) {
            b00.setAlpha(q10.getAlpha());
        }
        if((v & 8) != 0) {
            b00.setTranslationX(q10.getTranslationX());
        }
        if((v & 16) != 0) {
            b00.setTranslationY(q10.getTranslationY());
        }
        if((v & 0x20) != 0) {
            b00.setElevation(q10.getShadowElevation());
        }
        if((v & 0x40) != 0) {
            b00.setAmbientShadowColor(e0.toArgb-8_81llA(q10.getAmbientShadowColor-0d7_KjU()));
        }
        if((v & 0x80) != 0) {
            b00.setSpotShadowColor(e0.toArgb-8_81llA(q10.getSpotShadowColor-0d7_KjU()));
        }
        if((v & 0x400) != 0) {
            b00.setRotationZ(q10.getRotationZ());
        }
        if((v & 0x100) != 0) {
            b00.setRotationX(q10.getRotationX());
        }
        if((v & 0x200) != 0) {
            b00.setRotationY(q10.getRotationY());
        }
        if((v & 0x800) != 0) {
            b00.setCameraDistance(q10.getCameraDistance());
        }
        if((v & 0x1000) != 0) {
            b00.setPivotX(J1.getPivotFractionX-impl(this.l) * ((float)b00.getWidth()));
            b00.setPivotY(J1.getPivotFractionY-impl(this.l) * ((float)b00.getHeight()));
        }
        boolean z1 = q10.getClip() && q10.getShape() != m1.getRectangleShape();
        if((v & 0x6000) != 0) {
            b00.setClipToOutline(z1);
            b00.setClipToBounds(q10.getClip() && q10.getShape() == m1.getRectangleShape());
        }
        if((0x20000 & v) != 0) {
            b00.setRenderEffect(q10.getRenderEffect());
        }
        if((0x8000 & v) != 0) {
            b00.setCompositingStrategy-aDBOjCE(q10.getCompositingStrategy--NrFUSI());
        }
        boolean z2 = this.f.update-S_szKao(q10.getOutline$ui_release(), q10.getAlpha(), z1, q10.getShadowElevation(), q10.getSize-NH-jbRc());
        if(x00.getCacheIsDirty$ui_release()) {
            b00.setOutline(x00.getAndroidOutline());
        }
        if(!z1 || x00.getOutlineClipSupported()) {
            v1 = 0;
        }
        if(v2 != v1 || v1 != 0 && z2) {
            this.invalidate();
        }
        else {
            e2.INSTANCE.onDescendantInvalidated(this.b);
        }
        if(!this.h && b00.getElevation() > 0.0f) {
            a a0 = this.d;
            if(a0 != null) {
                a0.invoke();
            }
        }
        if((v & 0x1F1B) != 0) {
            this.j.invalidate();
        }
        this.n = q10.getMutatedFields$ui_release();
    }
}

