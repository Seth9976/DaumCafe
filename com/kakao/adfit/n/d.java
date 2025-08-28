package com.kakao.adfit.n;

import V6.l;
import android.content.Context;
import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import android.os.SystemClock;

public abstract class d {
    static abstract class a {
    }

    static class b extends e {
        private final long c;

        private b(String s, boolean z) {
            this(s, z, System.currentTimeMillis());
        }

        private b(String s, boolean z, long v) {
            super(s, z);
            this.c = v;
        }

        public b(String s, boolean z, long v, a d$a0) {
            this(s, z, v);
        }

        public b(String s, boolean z, a d$a0) {
            this(s, z);
        }

        public long c() {
            return this.c;
        }
    }

    private static volatile b a;
    private static volatile long b;

    private static b a(Context context0) {
        try {
            n4.a a0 = n4.b.getAdvertisingIdInfo(context0);
            b d$b0 = new b(a0.getId(), a0.isLimitAdTrackingEnabled(), null);
            f.c(("Get Advertising Id from Google Play services. [id = " + d$b0.a() + "] [isLimitAdTrackingEnabled = " + d$b0.b() + "]"));
            return d$b0;
        }
        catch(ClassNotFoundException unused_ex) {
            f.b("Failed to get Advertising Id from Google Play services. [error = Could not find API class]");
            return null;
        }
        catch(Exception exception0) {
            f.b(("Failed to get Advertising Id from Google Play services: [error = " + exception0.getMessage() + "]"));
            return null;
        }
    }

    private static void a(Context context0, b d$b0) {
        SharedPreferences.Editor sharedPreferences$Editor0 = b0.a(context0).edit();
        sharedPreferences$Editor0.putString("adfit_adid", d$b0.a());
        sharedPreferences$Editor0.putBoolean("adfit_limited", d$b0.b());
        sharedPreferences$Editor0.putLong("adfit_cached_time", d$b0.c());
        sharedPreferences$Editor0.apply();
    }

    public static e b(Context context0) {
        b d$b0 = d.a;
        if(d$b0 == null) {
            d$b0 = d.e(context0);
            if(d$b0 != null) {
                d.a = d$b0;
            }
        }
        if(d$b0 != null) {
            long v = d$b0.c();
            long v1 = System.currentTimeMillis();
            if(v <= v1 && v1 < v + 60000L) {
                return d$b0;
            }
        }
        d.f(context0);
        e e0 = d.a;
        return e0 == null ? new e("", true) : e0;
    }

    public static void c(Context context0) {
        if(d.a == null) {
            d.f(context0);
        }
    }

    private static void d(Context context0) {
        if(d.a == null) {
            d.a = d.e(context0);
        }
        b d$b0 = d.a(context0);
        if(d$b0 == null) {
            d$b0 = new b("", true, null);
        }
        d.a = d$b0;
        d.a(context0, d$b0);
    }

    private static b e(Context context0) {
        SharedPreferences sharedPreferences0 = b0.a(context0);
        return !sharedPreferences0.contains("adfit_adid") || !sharedPreferences0.contains("adfit_limited") ? null : new b(sharedPreferences0.getString("adfit_adid", ""), sharedPreferences0.getBoolean("adfit_limited", true), sharedPreferences0.getLong("adfit_cached_time", 0L), null);
    }

    private static void f(Context context0) {
        long v = SystemClock.elapsedRealtime();
        if(d.b > v) {
            return;
        }
        d.b = v + 10000L;
        new Thread(new l(context0, 3)).start();
    }

    public static void g(Context context0) {
        d.d(context0);
    }
}

