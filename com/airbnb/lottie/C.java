package com.airbnb.lottie;

import Qa.a;
import android.content.Context;
import u2.b;
import u2.d;
import u2.e;
import u2.f;
import u2.h;

public abstract class c {
    public static boolean DBG = false;
    public static final String TAG = "LOTTIE";
    public static boolean a = false;
    public static boolean b = true;
    public static boolean c = true;
    public static AsyncUpdates d;
    public static e e;
    public static d f;
    public static volatile h g;
    public static volatile f h;
    public static ThreadLocal i;

    static {
        c.d = AsyncUpdates.AUTOMATIC;
    }

    public static void beginSection(String s) {
        if(!c.a) {
            return;
        }
        w2.f f0 = (w2.f)c.i.get();
        if(f0 == null) {
            f0 = new w2.f();
            c.i.set(f0);
        }
        f0.beginSection(s);
    }

    public static float endSection(String s) {
        if(!c.a) {
            return 0.0f;
        }
        w2.f f0 = (w2.f)c.i.get();
        if(f0 == null) {
            f0 = new w2.f();
            c.i.set(f0);
        }
        return f0.endSection(s);
    }

    public static AsyncUpdates getDefaultAsyncUpdates() {
        return c.d;
    }

    public static boolean getDisablePathInterpolatorCache() {
        return c.c;
    }

    public static boolean isTraceEnabled() {
        return c.a;
    }

    public static f networkCache(Context context0) {
        if(!c.b) {
            return null;
        }
        Context context1 = context0.getApplicationContext();
        f f0 = c.h;
        if(f0 == null) {
            Class class0 = f.class;
            __monitor_enter(class0);
            try {
                f0 = c.h;
                if(f0 == null) {
                    d d0 = c.f;
                    if(d0 == null) {
                        d0 = new a(context1);
                    }
                    f0 = new f(d0);
                    c.h = f0;
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(class0);
                throw throwable0;
            }
            __monitor_exit(class0);
        }
        return f0;
    }

    public static h networkFetcher(Context context0) {
        h h0 = c.g;
        if(h0 == null) {
            Class class0 = h.class;
            __monitor_enter(class0);
            try {
                h0 = c.g;
                if(h0 == null) {
                    f f0 = c.networkCache(context0);
                    e e0 = c.e;
                    if(e0 == null) {
                        e0 = new b();
                    }
                    h0 = new h(f0, e0);
                    c.g = h0;
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(class0);
                throw throwable0;
            }
            __monitor_exit(class0);
        }
        return h0;
    }

    public static void setCacheProvider(d d0) {
        if(c.f == null && d0 == null || c.f != null && c.f.equals(d0)) {
            return;
        }
        c.f = d0;
        c.h = null;
    }

    public static void setDefaultAsyncUpdates(AsyncUpdates asyncUpdates0) {
        c.d = asyncUpdates0;
    }

    public static void setDisablePathInterpolatorCache(boolean z) {
        c.c = z;
    }

    public static void setFetcher(e e0) {
        if(c.e == null && e0 == null || c.e != null && c.e.equals(e0)) {
            return;
        }
        c.e = e0;
        c.g = null;
    }

    public static void setNetworkCacheEnabled(boolean z) {
        c.b = z;
    }

    public static void setTraceEnabled(boolean z) {
        if(c.a == z) {
            return;
        }
        c.a = z;
        if(z && c.i == null) {
            c.i = new ThreadLocal();
        }
    }
}

