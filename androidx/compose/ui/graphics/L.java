package androidx.compose.ui.graphics;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import androidx.compose.ui.graphics.colorspace.i;

public final class l implements A0 {
    public final Bitmap a;

    public l(Bitmap bitmap0) {
        super();
        this.a = bitmap0;
    }

    public final Bitmap getBitmap$ui_graphics_release() {
        return this.a;
    }

    @Override  // androidx.compose.ui.graphics.A0
    public i getColorSpace() {
        return G.composeColorSpace$ui_graphics_release(this.a);
    }

    @Override  // androidx.compose.ui.graphics.A0
    public int getConfig-_sVssgQ() {
        return m.toImageConfig(this.a.getConfig());
    }

    @Override  // androidx.compose.ui.graphics.A0
    public boolean getHasAlpha() {
        return this.a.hasAlpha();
    }

    @Override  // androidx.compose.ui.graphics.A0
    public int getHeight() {
        return this.a.getHeight();
    }

    @Override  // androidx.compose.ui.graphics.A0
    public int getWidth() {
        return this.a.getWidth();
    }

    @Override  // androidx.compose.ui.graphics.A0
    public void prepareToDraw() {
        this.a.prepareToDraw();
    }

    @Override  // androidx.compose.ui.graphics.A0
    public void readPixels(int[] arr_v, int v, int v1, int v2, int v3, int v4, int v5) {
        Bitmap bitmap0 = m.asAndroidBitmap(this);
        boolean z = false;
        if(bitmap0.getConfig() == Bitmap.Config.HARDWARE) {
            bitmap0 = bitmap0.copy(Bitmap.Config.ARGB_8888, false);
            z = true;
        }
        bitmap0.getPixels(arr_v, v4, v5, v, v1, v2, v3);
        if(z) {
            bitmap0.recycle();
        }
    }
}

