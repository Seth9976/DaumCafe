package com.kakao.adfit.f;

import Ab.r;
import android.app.ActivityManager.MemoryInfo;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.res.AssetManager;
import android.os.Looper;
import android.os.StatFs;
import android.util.DisplayMetrics;
import android.view.Display;
import com.kakao.adfit.i.d;
import com.kakao.adfit.i.e;
import com.kakao.adfit.i.g;
import com.kakao.adfit.i.k;
import com.kakao.adfit.i.p;
import com.kakao.adfit.i.q;
import com.kakao.adfit.n.b0;
import com.kakao.adfit.n.f;
import com.kakao.adfit.n.i;
import com.kakao.adfit.n.j;
import com.kakao.adfit.n.t;
import com.kakao.adfit.n.w;
import com.kakao.adfit.n.x;
import com.kakao.adfit.n.z;
import java.io.BufferedInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;
import kotlin.text.T;

public final class a implements c {
    public static final class com.kakao.adfit.f.a.a {
        private com.kakao.adfit.f.a.a() {
            super();
        }

        public com.kakao.adfit.f.a.a(s s0) {
            this();
        }
    }

    private final Context a;
    private Future b;
    public static final com.kakao.adfit.f.a.a c;
    private static final d d;

    static {
        a.c = new com.kakao.adfit.f.a.a(null);
        a.d = d.b.a();
    }

    public a(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.a = context0;
        ExecutorService executorService0 = Executors.newSingleThreadExecutor();
        Future future0 = executorService0.submit(new r(this, 11));
        A.checkNotNullExpressionValue(future0, "executorService.submit<M…y>> { loadContextData() }");
        this.b = future0;
        executorService0.shutdown();
    }

    private final com.kakao.adfit.i.a a() {
        return new com.kakao.adfit.i.a("com.kakao.adfit.ads", "AdFit Android (" + N.capitalize("kakao") + ')', "3.15.3", "1707985810", a.d);
    }

    private final g a(Context context0) {
        int v5;
        Boolean boolean2;
        Boolean boolean0;
        ActivityManager.MemoryInfo activityManager$MemoryInfo0 = i.c(context0);
        StatFs statFs0 = i.e(context0);
        Display display0 = j.a(context0);
        DisplayMetrics displayMetrics0 = new DisplayMetrics();
        display0.getMetrics(displayMetrics0);
        int v = j.a(display0);
        String s = g.B.b(v);
        Intent intent0 = i.b(context0);
        String s1 = i.a(context0);
        String s2 = i.d(context0);
        String s3 = i.g();
        String s4 = i.b();
        String s5 = i.d();
        String s6 = i.i();
        String s7 = i.h();
        try {
            Object object0 = ((Map)this.b.get()).get("emulator");
            if(!(object0 instanceof Boolean)) {
                object0 = null;
            }
            boolean0 = (Boolean)object0;
        }
        catch(Exception exception0) {
            f.b("Error getting emulator.", exception0);
            boolean0 = null;
        }
        List list0 = i.j();
        boolean z = t.c(context0);
        int v1 = t.b(context0);
        String s8 = g.B.a(v1);
        Long long0 = activityManager$MemoryInfo0 == null ? null : i.b(activityManager$MemoryInfo0);
        Long long1 = activityManager$MemoryInfo0 == null ? null : i.a(activityManager$MemoryInfo0);
        Boolean boolean1 = activityManager$MemoryInfo0 == null ? null : Boolean.valueOf(i.c(activityManager$MemoryInfo0));
        Long long2 = statFs0 == null ? null : i.b(statFs0);
        Long long3 = statFs0 == null ? null : i.a(statFs0);
        int v2 = displayMetrics0.widthPixels;
        int v3 = displayMetrics0.heightPixels;
        float f = displayMetrics0.density;
        int v4 = displayMetrics0.densityDpi;
        Float float0 = intent0 == null ? null : i.a(intent0);
        Float float1 = intent0 == null ? null : i.c(intent0);
        if(intent0 == null) {
            v5 = v3;
            boolean2 = null;
        }
        else {
            boolean2 = Boolean.valueOf(i.d(intent0));
            v5 = v3;
        }
        long v6 = i.a();
        return new g(s1, s2, s3, s4, s5, s6, s7, boolean0, list0, long0, long1, boolean1, long2, long3, v2, v5, f, v4, s, Boolean.valueOf(z), s8, float0, float1, boolean2, d.b.a(v6), i.l(), i.e());
    }

    private static final Map a(a a0) {
        A.checkNotNullParameter(a0, "this$0");
        return a0.e();
    }

    private final void a(h h0) {
        com.kakao.adfit.i.c c0 = h0.b();
        A.checkNotNull(c0);
        if(c0.a() == null) {
            c0.a(this.a());
            if(h0.d() == null) {
                com.kakao.adfit.i.a a0 = c0.a();
                A.checkNotNull(a0);
                String s = a0.a();
                if(s != null) {
                    h0.a(s);
                }
            }
        }
        if(h0.l() == null) {
            h0.a(this.c(this.a));
        }
        if(h0.e() == null) {
            Map map0 = h0.l();
            h0.b((map0 == null ? null : ((String)map0.get("service_id"))));
        }
        if(h0.o() == null) {
            h0.a(this.d());
        }
        if(h0.c() == null) {
            h0.a(this.b());
        }
        List list0 = h0.m();
        if(list0 != null) {
            long v = Looper.getMainLooper().getThread().getId();
            for(Object object0: list0) {
                Long long0 = ((p)object0).a();
                ((p)object0).b(Boolean.valueOf(long0 != null && ((long)long0) == v));
            }
        }
    }

    @Override  // com.kakao.adfit.f.c
    public h a(h h0, Object object0) {
        A.checkNotNullParameter(h0, "event");
        com.kakao.adfit.i.c c0 = h0.b();
        if(c0 == null) {
            c0 = new com.kakao.adfit.i.c(null, null, null, 7, null);
            h0.a(c0);
        }
        if(!(object0 instanceof com.kakao.adfit.h.a)) {
            this.a(h0);
        }
        if(c0.b() == null) {
            c0.a(this.a(this.a));
        }
        if(c0.c() == null) {
            c0.a(this.c());
        }
        return h0;
    }

    private final com.kakao.adfit.i.f b() {
        List list0;
        try {
            Object object0 = ((Map)this.b.get()).get("proguardUuids");
            if(!(object0 instanceof List)) {
                object0 = null;
            }
            list0 = (List)object0;
        }
        catch(Exception exception0) {
            f.b("Error getting proguardUuids.", exception0);
            list0 = null;
        }
        if(list0 != null && !list0.isEmpty() == 1) {
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
            for(Object object1: list0) {
                arrayList0.add(new e("proguard", ((String)object1)));
            }
            return new com.kakao.adfit.i.f(arrayList0);
        }
        return null;
    }

    private final List b(Context context0) {
        List list0;
        BufferedInputStream bufferedInputStream0;
        AssetManager assetManager0 = context0.getAssets();
        try {
            bufferedInputStream0 = new BufferedInputStream(assetManager0.open("kakao-adfit-matrix-debug-meta.properties"));
        }
        catch(FileNotFoundException unused_ex) {
            f.a("kakao-adfit-matrix-debug-meta.properties file was not found.");
            return null;
        }
        catch(IOException iOException0) {
            f.b("Error getting Proguard UUIDs.", iOException0);
            return null;
        }
        catch(RuntimeException runtimeException0) {
            f.b("kakao-adfit-matrix-debug-meta.properties file is malformed.", runtimeException0);
            return null;
        }
        try {
            Properties properties0 = new Properties();
            properties0.load(bufferedInputStream0);
            String s = properties0.getProperty("com.kakao.adfit.matrix.ProguardUuids");
            if(s != null) {
                A.checkNotNullExpressionValue(s, "property");
                if(s.length() > 0) {
                    A.checkNotNullExpressionValue(s, "property");
                    list0 = T.split$default(s, new String[]{"\\|"}, false, 0, 6, null);
                    goto label_10;
                }
            }
            goto label_12;
        }
        catch(Throwable throwable0) {
            goto label_15;
        }
        try {
        label_10:
            kotlin.io.c.closeFinally(bufferedInputStream0, null);
            return list0;
        }
        catch(FileNotFoundException unused_ex) {
            f.a("kakao-adfit-matrix-debug-meta.properties file was not found.");
            return null;
        }
        catch(IOException iOException0) {
            f.b("Error getting Proguard UUIDs.", iOException0);
            return null;
        }
        catch(RuntimeException runtimeException0) {
            f.b("kakao-adfit-matrix-debug-meta.properties file is malformed.", runtimeException0);
            return null;
        }
        try {
        label_12:
            f.a("com.kakao.adfit.matrix.ProguardUuids property was not found or it is invalid.");
            goto label_17;
        }
        catch(Throwable throwable0) {
            try {
            label_15:
                kotlin.io.c.closeFinally(bufferedInputStream0, throwable0);
                throw throwable0;
            label_17:
                kotlin.io.c.closeFinally(bufferedInputStream0, null);
                return null;
            }
            catch(FileNotFoundException unused_ex) {
            }
            catch(IOException iOException0) {
                f.b("Error getting Proguard UUIDs.", iOException0);
                return null;
            }
            catch(RuntimeException runtimeException0) {
                f.b("kakao-adfit-matrix-debug-meta.properties file is malformed.", runtimeException0);
                return null;
            }
        }
        f.a("kakao-adfit-matrix-debug-meta.properties file was not found.");
        return null;
    }

    private final k c() {
        String s2;
        String s = w.d();
        String s1 = w.a();
        try {
            Object object0 = ((Map)this.b.get()).get("kernelVersion");
            if(!(object0 instanceof String)) {
                object0 = null;
            }
            s2 = (String)object0;
        }
        catch(Exception exception0) {
            f.b("Error getting kernelVersion.", exception0);
            s2 = null;
        }
        try {
            Object object1 = ((Map)this.b.get()).get("rooted");
            if(!(object1 instanceof Boolean)) {
                object1 = null;
            }
            return new k("Android", s, s1, s2, ((Boolean)object1));
        }
        catch(Exception exception1) {
            f.b("Error getting rooted.", exception1);
            return new k("Android", s, s1, s2, null);
        }
    }

    private final Map c(Context context0) {
        String s4;
        String s3;
        String s = context0.getPackageName();
        A.checkNotNullExpressionValue(s, "packageName");
        PackageInfo packageInfo0 = x.a(context0, s, 0, 4, null);
        String s1 = x.a(context0);
        String s2 = "unknown";
        if(packageInfo0 == null) {
            s3 = "unknown";
        }
        else {
            s3 = x.c(packageInfo0);
            if(s3 == null) {
                s3 = "unknown";
            }
        }
        if(packageInfo0 == null) {
            s4 = "unknown";
        }
        else {
            s4 = x.b(packageInfo0);
            if(s4 == null) {
                s4 = "unknown";
            }
        }
        if(packageInfo0 != null) {
            String s5 = x.a(packageInfo0);
            if(s5 != null) {
                s2 = s5;
            }
        }
        Map map0 = new HashMap();
        ((HashMap)map0).put("service_id", s);
        ((HashMap)map0).put("service_app", s1 + ' ' + s3 + '_' + s4);
        ((HashMap)map0).put("service_target_sdk_version", s2);
        return map0;
    }

    private final q d() {
        try {
            Object object0 = ((Map)this.b.get()).get("androidId");
            if(!(object0 instanceof String)) {
                object0 = null;
            }
            String s = (String)object0;
            return s == null ? null : new q(s);
        }
        catch(Exception exception0) {
            f.b("Error getting androidId.", exception0);
            return null;
        }
    }

    private final Map e() {
        Map map0 = new HashMap();
        List list0 = this.b(this.a);
        if(list0 != null) {
            ((HashMap)map0).put("proguardUuids", list0);
        }
        ((HashMap)map0).put("rooted", Boolean.valueOf(z.c(this.a)));
        ((HashMap)map0).put("androidId", b0.a.c(this.a));
        ((HashMap)map0).put("kernelVersion", w.b());
        ((HashMap)map0).put("emulator", Boolean.valueOf(i.n()));
        return map0;
    }
}

