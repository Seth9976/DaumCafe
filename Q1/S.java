package Q1;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Insets;
import android.graphics.RenderNode;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Bundle;
import android.util.Size;
import android.view.Window;
import android.view.contentcapture.ContentCaptureSession;
import android.webkit.WebViewRenderProcess;

public abstract class s {
    public static BlendMode A() {
        return BlendMode.EXCLUSION;
    }

    public static BlendMode B() {
        return BlendMode.MULTIPLY;
    }

    public static BlendMode C() {
        return BlendMode.HUE;
    }

    public static BlendMode D() {
        return BlendMode.SATURATION;
    }

    public static int a(BlendMode blendMode0) {
        return blendMode0.ordinal();
    }

    public static Bitmap b(ContentResolver contentResolver0, Uri uri0, Size size0) {
        return contentResolver0.loadThumbnail(uri0, size0, null);
    }

    public static BlendMode c() {
        return BlendMode.COLOR_DODGE;
    }

    public static Insets d(int v, int v1, int v2, int v3) {
        return Insets.of(v, v1, v2, v3);
    }

    public static RenderNode f() {
        return new RenderNode("AndroidEdgeEffectOverscrollEffect");
    }

    public static MediaSession g(Context context0, String s, Bundle bundle0) {
        return new MediaSession(context0, s, bundle0);
    }

    public static ContentCaptureSession j(Object object0) [...] // Inlined contents

    public static WebViewRenderProcess k(Object object0) {
        return (WebViewRenderProcess)object0;
    }

    public static void n(RenderNode renderNode0, int v, int v1) {
        renderNode0.setPosition(0, 0, v, v1);
    }

    public static void p(Window window0) {
        window0.setStatusBarContrastEnforced(false);
    }

    public static BlendMode t() {
        return BlendMode.COLOR_BURN;
    }

    public static BlendMode u() {
        return BlendMode.CLEAR;
    }

    public static BlendMode v() {
        return BlendMode.COLOR;
    }

    public static BlendMode w() {
        return BlendMode.SRC;
    }

    public static BlendMode x() {
        return BlendMode.HARD_LIGHT;
    }

    public static BlendMode y() {
        return BlendMode.SOFT_LIGHT;
    }

    public static BlendMode z() {
        return BlendMode.DIFFERENCE;
    }
}

