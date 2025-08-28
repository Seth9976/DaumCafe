package coil.request;

import android.graphics.Bitmap.Config;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.lifecycle.y;
import coil.i;
import coil.size.Scale;
import coil.size.j;
import coil.util.a;
import coil.util.k;
import coil.util.o;
import coil.util.q;
import coil.util.t;
import coil.util.w;
import coil.util.z;
import j2.b;
import j2.c;
import j2.d;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;

public final class v {
    public final i a;
    public final z b;
    public final t c;

    public v(i i0, z z0, w w0) {
        super();
        this.a = i0;
        this.b = z0;
        this.c = k.HardwareBitmapService(w0);
    }

    // 去混淆评级： 低(20)
    public final boolean allowHardwareWorkerThread(p p0) {
        return !a.isHardware(p0.getConfig()) || this.c.allowHardwareWorkerThread();
    }

    public final e errorResult(l l0, Throwable throwable0) {
        if(throwable0 instanceof NullRequestDataException) {
            Drawable drawable0 = l0.getFallback();
            return drawable0 == null ? new e(l0.getError(), l0, throwable0) : new e(drawable0, l0, throwable0);
        }
        return new e(l0.getError(), l0, throwable0);
    }

    public final boolean isConfigValidForHardware(l l0, Bitmap.Config bitmap$Config0) {
        if(!a.isHardware(bitmap$Config0)) {
            return true;
        }
        if(!l0.getAllowHardware()) {
            return false;
        }
        c c0 = l0.getTarget();
        if(c0 instanceof d) {
            View view0 = ((b)(((d)c0))).getView();
            return !view0.isAttachedToWindow() || view0.isHardwareAccelerated();
        }
        return true;
    }

    // 去混淆评级： 低(27)
    public final p options(l l0, j j0) {
        Bitmap.Config bitmap$Config0 = !l0.getTransformations().isEmpty() && !b0.contains(q.getVALID_TRANSFORMATION_CONFIGS(), l0.getBitmapConfig()) || a.isHardware(l0.getBitmapConfig()) && (!this.isConfigValidForHardware(l0, l0.getBitmapConfig()) || !this.c.allowHardwareMainThread(j0)) ? Bitmap.Config.ARGB_8888 : l0.getBitmapConfig();
        CachePolicy cachePolicy0 = this.b.isOnline() ? l0.getNetworkCachePolicy() : CachePolicy.DISABLED;
        Scale scale0 = A.areEqual(j0.getWidth(), coil.size.d.INSTANCE) || A.areEqual(j0.getHeight(), coil.size.d.INSTANCE) ? Scale.FIT : l0.getScale();
        return !l0.getAllowRgb565() || !l0.getTransformations().isEmpty() || bitmap$Config0 == Bitmap.Config.ALPHA_8 ? new p(l0.getContext(), bitmap$Config0, l0.getColorSpace(), j0, scale0, o.getAllowInexactSize(l0), false, l0.getPremultipliedAlpha(), l0.getDiskCacheKey(), l0.getHeaders(), l0.getTags(), l0.getParameters(), l0.getMemoryCachePolicy(), l0.getDiskCachePolicy(), cachePolicy0) : new p(l0.getContext(), bitmap$Config0, l0.getColorSpace(), j0, scale0, o.getAllowInexactSize(l0), true, l0.getPremultipliedAlpha(), l0.getDiskCacheKey(), l0.getHeaders(), l0.getTags(), l0.getParameters(), l0.getMemoryCachePolicy(), l0.getDiskCachePolicy(), cachePolicy0);
    }

    public final u requestDelegate(l l0, N0 n00) {
        y y0 = l0.getLifecycle();
        c c0 = l0.getTarget();
        return c0 instanceof d ? new coil.request.A(this.a, l0, ((d)c0), y0, n00) : new coil.request.a(y0, n00);
    }
}

