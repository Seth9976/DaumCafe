package androidx.compose.ui.platform;

import U7.l;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.U;
import androidx.compose.ui.graphics.d;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.n0;
import androidx.compose.ui.graphics.n1;
import kotlin.jvm.internal.A;

public final class e1 implements B0 {
    public static final int $stable;
    public static final d1 Companion;
    public final AndroidComposeView a;
    public final RenderNode b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public n1 h;
    public boolean i;
    public static boolean j;
    public static boolean k;

    static {
        e1.Companion = new d1(null);
        e1.$stable = 8;
        e1.k = true;
    }

    public e1(AndroidComposeView androidComposeView0) {
        super();
        this.a = androidComposeView0;
        RenderNode renderNode0 = RenderNode.create("Compose", androidComposeView0);
        this.b = renderNode0;
        this.c = n0.Companion.getAuto--NrFUSI();
        if(e1.k) {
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
            int v = l1.INSTANCE.getAmbientShadowColor(renderNode0);
            l1.INSTANCE.setAmbientShadowColor(renderNode0, v);
            int v1 = l1.INSTANCE.getSpotShadowColor(renderNode0);
            l1.INSTANCE.setSpotShadowColor(renderNode0, v1);
            k1.INSTANCE.discardDisplayList(renderNode0);
            renderNode0.setLayerType(0);
            renderNode0.setHasOverlappingRendering(renderNode0.hasOverlappingRendering());
            e1.k = false;
        }
        if(e1.j) {
            throw new NoClassDefFoundError();
        }
    }

    public static final boolean access$getTestFailCreateRenderNode$cp() {
        return e1.j;
    }

    public static final void access$setTestFailCreateRenderNode$cp(boolean z) {
        e1.j = z;
    }

    @Override  // androidx.compose.ui.platform.B0
    public void discardDisplayList() {
        k1.INSTANCE.discardDisplayList(this.b);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void drawInto(Canvas canvas0) {
        A.checkNotNull(canvas0, "null cannot be cast to non-null type android.view.DisplayListCanvas");
        ((DisplayListCanvas)canvas0).drawRenderNode(this.b);
    }

    @Override  // androidx.compose.ui.platform.B0
    public C0 dumpRenderNodeData() {
        return new C0(0L, 0, 0, 0, 0, 0, 0, this.b.getScaleX(), this.b.getScaleY(), this.b.getTranslationX(), this.b.getTranslationY(), this.b.getElevation(), this.getAmbientShadowColor(), this.getSpotShadowColor(), this.b.getRotation(), this.b.getRotationX(), this.b.getRotationY(), this.b.getCameraDistance(), this.b.getPivotX(), this.b.getPivotY(), this.b.getClipToOutline(), this.getClipToBounds(), this.b.getAlpha(), this.getRenderEffect(), this.c, null);
    }

    @Override  // androidx.compose.ui.platform.B0
    public float getAlpha() {
        return this.b.getAlpha();
    }

    @Override  // androidx.compose.ui.platform.B0
    public int getAmbientShadowColor() {
        return l1.INSTANCE.getAmbientShadowColor(this.b);
    }

    @Override  // androidx.compose.ui.platform.B0
    public int getBottom() {
        return this.g;
    }

    @Override  // androidx.compose.ui.platform.B0
    public float getCameraDistance() {
        return -this.b.getCameraDistance();
    }

    @Override  // androidx.compose.ui.platform.B0
    public boolean getClipToBounds() {
        return this.i;
    }

    @Override  // androidx.compose.ui.platform.B0
    public boolean getClipToOutline() {
        return this.b.getClipToOutline();
    }

    @Override  // androidx.compose.ui.platform.B0
    public int getCompositingStrategy--NrFUSI() {
        return this.c;
    }

    @Override  // androidx.compose.ui.platform.B0
    public float getElevation() {
        return this.b.getElevation();
    }

    @Override  // androidx.compose.ui.platform.B0
    public boolean getHasDisplayList() {
        return this.b.isValid();
    }

    @Override  // androidx.compose.ui.platform.B0
    public int getHeight() {
        return this.getBottom() - this.getTop();
    }

    @Override  // androidx.compose.ui.platform.B0
    public void getInverseMatrix(Matrix matrix0) {
        this.b.getInverseMatrix(matrix0);
    }

    // 去混淆评级： 低(20)
    public final int getLayerType$ui_release() {
        return n0.equals-impl0(this.c, n0.Companion.getOffscreen--NrFUSI()) ? 2 : 0;
    }

    @Override  // androidx.compose.ui.platform.B0
    public int getLeft() {
        return this.d;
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
        return this.b.getPivotY();
    }

    @Override  // androidx.compose.ui.platform.B0
    public n1 getRenderEffect() {
        return this.h;
    }

    @Override  // androidx.compose.ui.platform.B0
    public int getRight() {
        return this.f;
    }

    @Override  // androidx.compose.ui.platform.B0
    public float getRotationX() {
        return this.b.getRotationX();
    }

    @Override  // androidx.compose.ui.platform.B0
    public float getRotationY() {
        return this.b.getRotationY();
    }

    @Override  // androidx.compose.ui.platform.B0
    public float getRotationZ() {
        return this.b.getRotation();
    }

    @Override  // androidx.compose.ui.platform.B0
    public float getScaleX() {
        return this.b.getScaleX();
    }

    @Override  // androidx.compose.ui.platform.B0
    public float getScaleY() {
        return this.b.getScaleY();
    }

    @Override  // androidx.compose.ui.platform.B0
    public int getSpotShadowColor() {
        return l1.INSTANCE.getSpotShadowColor(this.b);
    }

    @Override  // androidx.compose.ui.platform.B0
    public int getTop() {
        return this.e;
    }

    @Override  // androidx.compose.ui.platform.B0
    public float getTranslationX() {
        return this.b.getTranslationX();
    }

    @Override  // androidx.compose.ui.platform.B0
    public float getTranslationY() {
        return this.b.getTranslationY();
    }

    @Override  // androidx.compose.ui.platform.B0
    public long getUniqueId() {
        return 0L;
    }

    @Override  // androidx.compose.ui.platform.B0
    public int getWidth() {
        return this.getRight() - this.getLeft();
    }

    public final boolean hasOverlappingRendering$ui_release() {
        return this.b.hasOverlappingRendering();
    }

    @Override  // androidx.compose.ui.platform.B0
    public void offsetLeftAndRight(int v) {
        this.setLeft(this.getLeft() + v);
        this.setRight(this.getRight() + v);
        this.b.offsetLeftAndRight(v);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void offsetTopAndBottom(int v) {
        this.setTop(this.getTop() + v);
        this.setBottom(this.getBottom() + v);
        this.b.offsetTopAndBottom(v);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void record(U u0, U0 u00, l l0) {
        int v = this.getWidth();
        int v1 = this.getHeight();
        DisplayListCanvas displayListCanvas0 = this.b.start(v, v1);
        Canvas canvas0 = u0.getAndroidCanvas().getInternalCanvas();
        u0.getAndroidCanvas().setInternalCanvas(((Canvas)displayListCanvas0));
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
        this.b.end(displayListCanvas0);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setAlpha(float f) {
        this.b.setAlpha(f);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setAmbientShadowColor(int v) {
        l1.INSTANCE.setAmbientShadowColor(this.b, v);
    }

    public void setBottom(int v) {
        this.g = v;
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setCameraDistance(float f) {
        this.b.setCameraDistance(-f);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setClipToBounds(boolean z) {
        this.i = z;
        this.b.setClipToBounds(z);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setClipToOutline(boolean z) {
        this.b.setClipToOutline(z);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setCompositingStrategy-aDBOjCE(int v) {
        m0 m00 = n0.Companion;
        if(n0.equals-impl0(v, m00.getOffscreen--NrFUSI())) {
            this.b.setLayerType(2);
            this.b.setHasOverlappingRendering(true);
        }
        else if(n0.equals-impl0(v, m00.getModulateAlpha--NrFUSI())) {
            this.b.setLayerType(0);
            this.b.setHasOverlappingRendering(false);
        }
        else {
            this.b.setLayerType(0);
            this.b.setHasOverlappingRendering(true);
        }
        this.c = v;
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setElevation(float f) {
        this.b.setElevation(f);
    }

    @Override  // androidx.compose.ui.platform.B0
    public boolean setHasOverlappingRendering(boolean z) {
        return this.b.setHasOverlappingRendering(z);
    }

    public void setLeft(int v) {
        this.d = v;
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
        this.setLeft(v);
        this.setTop(v1);
        this.setRight(v2);
        this.setBottom(v3);
        return this.b.setLeftTopRightBottom(v, v1, v2, v3);
    }

    @Override  // androidx.compose.ui.platform.B0
    public void setRenderEffect(n1 n10) {
        this.h = n10;
    }

    public void setRight(int v) {
        this.f = v;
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
        this.b.setRotation(f);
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
        l1.INSTANCE.setSpotShadowColor(this.b, v);
    }

    public void setTop(int v) {
        this.e = v;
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

