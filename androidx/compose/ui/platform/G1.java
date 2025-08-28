package androidx.compose.ui.platform;

import Q1.s;
import U7.l;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build.VERSION;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.U;
import androidx.compose.ui.graphics.d;
import androidx.compose.ui.graphics.layer.j;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.n0;
import androidx.compose.ui.graphics.n1;

public final class g1 implements B0 {
    public static final int $stable = 8;
    public final AndroidComposeView a;
    public final RenderNode b;
    public n1 c;
    public int d;

    public g1(AndroidComposeView androidComposeView0) {
        super();
        this.a = androidComposeView0;
        this.b = t0.c();
        this.d = n0.Companion.getAuto--NrFUSI();
    }

    @Override  // androidx.compose.ui.platform.B0
    public void discardDisplayList() {
        this.b.discardDisplayList();
    }

    @Override  // androidx.compose.ui.platform.B0
    public void drawInto(Canvas canvas0) {
        s.l(canvas0, this.b);
    }

    @Override  // androidx.compose.ui.platform.B0
    public C0 dumpRenderNodeData() {
        return new C0(this.b.getUniqueId(), t0.b(this.b), t0.l(this.b), t0.q(this.b), t0.t(this.b), t0.w(this.b), t0.y(this.b), t0.s(this.b), t0.v(this.b), t0.x(this.b), t0.p(this.b), t0.z(this.b), t0.A(this.b), t0.C(this.b), t0.B(this.b), t0.D(this.b), this.b.getRotationY(), this.b.getCameraDistance(), this.b.getPivotX(), t0.a(this.b), t0.h(this.b), t0.o(this.b), t0.k(this.b), this.c, this.d, null);
    }

    @Override  // androidx.compose.ui.platform.B0
    public float getAlpha() {
        return t0.k(this.b);
    }

    @Override  // androidx.compose.ui.platform.B0
    public int getAmbientShadowColor() {
        return t0.A(this.b);
    }

    @Override  // androidx.compose.ui.platform.B0
    public int getBottom() {
        return t0.t(this.b);
    }

    @Override  // androidx.compose.ui.platform.B0
    public float getCameraDistance() {
        return this.b.getCameraDistance();
    }

    @Override  // androidx.compose.ui.platform.B0
    public boolean getClipToBounds() {
        return t0.o(this.b);
    }

    @Override  // androidx.compose.ui.platform.B0
    public boolean getClipToOutline() {
        return t0.h(this.b);
    }

    @Override  // androidx.compose.ui.platform.B0
    public int getCompositingStrategy--NrFUSI() {
        return this.d;
    }

    @Override  // androidx.compose.ui.platform.B0
    public float getElevation() {
        return t0.z(this.b);
    }

    @Override  // androidx.compose.ui.platform.B0
    public boolean getHasDisplayList() {
        return this.b.hasDisplayList();
    }

    @Override  // androidx.compose.ui.platform.B0
    public int getHeight() {
        return t0.y(this.b);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void getInverseMatrix(Matrix matrix0) {
        t0.f(this.b, matrix0);
    }

    @Override  // androidx.compose.ui.platform.B0
    public int getLeft() {
        return t0.b(this.b);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void getMatrix(Matrix matrix0) {
        this.b.getMatrix(matrix0);
    }

    public final AndroidComposeView getOwnerView() {
        return this.a;
    }

    @Override  // androidx.compose.ui.platform.B0
    public float getPivotX() {
        return this.b.getPivotX();
    }

    @Override  // androidx.compose.ui.platform.B0
    public float getPivotY() {
        return t0.a(this.b);
    }

    @Override  // androidx.compose.ui.platform.B0
    public n1 getRenderEffect() {
        return this.c;
    }

    @Override  // androidx.compose.ui.platform.B0
    public int getRight() {
        return t0.q(this.b);
    }

    @Override  // androidx.compose.ui.platform.B0
    public float getRotationX() {
        return t0.D(this.b);
    }

    @Override  // androidx.compose.ui.platform.B0
    public float getRotationY() {
        return this.b.getRotationY();
    }

    @Override  // androidx.compose.ui.platform.B0
    public float getRotationZ() {
        return t0.B(this.b);
    }

    @Override  // androidx.compose.ui.platform.B0
    public float getScaleX() {
        return t0.s(this.b);
    }

    @Override  // androidx.compose.ui.platform.B0
    public float getScaleY() {
        return t0.v(this.b);
    }

    @Override  // androidx.compose.ui.platform.B0
    public int getSpotShadowColor() {
        return t0.C(this.b);
    }

    @Override  // androidx.compose.ui.platform.B0
    public int getTop() {
        return t0.l(this.b);
    }

    @Override  // androidx.compose.ui.platform.B0
    public float getTranslationX() {
        return t0.x(this.b);
    }

    @Override  // androidx.compose.ui.platform.B0
    public float getTranslationY() {
        return t0.p(this.b);
    }

    @Override  // androidx.compose.ui.platform.B0
    public long getUniqueId() {
        return this.b.getUniqueId();
    }

    @Override  // androidx.compose.ui.platform.B0
    public int getWidth() {
        return t0.w(this.b);
    }

    public final boolean hasOverlappingRendering$ui_release() {
        return t0.r(this.b);
    }

    public final boolean isUsingCompositingLayer$ui_release() {
        return t0.u(this.b);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void offsetLeftAndRight(int v) {
        t0.e(this.b, v);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void offsetTopAndBottom(int v) {
        t0.n(this.b, v);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void record(U u0, U0 u00, l l0) {
        RecordingCanvas recordingCanvas0 = s.e(this.b);
        Canvas canvas0 = u0.getAndroidCanvas().getInternalCanvas();
        u0.getAndroidCanvas().setInternalCanvas(recordingCanvas0);
        d d0 = u0.getAndroidCanvas();
        if(u00 != null) {
            d0.save();
            T.clipPath-mtrdD-E$default(d0, u00, 0, 2, null);
        }
        l0.invoke(d0);
        if(u00 != null) {
            d0.restore();
        }
        u0.getAndroidCanvas().setInternalCanvas(canvas0);
        s.m(this.b);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setAlpha(float f) {
        this.b.setAlpha(f);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setAmbientShadowColor(int v) {
        this.b.setAmbientShadowColor(v);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setCameraDistance(float f) {
        this.b.setCameraDistance(f);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setClipToBounds(boolean z) {
        this.b.setClipToBounds(z);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setClipToOutline(boolean z) {
        this.b.setClipToOutline(z);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setCompositingStrategy-aDBOjCE(int v) {
        RenderNode renderNode0 = this.b;
        m0 m00 = n0.Companion;
        if(n0.equals-impl0(v, m00.getOffscreen--NrFUSI())) {
            t0.d(renderNode0);
            j.n(renderNode0);
        }
        else if(n0.equals-impl0(v, m00.getModulateAlpha--NrFUSI())) {
            t0.m(renderNode0);
            j.t(renderNode0);
        }
        else {
            t0.m(renderNode0);
            j.n(renderNode0);
        }
        this.d = v;
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setElevation(float f) {
        this.b.setElevation(f);
    }

    @Override  // androidx.compose.ui.platform.B0
    public boolean setHasOverlappingRendering(boolean z) {
        return t0.j(this.b, z);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setOutline(Outline outline0) {
        this.b.setOutline(outline0);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setPivotX(float f) {
        this.b.setPivotX(f);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setPivotY(float f) {
        this.b.setPivotY(f);
    }

    @Override  // androidx.compose.ui.platform.B0
    public boolean setPosition(int v, int v1, int v2, int v3) {
        return t0.i(this.b, v, v1, v2, v3);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setRenderEffect(n1 n10) {
        this.c = n10;
        if(Build.VERSION.SDK_INT >= 0x1F) {
            h1.INSTANCE.setRenderEffect(this.b, n10);
        }
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setRotationX(float f) {
        this.b.setRotationX(f);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setRotationY(float f) {
        this.b.setRotationY(f);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setRotationZ(float f) {
        this.b.setRotationZ(f);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setScaleX(float f) {
        this.b.setScaleX(f);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setScaleY(float f) {
        this.b.setScaleY(f);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setSpotShadowColor(int v) {
        this.b.setSpotShadowColor(v);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setTranslationX(float f) {
        this.b.setTranslationX(f);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setTranslationY(float f) {
        this.b.setTranslationY(f);
    }
}

