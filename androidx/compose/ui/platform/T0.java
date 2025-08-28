package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.graphics.RenderNode;

public abstract class t0 {
    public static int A(RenderNode renderNode0) {
        return renderNode0.getAmbientShadowColor();
    }

    public static float B(RenderNode renderNode0) {
        return renderNode0.getRotationZ();
    }

    public static int C(RenderNode renderNode0) {
        return renderNode0.getSpotShadowColor();
    }

    public static float D(RenderNode renderNode0) {
        return renderNode0.getRotationX();
    }

    public static float a(RenderNode renderNode0) {
        return renderNode0.getPivotY();
    }

    public static int b(RenderNode renderNode0) {
        return renderNode0.getLeft();
    }

    public static RenderNode c() {
        return new RenderNode("Compose");
    }

    public static void d(RenderNode renderNode0) {
        renderNode0.setUseCompositingLayer(true, null);
    }

    public static void e(RenderNode renderNode0, int v) {
        renderNode0.offsetLeftAndRight(v);
    }

    public static void f(RenderNode renderNode0, Matrix matrix0) {
        renderNode0.getInverseMatrix(matrix0);
    }

    public static boolean h(RenderNode renderNode0) {
        return renderNode0.getClipToOutline();
    }

    public static boolean i(RenderNode renderNode0, int v, int v1, int v2, int v3) {
        return renderNode0.setPosition(v, v1, v2, v3);
    }

    public static boolean j(RenderNode renderNode0, boolean z) {
        return renderNode0.setHasOverlappingRendering(z);
    }

    public static float k(RenderNode renderNode0) {
        return renderNode0.getAlpha();
    }

    public static int l(RenderNode renderNode0) {
        return renderNode0.getTop();
    }

    public static void m(RenderNode renderNode0) {
        renderNode0.setUseCompositingLayer(false, null);
    }

    public static void n(RenderNode renderNode0, int v) {
        renderNode0.offsetTopAndBottom(v);
    }

    public static boolean o(RenderNode renderNode0) {
        return renderNode0.getClipToBounds();
    }

    public static float p(RenderNode renderNode0) {
        return renderNode0.getTranslationY();
    }

    public static int q(RenderNode renderNode0) {
        return renderNode0.getRight();
    }

    public static boolean r(RenderNode renderNode0) {
        return renderNode0.hasOverlappingRendering();
    }

    public static float s(RenderNode renderNode0) {
        return renderNode0.getScaleX();
    }

    public static int t(RenderNode renderNode0) {
        return renderNode0.getBottom();
    }

    public static boolean u(RenderNode renderNode0) {
        return renderNode0.getUseCompositingLayer();
    }

    public static float v(RenderNode renderNode0) {
        return renderNode0.getScaleY();
    }

    public static int w(RenderNode renderNode0) {
        return renderNode0.getWidth();
    }

    public static float x(RenderNode renderNode0) {
        return renderNode0.getTranslationX();
    }

    public static int y(RenderNode renderNode0) {
        return renderNode0.getHeight();
    }

    public static float z(RenderNode renderNode0) {
        return renderNode0.getElevation();
    }
}

