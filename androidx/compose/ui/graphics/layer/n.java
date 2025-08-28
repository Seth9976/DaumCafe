package androidx.compose.ui.graphics.layer;

import O.i;
import O.j;
import P.a;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.compose.ui.graphics.K;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.U;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.d;
import androidx.compose.ui.graphics.drawscope.c;
import androidx.compose.ui.graphics.e0;
import androidx.compose.ui.graphics.e;
import androidx.compose.ui.graphics.n1;
import androidx.compose.ui.unit.LayoutDirection;
import g0.A;
import g0.B;
import kotlin.jvm.internal.s;

public final class n implements f {
    public float A;
    public float B;
    public long C;
    public static final m Companion;
    public long D;
    public float E;
    public float F;
    public float G;
    public n1 H;
    public static final boolean I;
    public static final l J;
    public final a a;
    public final long b;
    public final U c;
    public final H d;
    public final Resources e;
    public final Rect f;
    public Paint g;
    public final Picture h;
    public final c i;
    public final U j;
    public int k;
    public int l;
    public long m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public final long r;
    public int s;
    public d0 t;
    public int u;
    public float v;
    public long w;
    public float x;
    public float y;
    public float z;

    static {
        n.Companion = new m(null);
        n.I = false;
        n.J = new l();  // 初始化器: Landroid/graphics/Canvas;-><init>()V
    }

    public n(a a0, long v, U u0, c c0) {
        super();
        this.a = a0;
        this.b = v;
        this.c = u0;
        H h0 = new H(a0, u0, c0);
        this.d = h0;
        this.e = a0.getResources();
        this.f = new Rect();
        this.h = n.I ? new Picture() : null;
        this.i = n.I ? new c() : null;
        this.j = n.I ? new U() : null;
        a0.addView(h0);
        h0.setClipBounds(null);
        this.m = A.Companion.getZero-YbymL2g();
        this.o = true;
        this.r = (long)View.generateViewId();
        this.s = K.Companion.getSrcOver-0nO6VwU();
        this.u = androidx.compose.ui.graphics.layer.c.Companion.getAuto-ke2Ky5w();
        this.v = 1.0f;
        this.w = i.Companion.getZero-F1C5BW0();
        this.x = 1.0f;
        this.y = 1.0f;
        this.C = b0.Companion.getBlack-0d7_KjU();
        this.D = b0.Companion.getBlack-0d7_KjU();
    }

    public n(a a0, long v, U u0, c c0, int v1, s s0) {
        if((v1 & 4) != 0) {
            u0 = new U();
        }
        if((v1 & 8) != 0) {
            c0 = new c();
        }
        this(a0, v, u0, c0);
    }

    public final void a(int v) {
        b b0 = androidx.compose.ui.graphics.layer.c.Companion;
        boolean z = true;
        H h0 = this.d;
        if(androidx.compose.ui.graphics.layer.c.equals-impl0(v, b0.getOffscreen-ke2Ky5w())) {
            h0.setLayerType(2, this.g);
        }
        else if(androidx.compose.ui.graphics.layer.c.equals-impl0(v, b0.getModulateAlpha-ke2Ky5w())) {
            h0.setLayerType(0, this.g);
            z = false;
        }
        else {
            h0.setLayerType(0, this.g);
        }
        h0.setCanUseCompositingLayer$ui_graphics_release(z);
    }

    public static final boolean access$getMayRenderInSoftware$cp() {
        return n.I;
    }

    public static final Canvas access$getPlaceholderCanvas$cp() {
        return n.J;
    }

    public final void b() {
        try {
            this.c.getAndroidCanvas().setInternalCanvas(n.J);
            long v = this.d.getDrawingTime();
            this.a.drawChild$ui_graphics_release(this.c.getAndroidCanvas(), this.d, v);
            this.c.getAndroidCanvas().setInternalCanvas(this.c.getAndroidCanvas().getInternalCanvas());
        }
        catch(Throwable unused_ex) {
        }
    }

    public final void c() {
        b b0 = androidx.compose.ui.graphics.layer.c.Companion;
        if(!androidx.compose.ui.graphics.layer.c.equals-impl0(this.getCompositingStrategy-ke2Ky5w(), b0.getOffscreen-ke2Ky5w()) && K.equals-impl0(this.getBlendMode-0nO6VwU(), K.Companion.getSrcOver-0nO6VwU()) && this.getColorFilter() == null) {
            this.a(this.getCompositingStrategy-ke2Ky5w());
            return;
        }
        this.a(b0.getOffscreen-ke2Ky5w());
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public Matrix calculateMatrix() {
        return this.d.getMatrix();
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void discardDisplayList() {
        this.a.removeViewInLayout(this.d);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void draw(T t0) {
        Rect rect0;
        H h0 = this.d;
        if(this.n) {
            if(!this.getClip() || this.p) {
                rect0 = null;
            }
            else {
                rect0 = this.f;
                rect0.left = 0;
                rect0.top = 0;
                rect0.right = h0.getWidth();
                rect0.bottom = h0.getHeight();
            }
            h0.setClipBounds(rect0);
        }
        Canvas canvas0 = e.getNativeCanvas(t0);
        if(canvas0.isHardwareAccelerated()) {
            long v = h0.getDrawingTime();
            this.a.drawChild$ui_graphics_release(t0, h0, v);
            return;
        }
        Picture picture0 = this.h;
        if(picture0 != null) {
            canvas0.drawPicture(picture0);
        }
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getAlpha() {
        return this.v;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public long getAmbientShadowColor-0d7_KjU() {
        return this.C;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public int getBlendMode-0nO6VwU() {
        return this.s;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getCameraDistance() {
        return this.d.getCameraDistance() / ((float)this.e.getDisplayMetrics().densityDpi);
    }

    public final U getCanvasHolder() {
        return this.c;
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.ui.graphics.layer.f
    public boolean getClip() {
        return this.q || this.d.getClipToOutline();
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public d0 getColorFilter() {
        return this.t;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public int getCompositingStrategy-ke2Ky5w() {
        return this.u;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public boolean getHasDisplayList() {
        return f.super.getHasDisplayList();
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public long getLayerId() {
        return this.r;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public long getOwnerId() {
        return this.b;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public long getPivotOffset-F1C5BW0() {
        return this.w;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public n1 getRenderEffect() {
        return this.H;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getRotationX() {
        return this.E;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getRotationY() {
        return this.F;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getRotationZ() {
        return this.G;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getScaleX() {
        return this.x;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getScaleY() {
        return this.y;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getShadowElevation() {
        return this.B;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public long getSpotShadowColor-0d7_KjU() {
        return this.D;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getTranslationX() {
        return this.z;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getTranslationY() {
        return this.A;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public boolean isInvalidated() {
        return this.o;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void record(g0.e e0, LayoutDirection layoutDirection0, GraphicsLayer graphicsLayer0, U7.l l0) {
        Canvas canvas2;
        U u1;
        H h0 = this.d;
        if(h0.getParent() == null) {
            this.a.addView(h0);
        }
        h0.setDrawParams(e0, layoutDirection0, graphicsLayer0, l0);
        if(h0.isAttachedToWindow()) {
            h0.setVisibility(4);
            h0.setVisibility(0);
            this.b();
            Picture picture0 = this.h;
            if(picture0 != null) {
                Canvas canvas0 = picture0.beginRecording(A.getWidth-impl(this.m), A.getHeight-impl(this.m));
                U u0 = this.j;
                if(u0 != null) {
                    try {
                        Canvas canvas1 = u0.getAndroidCanvas().getInternalCanvas();
                        u0.getAndroidCanvas().setInternalCanvas(canvas0);
                        d d0 = u0.getAndroidCanvas();
                        c c0 = this.i;
                        if(c0 == null) {
                            u1 = u0;
                            canvas2 = canvas1;
                        }
                        else {
                            long v = B.toSize-ozmzZPI(this.m);
                            androidx.compose.ui.graphics.drawscope.a a0 = c0.getDrawParams();
                            u1 = u0;
                            canvas2 = canvas1;
                            androidx.compose.ui.graphics.drawscope.a a1 = c0.getDrawParams();
                            a1.setDensity(e0);
                            a1.setLayoutDirection(layoutDirection0);
                            a1.setCanvas(d0);
                            a1.setSize-uvyYCjk(v);
                            d0.save();
                            l0.invoke(c0);
                            d0.restore();
                            androidx.compose.ui.graphics.drawscope.a a2 = c0.getDrawParams();
                            a2.setDensity(a0.component1());
                            a2.setLayoutDirection(a0.component2());
                            a2.setCanvas(a0.component3());
                            a2.setSize-uvyYCjk(a0.component4-NH-jbRc());
                        }
                        u1.getAndroidCanvas().setInternalCanvas(canvas2);
                        goto label_43;
                    }
                    catch(Throwable throwable0) {
                    }
                    picture0.endRecording();
                    throw throwable0;
                }
            label_43:
                picture0.endRecording();
            }
        }
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setAlpha(float f) {
        this.v = f;
        this.d.setAlpha(f);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setAmbientShadowColor-8_81llA(long v) {
        this.C = v;
        int v1 = e0.toArgb-8_81llA(v);
        I.INSTANCE.setOutlineAmbientShadowColor(this.d, v1);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setBlendMode-s9anfk8(int v) {
        this.s = v;
        Paint paint0 = this.g;
        if(paint0 == null) {
            paint0 = new Paint();
            this.g = paint0;
        }
        paint0.setXfermode(new PorterDuffXfermode(androidx.compose.ui.graphics.c.toPorterDuffMode-s9anfk8(v)));
        this.c();
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setCameraDistance(float f) {
        DisplayMetrics displayMetrics0 = this.e.getDisplayMetrics();
        this.d.setCameraDistance(f * ((float)displayMetrics0.densityDpi));
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setClip(boolean z) {
        boolean z1 = false;
        this.q = z && !this.p;
        this.n = true;
        if(z && this.p) {
            z1 = true;
        }
        this.d.setClipToOutline(z1);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setColorFilter(d0 d00) {
        this.t = d00;
        Paint paint0 = this.g;
        if(paint0 == null) {
            paint0 = new Paint();
            this.g = paint0;
        }
        paint0.setColorFilter((d00 == null ? null : androidx.compose.ui.graphics.f.asAndroidColorFilter(d00)));
        this.c();
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setCompositingStrategy-Wpw9cng(int v) {
        this.u = v;
        this.c();
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setInvalidated(boolean z) {
        this.o = z;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setOutline-O0kMr_c(Outline outline0, long v) {
        H h0 = this.d;
        boolean z = h0.setLayerOutline(outline0);
        boolean z1 = false;
        if(this.getClip() && outline0 != null) {
            h0.setClipToOutline(true);
            if(this.q) {
                this.q = false;
                this.n = true;
            }
        }
        if(outline0 != null) {
            z1 = true;
        }
        this.p = z1;
        if(!z) {
            h0.invalidate();
            this.b();
        }
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setPivotOffset-k-4lQ0M(long v) {
        this.w = v;
        H h0 = this.d;
        if(j.isUnspecified-k-4lQ0M(v)) {
            I.INSTANCE.resetPivot(h0);
            return;
        }
        h0.setPivotX(i.getX-impl(v));
        h0.setPivotY(i.getY-impl(v));
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setPosition-H0pRuoY(int v, int v1, long v2) {
        H h0 = this.d;
        if(A.equals-impl0(this.m, v2)) {
            int v3 = this.k;
            if(v3 != v) {
                h0.offsetLeftAndRight(v - v3);
            }
            int v4 = this.l;
            if(v4 != v1) {
                h0.offsetTopAndBottom(v1 - v4);
            }
        }
        else {
            if(this.getClip()) {
                this.n = true;
            }
            h0.layout(v, v1, A.getWidth-impl(v2) + v, A.getHeight-impl(v2) + v1);
            this.m = v2;
        }
        this.k = v;
        this.l = v1;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setRenderEffect(n1 n10) {
        this.H = n10;
        if(Build.VERSION.SDK_INT >= 0x1F) {
            J.INSTANCE.setRenderEffect(this.d, n10);
        }
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setRotationX(float f) {
        this.E = f;
        this.d.setRotationX(f);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setRotationY(float f) {
        this.F = f;
        this.d.setRotationY(f);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setRotationZ(float f) {
        this.G = f;
        this.d.setRotation(f);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setScaleX(float f) {
        this.x = f;
        this.d.setScaleX(f);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setScaleY(float f) {
        this.y = f;
        this.d.setScaleY(f);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setShadowElevation(float f) {
        this.B = f;
        this.d.setElevation(f);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setSpotShadowColor-8_81llA(long v) {
        this.D = v;
        int v1 = e0.toArgb-8_81llA(v);
        I.INSTANCE.setOutlineSpotShadowColor(this.d, v1);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setTranslationX(float f) {
        this.z = f;
        this.d.setTranslationX(f);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setTranslationY(float f) {
        this.A = f;
        this.d.setTranslationY(f);
    }
}

