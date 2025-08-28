package androidx.compose.ui.graphics;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import androidx.compose.ui.graphics.colorspace.i;

public abstract class m {
    public static final A0 ActualImageBitmap-x__-hDU(int v, int v1, int v2, boolean z, i i0) {
        m.toBitmapConfig-1JJdX4A(v2);
        return new l(G.createBitmap-x__-hDU$ui_graphics_release(v, v1, v2, z, i0));
    }

    public static final Bitmap asAndroidBitmap(A0 a00) {
        if(!(a00 instanceof l)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
        }
        return ((l)a00).getBitmap$ui_graphics_release();
    }

    public static final A0 asImageBitmap(Bitmap bitmap0) {
        return new l(bitmap0);
    }

    public static final Bitmap.Config toBitmapConfig-1JJdX4A(int v) {
        B0 b00 = C0.Companion;
        if(C0.equals-impl0(v, b00.getArgb8888-_sVssgQ())) {
            return Bitmap.Config.ARGB_8888;
        }
        if(C0.equals-impl0(v, b00.getAlpha8-_sVssgQ())) {
            return Bitmap.Config.ALPHA_8;
        }
        if(C0.equals-impl0(v, b00.getRgb565-_sVssgQ())) {
            return Bitmap.Config.RGB_565;
        }
        if(C0.equals-impl0(v, b00.getF16-_sVssgQ())) {
            return Bitmap.Config.RGBA_F16;
        }
        return C0.equals-impl0(v, b00.getGpu-_sVssgQ()) ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }

    public static final int toImageConfig(Bitmap.Config bitmap$Config0) {
        if(bitmap$Config0 == Bitmap.Config.ALPHA_8) {
            return C0.Companion.getAlpha8-_sVssgQ();
        }
        if(bitmap$Config0 == Bitmap.Config.RGB_565) {
            return C0.Companion.getRgb565-_sVssgQ();
        }
        if(bitmap$Config0 == Bitmap.Config.ARGB_4444) {
            return C0.Companion.getArgb8888-_sVssgQ();
        }
        if(bitmap$Config0 == Bitmap.Config.RGBA_F16) {
            return C0.Companion.getF16-_sVssgQ();
        }
        return bitmap$Config0 == Bitmap.Config.HARDWARE ? C0.Companion.getGpu-_sVssgQ() : C0.Companion.getArgb8888-_sVssgQ();
    }
}

