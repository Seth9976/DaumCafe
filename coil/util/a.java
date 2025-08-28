package coil.util;

import android.content.Context;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

public abstract class a {
    public static final int getAllocationByteCountCompat(Bitmap bitmap0) {
        if(!bitmap0.isRecycled()) {
            try {
                return bitmap0.getAllocationByteCount();
            }
            catch(Exception unused_ex) {
                int v = bitmap0.getWidth();
                int v1 = bitmap0.getHeight();
                return a.getBytesPerPixel(bitmap0.getConfig()) * (v1 * v);
            }
        }
        throw new IllegalStateException(("Cannot obtain size for recycled bitmap: " + bitmap0 + " [" + bitmap0.getWidth() + " x " + bitmap0.getHeight() + "] + " + bitmap0.getConfig()).toString());
    }

    public static final int getBytesPerPixel(Bitmap.Config bitmap$Config0) {
        if(bitmap$Config0 == Bitmap.Config.ALPHA_8) {
            return 1;
        }
        if(bitmap$Config0 != Bitmap.Config.RGB_565 && bitmap$Config0 != Bitmap.Config.ARGB_4444) {
            return bitmap$Config0 == Bitmap.Config.RGBA_F16 ? 8 : 4;
        }
        return 2;
    }

    public static void getBytesPerPixel$annotations(Bitmap.Config bitmap$Config0) {
    }

    public static final Bitmap.Config getSafeConfig(Bitmap bitmap0) {
        Bitmap.Config bitmap$Config0 = bitmap0.getConfig();
        return bitmap$Config0 == null ? Bitmap.Config.ARGB_8888 : bitmap$Config0;
    }

    public static void getSafeConfig$annotations(Bitmap bitmap0) {
    }

    public static final boolean isHardware(Bitmap.Config bitmap$Config0) {
        return bitmap$Config0 == Bitmap.Config.HARDWARE;
    }

    public static final BitmapDrawable toDrawable(Bitmap bitmap0, Context context0) {
        return new BitmapDrawable(context0.getResources(), bitmap0);
    }

    // 去混淆评级： 低(20)
    public static final Bitmap.Config toSoftware(Bitmap.Config bitmap$Config0) {
        return bitmap$Config0 != null && !a.isHardware(bitmap$Config0) ? bitmap$Config0 : Bitmap.Config.ARGB_8888;
    }
}

