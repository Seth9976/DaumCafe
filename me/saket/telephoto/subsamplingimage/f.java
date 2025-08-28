package me.saket.telephoto.subsamplingimage;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import androidx.compose.ui.graphics.B0;
import androidx.compose.ui.graphics.C0;
import kotlin.jvm.internal.A;

public abstract class f {
    public static final e ImageBitmapOptions(Bitmap bitmap0) {
        A.checkNotNullParameter(bitmap0, "from");
        Bitmap.Config bitmap$Config0 = bitmap0.getConfig();
        A.checkNotNullExpressionValue(bitmap$Config0, "getConfig(...)");
        if(bitmap$Config0 == Bitmap.Config.HARDWARE) {
            return new e(C0.Companion.getGpu-_sVssgQ(), null);
        }
        if(bitmap$Config0 == Bitmap.Config.RGBA_F16) {
            return new e(C0.Companion.getF16-_sVssgQ(), null);
        }
        if(bitmap$Config0 == Bitmap.Config.ARGB_8888) {
            return new e(C0.Companion.getArgb8888-_sVssgQ(), null);
        }
        if(bitmap$Config0 == Bitmap.Config.RGB_565) {
            return new e(C0.Companion.getRgb565-_sVssgQ(), null);
        }
        return bitmap$Config0 == Bitmap.Config.ALPHA_8 ? new e(C0.Companion.getAlpha8-_sVssgQ(), null) : new e(C0.Companion.getArgb8888-_sVssgQ(), null);
    }

    public static final Bitmap.Config toAndroidConfig-1JJdX4A(int v) {
        B0 b00 = C0.Companion;
        if(C0.equals-impl0(v, b00.getGpu-_sVssgQ())) {
            return Bitmap.Config.HARDWARE;
        }
        if(C0.equals-impl0(v, b00.getF16-_sVssgQ())) {
            return Bitmap.Config.RGBA_F16;
        }
        if(C0.equals-impl0(v, b00.getArgb8888-_sVssgQ())) {
            return Bitmap.Config.ARGB_8888;
        }
        if(C0.equals-impl0(v, b00.getRgb565-_sVssgQ())) {
            return Bitmap.Config.RGB_565;
        }
        return C0.equals-impl0(v, b00.getAlpha8-_sVssgQ()) ? Bitmap.Config.ALPHA_8 : Bitmap.Config.ARGB_8888;
    }
}

