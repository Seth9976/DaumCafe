package D0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import w0.q;
import x0.m;
import x0.n;
import x0.x;

public abstract class r {
    @Deprecated
    public static final String PARCEL_FONT_RESULTS = "font_results";

    public static Typeface buildTypeface(Context context0, CancellationSignal cancellationSignal0, p[] arr_p) {
        return n.createFromFontInfo(context0, cancellationSignal0, arr_p, 0);
    }

    public static o fetchFonts(Context context0, CancellationSignal cancellationSignal0, h h0) {
        return g.a(context0, cancellationSignal0, h0);
    }

    @Deprecated
    public static Typeface getFontSync(Context context0, h h0, q q0, Handler handler0, boolean z, int v, int v1) {
        m m0 = new m(q0);
        return r.requestFont(context0, h0, v1, z, v, q.getHandler(handler0), m0);
    }

    @Deprecated
    public static ProviderInfo getProvider(PackageManager packageManager0, h h0, Resources resources0) {
        return g.b(packageManager0, h0, resources0);
    }

    @Deprecated
    public static Map prepareFontData(Context context0, p[] arr_p, CancellationSignal cancellationSignal0) {
        return x.readFontInfoIntoByteBuffer(context0, arr_p, cancellationSignal0);
    }

    public static Typeface requestFont(Context context0, h h0, int v, boolean z, int v1, Handler handler0, D0.q q0) {
        Object object0;
        Future future0;
        c c0 = new c(q0, handler0);
        if(z) {
            String s = h0.f + "-" + v;
            Typeface typeface0 = (Typeface)D0.n.a.get(s);
            if(typeface0 != null) {
                handler0.post(new a(q0, typeface0));
                return typeface0;
            }
            if(v1 == -1) {
                D0.m m0 = D0.n.a(s, context0, h0, v);
                c0.d(m0);
                return m0.a;
            }
            i i0 = new i(s, context0, h0, v);
            try {
                future0 = D0.n.b.submit(i0);
            }
            catch(InterruptedException unused_ex) {
                goto label_21;
            }
            try {
                object0 = future0.get(((long)v1), TimeUnit.MILLISECONDS);
                goto label_19;
            }
            catch(ExecutionException executionException0) {
            }
            catch(InterruptedException interruptedException0) {
                throw interruptedException0;
            }
            catch(TimeoutException unused_ex) {
                goto label_21;
            }
            try {
                throw new RuntimeException(executionException0);
            label_19:
                c0.d(((D0.m)object0));
                return ((D0.m)object0).a;
            }
            catch(InterruptedException unused_ex) {
            label_21:
                b b0 = new b(((D0.q)c0.a), -3);
                ((Handler)c0.b).post(b0);
                return null;
            }
        }
        return D0.n.b(context0, h0, v, null, c0);
    }

    public static void requestFont(Context context0, h h0, D0.q q0, Handler handler0) {
        c c0 = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
        c0.a = q0;
        c0.b = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
        u u0 = new u(handler0);
        D0.n.b(context0.getApplicationContext(), h0, 0, u0, c0);
    }

    @Deprecated
    public static void resetCache() {
        D0.n.a.evictAll();
    }

    public static void resetTypefaceCache() {
        D0.n.a.evictAll();
    }
}

