package com.google.firebase.messaging;

import A5.i;
import Bd.g;
import D0.c;
import G5.t;
import N4.j;
import N4.k;
import N4.m;
import V0.G;
import Z5.d;
import android.annotation.SuppressLint;
import android.app.Application;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences.Editor;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import c3.h;
import com.kakao.adfit.n.A;
import d6.f;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import k6.E;
import k6.F;
import k6.H;
import k6.K;
import k6.p;
import k6.q;
import k6.r;
import k6.s;
import k6.u;
import k6.w;
import k6.x;
import z4.b;

public class FirebaseMessaging {
    @Deprecated
    public static final String INSTANCE_ID_SCOPE = "FCM";
    public final i a;
    public final Context b;
    public final u c;
    public final c d;
    public final G e;
    public final ScheduledThreadPoolExecutor f;
    public final ExecutorService g;
    public final ThreadPoolExecutor h;
    public final j i;
    public final x j;
    public boolean k;
    public static final long l;
    public static F m;
    public static h n;
    public static ScheduledThreadPoolExecutor o;

    static {
        FirebaseMessaging.l = TimeUnit.HOURS.toSeconds(8L);
    }

    public FirebaseMessaging(i i0, c6.c c0, c6.c c1, f f0, h h0, d d0) {
        x x0 = new x(i0.getApplicationContext());
        u u0 = new u(i0, x0, c0, c1, f0);
        ExecutorService executorService0 = Executors.newSingleThreadExecutor(new b("Firebase-Messaging-Task"));
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor0 = new ScheduledThreadPoolExecutor(1, new b("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor0 = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b("Firebase-Messaging-File-Io"));
        super();
        this.k = false;
        FirebaseMessaging.n = h0;
        this.a = i0;
        this.e = new G(this, d0);
        Context context0 = i0.getApplicationContext();
        this.b = context0;
        p p0 = new p();
        this.j = x0;
        this.g = executorService0;
        this.c = u0;
        c c2 = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
        c2.b = new androidx.collection.f();
        c2.a = executorService0;
        this.d = c2;
        this.f = scheduledThreadPoolExecutor0;
        this.h = threadPoolExecutor0;
        Context context1 = i0.getApplicationContext();
        if(context1 instanceof Application) {
            ((Application)context1).registerActivityLifecycleCallbacks(p0);
        }
        else {
            Log.w("FirebaseMessaging", "Context " + context1 + " was not an application, can\'t register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        scheduledThreadPoolExecutor0.execute(new q(this, 0));
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor1 = new ScheduledThreadPoolExecutor(1, new b("Firebase-Messaging-Topics-Io"));
        j j0 = m.call(scheduledThreadPoolExecutor1, new K(context0, scheduledThreadPoolExecutor1, this, x0, u0));
        this.i = j0;
        j0.addOnSuccessListener(scheduledThreadPoolExecutor0, new g(this, 25));
        scheduledThreadPoolExecutor0.execute(new q(this, 1));
    }

    public final String a() {
        j j0;
        E e0 = this.e();
        if(!this.h(e0)) {
            return e0.a;
        }
        String s = x.b(this.a);
        c c0 = this.d;
        __monitor_enter(c0);
        try {
            j0 = (j)((androidx.collection.f)c0.b).get(s);
            if(j0 == null) {
                if(Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + s);
                }
                String s1 = x.b(this.c.a);
                Bundle bundle0 = new Bundle();
                j j1 = this.c.c(s1, "*", bundle0);
                j j2 = this.c.a(j1);
                s s2 = new s(this, 0, s, e0);
                j0 = j2.onSuccessTask(this.h, s2).continueWithTask(((ExecutorService)c0.a), new t(2, c0, s));
                ((androidx.collection.f)c0.b).put(s, j0);
            }
            else if(Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + s);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(c0);
            throw throwable0;
        }
        __monitor_exit(c0);
        try {
            return (String)m.await(j0);
        }
        catch(ExecutionException | InterruptedException executionException0) {
            throw new IOException(executionException0);
        }
    }

    public static void b(Runnable runnable0, long v) {
        Class class0 = FirebaseMessaging.class;
        __monitor_enter(class0);
        try {
            if(FirebaseMessaging.o == null) {
                FirebaseMessaging.o = new ScheduledThreadPoolExecutor(1, new b("TAG"));
            }
            FirebaseMessaging.o.schedule(runnable0, v, TimeUnit.SECONDS);
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
    }

    public static F c(Context context0) {
        Class class0 = FirebaseMessaging.class;
        __monitor_enter(class0);
        try {
            if(FirebaseMessaging.m == null) {
                FirebaseMessaging.m = new F(context0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
        return FirebaseMessaging.m;
    }

    // 去混淆评级： 低(20)
    public final String d() {
        return "[DEFAULT]".equals(this.a.getName()) ? "" : this.a.getPersistenceKey();
    }

    public j deleteToken() {
        if(this.e() == null) {
            return m.forResult(null);
        }
        k k0 = new k();
        Executors.newSingleThreadExecutor(new b("Firebase-Messaging-Network-Io")).execute(new r(this, k0, 1));
        return k0.getTask();
    }

    public boolean deliveryMetricsExportToBigQueryEnabled() {
        return w.a();
    }

    public final E e() {
        return FirebaseMessaging.c(this.b).getToken(this.d(), x.b(this.a));
    }

    public final void f() {
        if(this.h(this.e())) {
            __monitor_enter(this);
            try {
                if(!this.k) {
                    this.g(0L);
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
            __monitor_exit(this);
        }
    }

    public final void g(long v) {
        __monitor_enter(this);
        try {
            FirebaseMessaging.b(new H(this, Math.min(Math.max(30L, 2L * v), FirebaseMessaging.l)), v);
            this.k = true;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public static FirebaseMessaging getInstance() {
        FirebaseMessaging firebaseMessaging0;
        Class class0 = FirebaseMessaging.class;
        __monitor_enter(class0);
        try {
            firebaseMessaging0 = FirebaseMessaging.getInstance(i.getInstance());
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
        return firebaseMessaging0;
    }

    @Keep
    public static FirebaseMessaging getInstance(i i0) {
        FirebaseMessaging firebaseMessaging0;
        Class class0 = FirebaseMessaging.class;
        __monitor_enter(class0);
        try {
            firebaseMessaging0 = (FirebaseMessaging)i0.get(FirebaseMessaging.class);
            u4.s.checkNotNull(firebaseMessaging0, "Firebase Messaging component is not present");
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
        return firebaseMessaging0;
    }

    public j getToken() {
        k k0 = new k();
        r r0 = new r(this, k0, 0);
        this.f.execute(r0);
        return k0.getTask();
    }

    public static h getTransportFactory() {
        return FirebaseMessaging.n;
    }

    public final boolean h(E e0) {
        if(e0 != null) {
            String s = this.j.a();
            return System.currentTimeMillis() > e0.c + E.d || !s.equals(e0.b);
        }
        return true;
    }

    public boolean isAutoInitEnabled() {
        return this.e.e();
    }

    public boolean isNotificationDelegationEnabled() {
        if(y4.m.isAtLeastQ()) {
            int v = Binder.getCallingUid();
            Context context0 = this.b;
            if(v != context0.getApplicationInfo().uid) {
                Log.e("FirebaseMessaging", "error retrieving notification delegate for package " + context0.getPackageName());
            }
            else if("com.google.android.gms".equals(A.k(((NotificationManager)context0.getSystemService(NotificationManager.class))))) {
                if(Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "GMS core is set for proxying");
                }
                return true;
            }
        }
        else if(Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Platform doesn\'t support proxying.");
            return false;
        }
        return false;
    }

    @Deprecated
    public void send(RemoteMessage remoteMessage0) {
        if(TextUtils.isEmpty(remoteMessage0.getTo())) {
            throw new IllegalArgumentException("Missing \'to\'");
        }
        Intent intent0 = new Intent("com.google.android.gcm.intent.SEND");
        Intent intent1 = new Intent();
        intent1.setPackage("com.google.example.invalidpackage");
        intent0.putExtra("app", PendingIntent.getBroadcast(this.b, 0, intent1, 0x4000000));
        intent0.setPackage("com.google.android.gms");
        intent0.putExtras(remoteMessage0.b);
        this.b.sendOrderedBroadcast(intent0, "com.google.android.gtalkservice.permission.GTALK_SERVICE");
    }

    public void setAutoInitEnabled(boolean z) {
        G g0 = this.e;
        __monitor_enter(g0);
        try {
            g0.d();
            k6.t t0 = (k6.t)g0.c;
            if(t0 != null) {
                ((G5.q)(((d)g0.b))).unsubscribe(A5.b.class, t0);
                g0.c = null;
            }
            SharedPreferences.Editor sharedPreferences$Editor0 = ((FirebaseMessaging)g0.e).a.getApplicationContext().getSharedPreferences("com.google.firebase.messaging", 0).edit();
            sharedPreferences$Editor0.putBoolean("auto_init", z);
            sharedPreferences$Editor0.apply();
            if(z) {
                ((FirebaseMessaging)g0.e).f();
            }
            g0.d = Boolean.valueOf(z);
        }
        catch(Throwable throwable0) {
            __monitor_exit(g0);
            throw throwable0;
        }
        __monitor_exit(g0);
    }

    public void setDeliveryMetricsExportToBigQuery(boolean z) {
        i.getInstance().getApplicationContext().getSharedPreferences("com.google.firebase.messaging", 0).edit().putBoolean("export_to_big_query", z).apply();
    }

    public j setNotificationDelegationEnabled(boolean z) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor0 = this.f;
        if(!y4.m.isAtLeastQ()) {
            return m.forResult(null);
        }
        k k0 = new k();
        scheduledThreadPoolExecutor0.execute(new Q9.h(this.b, z, k0, 2));
        return k0.getTask();
    }

    @SuppressLint({"TaskMainThread"})
    public j subscribeToTopic(String s) {
        androidx.constraintlayout.core.state.c c0 = new androidx.constraintlayout.core.state.c(s, 1);
        return this.i.onSuccessTask(c0);
    }

    @SuppressLint({"TaskMainThread"})
    public j unsubscribeFromTopic(String s) {
        androidx.constraintlayout.core.state.c c0 = new androidx.constraintlayout.core.state.c(s, 2);
        return this.i.onSuccessTask(c0);
    }
}

