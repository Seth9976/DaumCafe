package coil.util;

import I1.w;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.net.Uri;
import android.os.Looper;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;
import coil.decode.DataSource;
import coil.decode.i;
import coil.disk.b;
import coil.disk.m;
import coil.intercept.RealInterceptorChain;
import coil.intercept.c;
import coil.memory.MemoryCache.Key;
import coil.request.ViewTargetRequestManager;
import coil.request.t;
import coil.request.y;
import coil.size.Scale;
import coil.size.e;
import e2.a;
import i2.f;
import i2.g;
import i2.j;
import java.io.Closeable;
import java.io.File;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.text.M;
import kotlin.text.T;
import kotlinx.coroutines.b0;
import okhttp3.D0;
import okhttp3.H0;
import okhttp3.X;
import okhttp3.Z;
import u0.h;

public abstract class q {
    public static final String ASSET_FILE_PATH_ROOT = "android_asset";
    public static final String MIME_TYPE_HEIC = "image/heic";
    public static final String MIME_TYPE_HEIF = "image/heif";
    public static final String MIME_TYPE_JPEG = "image/jpeg";
    public static final String MIME_TYPE_WEBP = "image/webp";
    public static final Bitmap.Config[] a;
    public static final Bitmap.Config b;
    public static final Z c;

    static {
        q.a = new Bitmap.Config[]{Bitmap.Config.ARGB_8888, Bitmap.Config.RGBA_F16};
        q.b = Bitmap.Config.HARDWARE;
        q.c = new X().build();
    }

    public static final void abortQuietly(b b0) {
        try {
            ((m)b0).abort();
        }
        catch(Exception unused_ex) {
        }
    }

    public static final coil.b addFirst(coil.b b0, i i0) {
        if(i0 != null) {
            b0.getDecoderFactories$coil_base_release().add(0, i0);
        }
        return b0;
    }

    public static final coil.b addFirst(coil.b b0, Pair pair0) {
        if(pair0 != null) {
            b0.getFetcherFactories$coil_base_release().add(0, pair0);
        }
        return b0;
    }

    public static final X addUnsafeNonAscii(X x0, String s) {
        int v = T.indexOf$default(s, ':', 0, false, 6, null);
        if(v == -1) {
            throw new IllegalArgumentException(("Unexpected header: " + s).toString());
        }
        String s1 = s.substring(0, v);
        A.checkNotNullExpressionValue(s1, "this as java.lang.String…ing(startIndex, endIndex)");
        String s2 = T.trim(s1).toString();
        String s3 = s.substring(v + 1);
        A.checkNotNullExpressionValue(s3, "this as java.lang.String).substring(startIndex)");
        x0.addUnsafeNonAscii(s2, s3);
        return x0;
    }

    public static final int calculateMemoryCacheSize(Context context0, double f) {
        try {
            Object object0 = h.getSystemService(context0, ActivityManager.class);
            A.checkNotNull(object0);
            return (context0.getApplicationInfo().flags & 0x100000) == 0 ? ((int)(f * ((double)((ActivityManager)object0).getMemoryClass()) * 1048576.0)) : ((int)(f * ((double)((ActivityManager)object0).getLargeMemoryClass()) * 1048576.0));
        }
        catch(Exception unused_ex) {
            return (int)(f * 268435456.0);
        }
    }

    public static final void closeQuietly(Closeable closeable0) {
        try {
            closeable0.close();
        }
        catch(RuntimeException runtimeException0) {
            throw runtimeException0;
        }
        catch(Exception unused_ex) {
        }
    }

    public static final double defaultMemoryCacheSizePercent(Context context0) {
        try {
            Object object0 = h.getSystemService(context0, ActivityManager.class);
            A.checkNotNull(object0);
            if(((ActivityManager)object0).isLowRamDevice()) {
                return 0.15;
            }
        }
        catch(Exception unused_ex) {
        }
        return 0.2;
    }

    public static final f get(g g0, MemoryCache.Key memoryCache$Key0) {
        return memoryCache$Key0 == null ? null : ((j)g0).get(memoryCache$Key0);
    }

    public static final Object getCompletedOrNull(b0 b00) {
        try {
            return b00.getCompleted();
        }
        catch(Throwable unused_ex) {
            return null;
        }
    }

    public static final Bitmap.Config getDEFAULT_BITMAP_CONFIG() {
        return q.b;
    }

    public static final Z getEMPTY_HEADERS() {
        return q.c;
    }

    public static final String getEmoji(DataSource dataSource0) {
        switch(p.$EnumSwitchMapping$0[dataSource0.ordinal()]) {
            case 1: 
            case 2: {
                return "\uD83E\uDDE0";
            }
            case 3: {
                return "\uD83D\uDCBE";
            }
            case 4: {
                return "☁️ ";
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    // 去混淆评级： 低(20)
    public static final coil.h getEventListener(c c0) {
        return c0 instanceof RealInterceptorChain ? ((RealInterceptorChain)c0).getEventListener() : coil.h.NONE;
    }

    public static final String getFirstPathSegment(Uri uri0) {
        return (String)s0.firstOrNull(uri0.getPathSegments());
    }

    public static final int getHeight(Drawable drawable0) {
        BitmapDrawable bitmapDrawable0 = drawable0 instanceof BitmapDrawable ? ((BitmapDrawable)drawable0) : null;
        if(bitmapDrawable0 != null) {
            Bitmap bitmap0 = bitmapDrawable0.getBitmap();
            return bitmap0 == null ? drawable0.getIntrinsicHeight() : bitmap0.getHeight();
        }
        return drawable0.getIntrinsicHeight();
    }

    public static final int getIdentityHashCode(Object object0) {
        return System.identityHashCode(object0);
    }

    public static final String getMimeTypeFromUrl(MimeTypeMap mimeTypeMap0, String s) {
        return s == null || T.isBlank(s) ? null : mimeTypeMap0.getMimeTypeFromExtension(T.substringAfterLast(T.substringAfterLast$default(T.substringBeforeLast$default(T.substringBeforeLast$default(s, '#', null, 2, null), '?', null, 2, null), '/', null, 2, null), '.', ""));
    }

    public static final ColorSpace getNULL_COLOR_SPACE() [...] // Inlined contents

    public static final int getNightMode(Configuration configuration0) {
        return configuration0.uiMode & 0x30;
    }

    public static final ViewTargetRequestManager getRequestManager(View view0) {
        Object object0 = view0.getTag(a.coil_request_manager);
        ViewTargetRequestManager viewTargetRequestManager0 = null;
        ViewTargetRequestManager viewTargetRequestManager1 = object0 instanceof ViewTargetRequestManager ? ((ViewTargetRequestManager)object0) : null;
        if(viewTargetRequestManager1 == null) {
            __monitor_enter(view0);
            try {
                Object object1 = view0.getTag(a.coil_request_manager);
                if(object1 instanceof ViewTargetRequestManager) {
                    viewTargetRequestManager0 = (ViewTargetRequestManager)object1;
                }
                if(viewTargetRequestManager0 == null) {
                    viewTargetRequestManager1 = new ViewTargetRequestManager(view0);
                    view0.addOnAttachStateChangeListener(viewTargetRequestManager1);
                    view0.setTag(a.coil_request_manager, viewTargetRequestManager1);
                }
                else {
                    viewTargetRequestManager1 = viewTargetRequestManager0;
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(view0);
                throw throwable0;
            }
            __monitor_exit(view0);
            return viewTargetRequestManager1;
        }
        return viewTargetRequestManager1;
    }

    public static final File getSafeCacheDir(Context context0) {
        File file0 = context0.getCacheDir();
        if(file0 == null) {
            throw new IllegalStateException("cacheDir == null");
        }
        file0.mkdirs();
        return file0;
    }

    public static final Scale getScale(ImageView imageView0) {
        ImageView.ScaleType imageView$ScaleType0 = imageView0.getScaleType();
        int v = imageView$ScaleType0 == null ? -1 : p.$EnumSwitchMapping$1[imageView$ScaleType0.ordinal()];
        return v == 1 || v == 2 || v == 3 || v == 4 ? Scale.FIT : Scale.FILL;
    }

    public static final Bitmap.Config[] getVALID_TRANSFORMATION_CONFIGS() {
        return q.a;
    }

    public static final int getWidth(Drawable drawable0) {
        BitmapDrawable bitmapDrawable0 = drawable0 instanceof BitmapDrawable ? ((BitmapDrawable)drawable0) : null;
        if(bitmapDrawable0 != null) {
            Bitmap bitmap0 = bitmapDrawable0.getBitmap();
            return bitmap0 == null ? drawable0.getIntrinsicWidth() : bitmap0.getWidth();
        }
        return drawable0.getIntrinsicWidth();
    }

    // 去混淆评级： 低(20)
    public static final int heightPx(coil.size.j j0, Scale scale0, U7.a a0) {
        return coil.size.b.isOriginal(j0) ? ((Number)a0.invoke()).intValue() : q.toPx(j0.getHeight(), scale0);
    }

    // 去混淆评级： 低(20)
    public static final boolean isAssetUri(Uri uri0) {
        return A.areEqual(uri0.getScheme(), "file") && A.areEqual(q.getFirstPathSegment(uri0), "android_asset");
    }

    public static final boolean isMainThread() {
        return A.areEqual(Looper.myLooper(), Looper.getMainLooper());
    }

    public static final boolean isMinOrMax(int v) {
        return v == 0x80000000 || v == 0x7FFFFFFF;
    }

    // 去混淆评级： 低(20)
    public static final boolean isPlaceholderCached(c c0) {
        return c0 instanceof RealInterceptorChain && ((RealInterceptorChain)c0).isPlaceholderCached();
    }

    // 去混淆评级： 低(20)
    public static final boolean isVector(Drawable drawable0) {
        return drawable0 instanceof VectorDrawable || drawable0 instanceof w;
    }

    public static final t orEmpty(t t0) {
        return t0 == null ? t.EMPTY : t0;
    }

    public static final y orEmpty(y y0) {
        return y0 == null ? y.EMPTY : y0;
    }

    public static final Z orEmpty(Z z0) {
        return z0 == null ? q.c : z0;
    }

    public static final H0 requireBody(D0 d00) {
        H0 h00 = d00.body();
        if(h00 == null) {
            throw new IllegalStateException("response body == null");
        }
        return h00;
    }

    public static final int toNonNegativeInt(String s, int v) {
        Long long0 = M.toLongOrNull(s);
        if(long0 != null) {
            long v1 = (long)long0;
            if(v1 > 0x7FFFFFFFL) {
                return 0x7FFFFFFF;
            }
            return v1 >= 0L ? ((int)v1) : 0;
        }
        return v;
    }

    public static final int toPx(e e0, Scale scale0) {
        if(e0 instanceof coil.size.c) {
            return ((coil.size.c)e0).px;
        }
        switch(p.$EnumSwitchMapping$2[scale0.ordinal()]) {
            case 1: {
                return 0x80000000;
            }
            case 2: {
                return 0x7FFFFFFF;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final Void unsupported() {
        throw new IllegalStateException("Unsupported");
    }

    // 去混淆评级： 低(20)
    public static final int widthPx(coil.size.j j0, Scale scale0, U7.a a0) {
        return coil.size.b.isOriginal(j0) ? ((Number)a0.invoke()).intValue() : q.toPx(j0.getWidth(), scale0);
    }
}

