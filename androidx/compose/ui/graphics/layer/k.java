package androidx.compose.ui.graphics.layer;

import O.i;
import O.r;
import U7.l;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build.VERSION;
import androidx.compose.ui.graphics.K;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.U;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.drawscope.c;
import androidx.compose.ui.graphics.e0;
import androidx.compose.ui.graphics.e;
import androidx.compose.ui.graphics.n1;
import androidx.compose.ui.unit.LayoutDirection;
import g0.A;
import g0.B;
import kotlin.jvm.internal.s;

public final class k implements f {
    public n1 A;
    public int B;
    public boolean C;
    public final long a;
    public final U b;
    public final c c;
    public final RenderNode d;
    public long e;
    public Paint f;
    public Matrix g;
    public boolean h;
    public float i;
    public int j;
    public d0 k;
    public long l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public long r;
    public long s;
    public float t;
    public float u;
    public float v;
    public float w;
    public boolean x;
    public boolean y;
    public boolean z;

    public k(long v, U u0, c c0) {
        super();
        this.a = v;
        this.b = u0;
        this.c = c0;
        RenderNode renderNode0 = j.b();
        this.d = renderNode0;
        this.e = r.Companion.getZero-NH-jbRc();
        j.x(renderNode0);
        this.b(renderNode0, androidx.compose.ui.graphics.layer.c.Companion.getAuto-ke2Ky5w());
        this.i = 1.0f;
        this.j = K.Companion.getSrcOver-0nO6VwU();
        this.l = i.Companion.getUnspecified-F1C5BW0();
        this.m = 1.0f;
        this.n = 1.0f;
        this.r = b0.Companion.getBlack-0d7_KjU();
        this.s = b0.Companion.getBlack-0d7_KjU();
        this.w = 8.0f;
        this.B = androidx.compose.ui.graphics.layer.c.Companion.getAuto-ke2Ky5w();
        this.C = true;
    }

    public k(long v, U u0, c c0, int v1, s s0) {
        if((v1 & 2) != 0) {
            u0 = new U();
        }
        if((v1 & 4) != 0) {
            c0 = new c();
        }
        this(v, u0, c0);
    }

    public final void a() {
        boolean z = false;
        boolean z1 = this.getClip() && !this.h;
        if(this.getClip() && this.h) {
            z = true;
        }
        if(z1 != this.y) {
            this.y = z1;
            this.d.setClipToBounds(z1);
        }
        if(z != this.z) {
            this.z = z;
            this.d.setClipToOutline(z);
        }
    }

    public final void b(RenderNode renderNode0, int v) {
        b b0 = androidx.compose.ui.graphics.layer.c.Companion;
        if(androidx.compose.ui.graphics.layer.c.equals-impl0(v, b0.getOffscreen-ke2Ky5w())) {
            j.i(renderNode0, this.f);
            j.n(renderNode0);
            return;
        }
        if(androidx.compose.ui.graphics.layer.c.equals-impl0(v, b0.getModulateAlpha-ke2Ky5w())) {
            j.q(renderNode0, this.f);
            j.t(renderNode0);
            return;
        }
        j.q(renderNode0, this.f);
        j.n(renderNode0);
    }

    public final void c() {
        b b0 = androidx.compose.ui.graphics.layer.c.Companion;
        if(!androidx.compose.ui.graphics.layer.c.equals-impl0(this.getCompositingStrategy-ke2Ky5w(), b0.getOffscreen-ke2Ky5w()) && K.equals-impl0(this.getBlendMode-0nO6VwU(), K.Companion.getSrcOver-0nO6VwU()) && this.getColorFilter() == null && this.getRenderEffect() == null) {
            this.b(this.d, this.getCompositingStrategy-ke2Ky5w());
            return;
        }
        int v = b0.getOffscreen-ke2Ky5w();
        this.b(this.d, v);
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
        this.d.discardDisplayList();
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void draw(T t0) {
        Q1.s.l(e.getNativeCanvas(t0), this.d);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getAlpha() {
        return this.i;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public long getAmbientShadowColor-0d7_KjU() {
        return this.r;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public int getBlendMode-0nO6VwU() {
        return this.j;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getCameraDistance() {
        return this.w;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public boolean getClip() {
        return this.x;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public d0 getColorFilter() {
        return this.k;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public int getCompositingStrategy-ke2Ky5w() {
        return this.B;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public boolean getHasDisplayList() {
        return this.d.hasDisplayList();
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public long getLayerId() {
        return this.d.getUniqueId();
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public long getOwnerId() {
        return this.a;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public long getPivotOffset-F1C5BW0() {
        return this.l;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public n1 getRenderEffect() {
        return this.A;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getRotationX() {
        return this.t;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getRotationY() {
        return this.u;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getRotationZ() {
        return this.v;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getScaleX() {
        return this.m;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getScaleY() {
        return this.n;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getShadowElevation() {
        return this.q;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public long getSpotShadowColor-0d7_KjU() {
        return this.s;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getTranslationX() {
        return this.o;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public float getTranslationY() {
        return this.p;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public boolean isInvalidated() {
        return this.C;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void record(g0.e e0, LayoutDirection layoutDirection0, GraphicsLayer graphicsLayer0, l l0) {
        RecordingCanvas recordingCanvas0 = Q1.s.e(this.d);
        try {
            this.b.getAndroidCanvas().setInternalCanvas(recordingCanvas0);
            androidx.compose.ui.graphics.drawscope.b b0 = (androidx.compose.ui.graphics.drawscope.b)this.c.getDrawContext();
            b0.setDensity(e0);
            b0.setLayoutDirection(layoutDirection0);
            b0.setGraphicsLayer(graphicsLayer0);
            b0.setSize-uvyYCjk(this.e);
            b0.setCanvas(this.b.getAndroidCanvas());
            l0.invoke(this.c);
            this.b.getAndroidCanvas().setInternalCanvas(this.b.getAndroidCanvas().getInternalCanvas());
        }
        catch(Throwable throwable0) {
            Q1.s.m(this.d);
            throw throwable0;
        }
        Q1.s.m(this.d);
        this.setInvalidated(false);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setAlpha(float f) {
        this.i = f;
        this.d.setAlpha(f);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setAmbientShadowColor-8_81llA(long v) {
        this.r = v;
        int v1 = e0.toArgb-8_81llA(v);
        this.d.setAmbientShadowColor(v1);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setBlendMode-s9anfk8(int v) {
        this.j = v;
        Paint paint0 = this.f;
        if(paint0 == null) {
            paint0 = new Paint();
            this.f = paint0;
        }
        paint0.setBlendMode(androidx.compose.ui.graphics.c.toAndroidBlendMode-s9anfk8(v));
        this.c();
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setCameraDistance(float f) {
        this.w = f;
        this.d.setCameraDistance(f);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setClip(boolean z) {
        this.x = z;
        this.a();
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setColorFilter(d0 d00) {
        this.k = d00;
        Paint paint0 = this.f;
        if(paint0 == null) {
            paint0 = new Paint();
            this.f = paint0;
        }
        paint0.setColorFilter((d00 == null ? null : androidx.compose.ui.graphics.f.asAndroidColorFilter(d00)));
        this.c();
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setCompositingStrategy-Wpw9cng(int v) {
        this.B = v;
        this.c();
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setInvalidated(boolean z) {
        this.C = z;
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setOutline-O0kMr_c(Outline outline0, long v) {
        this.d.setOutline(outline0);
        this.h = outline0 != null;
        this.a();
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setPivotOffset-k-4lQ0M(long v) {
        this.l = v;
        if(O.j.isUnspecified-k-4lQ0M(v)) {
            this.d.resetPivot();
            return;
        }
        this.d.setPivotX(i.getX-impl(v));
        this.d.setPivotY(i.getY-impl(v));
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setPosition-H0pRuoY(int v, int v1, long v2) {
        this.d.setPosition(v, v1, A.getWidth-impl(v2) + v, A.getHeight-impl(v2) + v1);
        this.e = B.toSize-ozmzZPI(v2);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setRenderEffect(n1 n10) {
        this.A = n10;
        if(Build.VERSION.SDK_INT >= 0x1F) {
            C.INSTANCE.setRenderEffect(this.d, n10);
        }
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setRotationX(float f) {
        this.t = f;
        this.d.setRotationX(f);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setRotationY(float f) {
        this.u = f;
        this.d.setRotationY(f);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setRotationZ(float f) {
        this.v = f;
        this.d.setRotationZ(f);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setScaleX(float f) {
        this.m = f;
        this.d.setScaleX(f);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setScaleY(float f) {
        this.n = f;
        this.d.setScaleY(f);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setShadowElevation(float f) {
        this.q = f;
        this.d.setElevation(f);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setSpotShadowColor-8_81llA(long v) {
        this.s = v;
        int v1 = e0.toArgb-8_81llA(v);
        this.d.setSpotShadowColor(v1);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setTranslationX(float f) {
        this.o = f;
        this.d.setTranslationX(f);
    }

    @Override  // androidx.compose.ui.graphics.layer.f
    public void setTranslationY(float f) {
        this.p = f;
        this.d.setTranslationY(f);
    }
}

