package androidx.compose.ui.graphics.layer;

import O.j;
import U7.l;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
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
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.s;

public final class i implements f {
    public boolean A;
    public boolean B;
    public boolean C;
    public static final h Companion;
    public n1 D;
    public boolean E;
    public static boolean F;
    public static final AtomicBoolean G;
    public final long a;
    public final U b;
    public final c c;
    public final RenderNode d;
    public long e;
    public Paint f;
    public Matrix g;
    public boolean h;
    public long i;
    public int j;
    public int k;
    public d0 l;
    public float m;
    public boolean n;
    public long o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public long u;
    public long v;
    public float w;
    public float x;
    public float y;
    public float z;

    static {
        i.Companion = new h(null);
        i.G = new AtomicBoolean(true);
    }

    public i(View view0, long v, U u0, c c0) {
        super();
        this.a = v;
        this.b = u0;
        this.c = c0;
        RenderNode renderNode0 = RenderNode.create("Compose", view0);
        this.d = renderNode0;
        this.e = A.Companion.getZero-YbymL2g();
        this.i = A.Companion.getZero-YbymL2g();
        if(i.G.getAndSet(false)) {
            renderNode0.setScaleX(renderNode0.getScaleX());
            renderNode0.setScaleY(renderNode0.getScaleY());
            renderNode0.setTranslationX(renderNode0.getTranslationX());
            renderNode0.setTranslationY(renderNode0.getTranslationY());
            renderNode0.setElevation(renderNode0.getElevation());
            renderNode0.setRotation(renderNode0.getRotation());
            renderNode0.setRotationX(renderNode0.getRotationX());
            renderNode0.setRotationY(renderNode0.getRotationY());
            renderNode0.setCameraDistance(renderNode0.getCameraDistance());
            renderNode0.setPivotX(renderNode0.getPivotX());
            renderNode0.setPivotY(renderNode0.getPivotY());
            renderNode0.setClipToOutline(renderNode0.getClipToOutline());
            renderNode0.setClipToBounds(false);
            renderNode0.setAlpha(renderNode0.getAlpha());
            renderNode0.isValid();
            renderNode0.setLeftTopRightBottom(0, 0, 0, 0);
            renderNode0.offsetLeftAndRight(0);
            renderNode0.offsetTopAndBottom(0);
            int v1 = B.INSTANCE.getAmbientShadowColor(renderNode0);
            B.INSTANCE.setAmbientShadowColor(renderNode0, v1);
            int v2 = B.INSTANCE.getSpotShadowColor(renderNode0);
            B.INSTANCE.setSpotShadowColor(renderNode0, v2);
            this.discardDisplayListInternal$ui_graphics_release();
            renderNode0.setLayerType(0);
            renderNode0.setHasOverlappingRendering(renderNode0.hasOverlappingRendering());
        }
        if(i.F) {
            throw new NoClassDefFoundError();
        }
        renderNode0.setClipToBounds(false);
        this.b(androidx.compose.ui.graphics.layer.c.Companion.getAuto-ke2Ky5w());
        this.j = androidx.compose.ui.graphics.layer.c.Companion.getAuto-ke2Ky5w();
        this.k = K.Companion.getSrcOver-0nO6VwU();
        this.m = 1.0f;
        this.o = O.i.Companion.getUnspecified-F1C5BW0();
        this.p = 1.0f;
        this.q = 1.0f;
        this.u = b0.Companion.getBlack-0d7_KjU();
        this.v = b0.Companion.getBlack-0d7_KjU();
        this.z = 8.0f;
        this.E = true;
    }

    public i(View view0, long v, U u0, c c0, int v1, s s0) {
        if((v1 & 4) != 0) {
            u0 = new U();
        }
        if((v1 & 8) != 0) {
            c0 = new c();
        }
        this(view0, v, u0, c0);
    }

    public final void a() {
        boolean z = false;
        boolean z1 = this.getClip() && !this.h;
        if(this.getClip() && this.h) {
            z = true;
        }
        if(z1 != this.B) {
            this.B = z1;
            this.d.setClipToBounds(z1);
        }
        if(z != this.C) {
            this.C = z;
            this.d.setClipToOutline(z);
        }
    }

    public static final boolean access$getTestFailCreateRenderNode$cp() {
        return i.F;
    }

    public static final void access$setTestFailCreateRenderNode$cp(boolean z) {
        i.F = z;
    }

    public final void b(int v) {
        RenderNode renderNode0 = this.d;
        b b0 = androidx.compose.ui.graphics.layer.c.Companion;
        if(androidx.compose.ui.graphics.layer.c.equals-impl0(v, b0.getOffscreen-ke2Ky5w())) {
            renderNode0.setLayerType(2);
            renderNode0.setLayerPaint(this.f);
            renderNode0.setHasOverlappingRendering(true);
            return;
        }
        if(androidx.compose.ui.graphics.layer.c.equals-impl0(v, b0.getModulateAlpha-ke2Ky5w())) {
            renderNode0.setLayerType(0);
            renderNode0.setLayerPaint(this.f);
            renderNode0.setHasOverlappingRendering(false);
            return;
        }
        renderNode0.setLayerType(0);
        renderNode0.setLayerPaint(this.f);
        renderNode0.setHasOverlappingRendering(true);
    }

    public final void c() {
        b b0 = androidx.compose.ui.graphics.layer.c.Companion;
        if(!androidx.compose.ui.graphics.layer.c.equals-impl0(this.getCompositingStrategy-ke2Ky5w(), b0.getOffscreen-ke2Ky5w()) && K.equals-impl0(this.getBlendMode-0nO6VwU(), K.Companion.getSrcOver-0nO6VwU()) && this.getColorFilter() == null) {
            this.b(this.getCompositingStrategy-ke2Ky5w());
            return;
        }
        this.b(b0.getOffscreen-ke2Ky5w());
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public Matrix calculateMatrix() {
        Matrix matrix0 = this.g;
        if(matrix0 == null) {
            matrix0 = new Matrix();
            this.g = matrix0;
        }
        this.d.getMatrix(matrix0);
        return matrix0;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void discardDisplayList() {
        this.discardDisplayListInternal$ui_graphics_release();
    }

    public final void discardDisplayListInternal$ui_graphics_release() {
        androidx.compose.ui.graphics.layer.A.INSTANCE.discardDisplayList(this.d);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void draw(T t0) {
        Canvas canvas0 = e.getNativeCanvas(t0);
        kotlin.jvm.internal.A.checkNotNull(canvas0, "null cannot be cast to non-null type android.view.DisplayListCanvas");
        ((DisplayListCanvas)canvas0).drawRenderNode(this.d);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getAlpha() {
        return this.m;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public long getAmbientShadowColor-0d7_KjU() {
        return this.u;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public int getBlendMode-0nO6VwU() {
        return this.k;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getCameraDistance() {
        return this.z;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public boolean getClip() {
        return this.A;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public d0 getColorFilter() {
        return this.l;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public int getCompositingStrategy-ke2Ky5w() {
        return this.j;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public boolean getHasDisplayList() {
        return this.d.isValid();
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public long getLayerId() {
        return 0L;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public long getOwnerId() {
        return this.a;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public long getPivotOffset-F1C5BW0() {
        return this.o;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public n1 getRenderEffect() {
        return this.D;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getRotationX() {
        return this.w;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getRotationY() {
        return this.x;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getRotationZ() {
        return this.y;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getScaleX() {
        return this.p;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getScaleY() {
        return this.q;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getShadowElevation() {
        return this.t;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public long getSpotShadowColor-0d7_KjU() {
        return this.v;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getTranslationX() {
        return this.r;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getTranslationY() {
        return this.s;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public boolean isInvalidated() {
        return this.E;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void record(g0.e e0, LayoutDirection layoutDirection0, GraphicsLayer graphicsLayer0, l l0) {
        DisplayListCanvas displayListCanvas0 = this.d.start(Math.max(A.getWidth-impl(this.e), A.getWidth-impl(this.i)), Math.max(A.getHeight-impl(this.e), A.getHeight-impl(this.i)));
        try {
            U u0 = this.b;
            Canvas canvas0 = u0.getAndroidCanvas().getInternalCanvas();
            u0.getAndroidCanvas().setInternalCanvas(((Canvas)displayListCanvas0));
            d d0 = u0.getAndroidCanvas();
            c c0 = this.c;
            long v = g0.B.toSize-ozmzZPI(this.e);
            g0.e e1 = ((androidx.compose.ui.graphics.drawscope.b)c0.getDrawContext()).getDensity();
            LayoutDirection layoutDirection1 = ((androidx.compose.ui.graphics.drawscope.b)c0.getDrawContext()).getLayoutDirection();
            T t0 = ((androidx.compose.ui.graphics.drawscope.b)c0.getDrawContext()).getCanvas();
            long v1 = ((androidx.compose.ui.graphics.drawscope.b)c0.getDrawContext()).getSize-NH-jbRc();
            GraphicsLayer graphicsLayer1 = ((androidx.compose.ui.graphics.drawscope.b)c0.getDrawContext()).getGraphicsLayer();
            androidx.compose.ui.graphics.drawscope.b b0 = (androidx.compose.ui.graphics.drawscope.b)c0.getDrawContext();
            b0.setDensity(e0);
            b0.setLayoutDirection(layoutDirection0);
            b0.setCanvas(d0);
            b0.setSize-uvyYCjk(v);
            b0.setGraphicsLayer(graphicsLayer0);
            d0.save();
            try {
                l0.invoke(c0);
            }
            catch(Throwable throwable1) {
                d0.restore();
                androidx.compose.ui.graphics.drawscope.b b1 = (androidx.compose.ui.graphics.drawscope.b)c0.getDrawContext();
                b1.setDensity(e1);
                b1.setLayoutDirection(layoutDirection1);
                b1.setCanvas(t0);
                b1.setSize-uvyYCjk(v1);
                b1.setGraphicsLayer(graphicsLayer1);
                throw throwable1;
            }
            d0.restore();
            androidx.compose.ui.graphics.drawscope.b b2 = (androidx.compose.ui.graphics.drawscope.b)c0.getDrawContext();
            b2.setDensity(e1);
            b2.setLayoutDirection(layoutDirection1);
            b2.setCanvas(t0);
            b2.setSize-uvyYCjk(v1);
            b2.setGraphicsLayer(graphicsLayer1);
            u0.getAndroidCanvas().setInternalCanvas(canvas0);
        }
        catch(Throwable throwable0) {
            this.d.end(displayListCanvas0);
            throw throwable0;
        }
        this.d.end(displayListCanvas0);
        this.setInvalidated(false);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setAlpha(float f) {
        this.m = f;
        this.d.setAlpha(f);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setAmbientShadowColor-8_81llA(long v) {
        this.u = v;
        int v1 = e0.toArgb-8_81llA(v);
        B.INSTANCE.setAmbientShadowColor(this.d, v1);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setBlendMode-s9anfk8(int v) {
        if(!K.equals-impl0(this.k, v)) {
            this.k = v;
            Paint paint0 = this.f;
            if(paint0 == null) {
                paint0 = new Paint();
                this.f = paint0;
            }
            paint0.setXfermode(new PorterDuffXfermode(androidx.compose.ui.graphics.c.toPorterDuffMode-s9anfk8(v)));
            this.c();
        }
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setCameraDistance(float f) {
        this.z = f;
        this.d.setCameraDistance(-f);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setClip(boolean z) {
        this.A = z;
        this.a();
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setColorFilter(d0 d00) {
        this.l = d00;
        if(d00 != null) {
            this.b(androidx.compose.ui.graphics.layer.c.Companion.getOffscreen-ke2Ky5w());
            RenderNode renderNode0 = this.d;
            Paint paint0 = this.f;
            if(paint0 == null) {
                paint0 = new Paint();
                this.f = paint0;
            }
            paint0.setColorFilter(androidx.compose.ui.graphics.f.asAndroidColorFilter(d00));
            renderNode0.setLayerPaint(paint0);
            return;
        }
        this.c();
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setCompositingStrategy-Wpw9cng(int v) {
        this.j = v;
        this.c();
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setInvalidated(boolean z) {
        this.E = z;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setOutline-O0kMr_c(Outline outline0, long v) {
        this.i = v;
        this.d.setOutline(outline0);
        this.h = outline0 != null;
        this.a();
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setPivotOffset-k-4lQ0M(long v) {
        this.o = v;
        if(j.isUnspecified-k-4lQ0M(v)) {
            this.n = true;
            this.d.setPivotX(((float)A.getWidth-impl(this.e)) / 2.0f);
            this.d.setPivotY(((float)A.getHeight-impl(this.e)) / 2.0f);
            return;
        }
        this.n = false;
        this.d.setPivotX(O.i.getX-impl(v));
        this.d.setPivotY(O.i.getY-impl(v));
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setPosition-H0pRuoY(int v, int v1, long v2) {
        this.d.setLeftTopRightBottom(v, v1, A.getWidth-impl(v2) + v, A.getHeight-impl(v2) + v1);
        if(!A.equals-impl0(this.e, v2)) {
            if(this.n) {
                this.d.setPivotX(((float)A.getWidth-impl(v2)) / 2.0f);
                this.d.setPivotY(((float)A.getHeight-impl(v2)) / 2.0f);
            }
            this.e = v2;
        }
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setRenderEffect(n1 n10) {
        this.D = n10;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setRotationX(float f) {
        this.w = f;
        this.d.setRotationX(f);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setRotationY(float f) {
        this.x = f;
        this.d.setRotationY(f);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setRotationZ(float f) {
        this.y = f;
        this.d.setRotation(f);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setScaleX(float f) {
        this.p = f;
        this.d.setScaleX(f);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setScaleY(float f) {
        this.q = f;
        this.d.setScaleY(f);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setShadowElevation(float f) {
        this.t = f;
        this.d.setElevation(f);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setSpotShadowColor-8_81llA(long v) {
        this.v = v;
        int v1 = e0.toArgb-8_81llA(v);
        B.INSTANCE.setSpotShadowColor(this.d, v1);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setTranslationX(float f) {
        this.r = f;
        this.d.setTranslationX(f);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setTranslationY(float f) {
        this.s = f;
        this.d.setTranslationY(f);
    }
}

