package W2;

import android.annotation.TargetApi;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Queue;

public abstract class t {
    public static final char[] a;
    public static final char[] b;
    public static volatile Handler c;

    static {
        t.a = "0123456789abcdef".toCharArray();
        t.b = new char[0x40];
    }

    public static Handler a() {
        if(t.c == null) {
            Class class0 = t.class;
            __monitor_enter(class0);
            try {
                if(t.c == null) {
                    t.c = new Handler(Looper.getMainLooper());
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(class0);
                throw throwable0;
            }
            __monitor_exit(class0);
        }
        return t.c;
    }

    public static void assertBackgroundThread() {
        if(!t.isOnBackgroundThread()) {
            throw new IllegalArgumentException("You must call this method on a background thread");
        }
    }

    public static void assertMainThread() {
        if(!t.isOnMainThread()) {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
    }

    public static boolean bothModelsNullEquivalentOrEquals(Object object0, Object object1) {
        return object0 == null ? object1 == null : object0.equals(object1);
    }

    public static boolean bothNullOrEqual(Object object0, Object object1) {
        return object0 == null ? object1 == null : object0.equals(object1);
    }

    public static Queue createQueue(int v) {
        return new ArrayDeque(v);
    }

    public static int getBitmapByteSize(int v, int v1, Bitmap.Config bitmap$Config0) {
        return t.getBytesPerPixel(bitmap$Config0) * (v * v1);
    }

    @TargetApi(19)
    public static int getBitmapByteSize(Bitmap bitmap0) {
        if(!bitmap0.isRecycled()) {
            try {
                return bitmap0.getAllocationByteCount();
            }
            catch(NullPointerException unused_ex) {
                int v = bitmap0.getHeight();
                return bitmap0.getRowBytes() * v;
            }
        }
        throw new IllegalStateException("Cannot obtain size for recycled Bitmap: " + bitmap0 + "[" + bitmap0.getWidth() + "x" + bitmap0.getHeight() + "] " + bitmap0.getConfig());
    }

    public static int getBytesPerPixel(Bitmap.Config bitmap$Config0) {
        if(bitmap$Config0 == null) {
            bitmap$Config0 = Bitmap.Config.ARGB_8888;
        }
        int v = s.a[bitmap$Config0.ordinal()];
        return v == 1 || v == 2 || v == 3 || v != 4 ? 1 : 8;
    }

    @Deprecated
    public static int getSize(Bitmap bitmap0) {
        return t.getBitmapByteSize(bitmap0);
    }

    public static List getSnapshot(Collection collection0) {
        List list0 = new ArrayList(collection0.size());
        for(Object object0: collection0) {
            if(object0 != null) {
                ((ArrayList)list0).add(object0);
            }
        }
        return list0;
    }

    public static int hashCode(float f) {
        return t.hashCode(f, 17);
    }

    public static int hashCode(float f, int v) {
        return v * 0x1F + Float.floatToIntBits(f);
    }

    public static int hashCode(int v) {
        return v + 0x20F;
    }

    public static int hashCode(int v, int v1) [...] // Inlined contents

    public static int hashCode(Object object0, int v) {
        return object0 == null ? v * 0x1F : v * 0x1F + object0.hashCode();
    }

    public static int hashCode(boolean z) {
        return t.hashCode(z, 17);
    }

    public static int hashCode(boolean z, int v) {
        return v * 0x1F + ((int)z);
    }

    public static boolean isOnBackgroundThread() {
        return !t.isOnMainThread();
    }

    public static boolean isOnMainThread() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static boolean isValidDimension(int v) {
        return v > 0 || v == 0x80000000;
    }

    // 去混淆评级： 低(20)
    public static boolean isValidDimensions(int v, int v1) {
        return t.isValidDimension(v) && t.isValidDimension(v1);
    }

    public static void postOnUiThread(Runnable runnable0) {
        t.a().post(runnable0);
    }

    public static void removeCallbacksOnUiThread(Runnable runnable0) {
        t.a().removeCallbacks(runnable0);
    }

    public static String sha256BytesToHex(byte[] arr_b) {
        char[] arr_c = t.b;
        __monitor_enter(arr_c);
        try {
            for(int v = 0; v < arr_b.length; ++v) {
                int v1 = arr_b[v];
                arr_c[v * 2] = t.a[(v1 & 0xFF) >>> 4];
                arr_c[v * 2 + 1] = t.a[v1 & 15];
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(arr_c);
            throw throwable0;
        }
        __monitor_exit(arr_c);
        return new String(arr_c);
    }
}

