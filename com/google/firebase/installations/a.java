package com.google.firebase.installations;

import A5.i;
import G5.r;
import android.text.TextUtils;
import c6.c;
import d6.f;
import d6.h;
import d6.k;
import d6.l;
import d6.m;
import e6.b;
import f6.d;
import g6.e;
import g6.g;
import g6.j;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import u4.s;

public final class a implements f {
    public final i a;
    public final e b;
    public final d c;
    public final m d;
    public final r e;
    public final k f;
    public final Object g;
    public final ExecutorService h;
    public final Executor i;
    public String j;
    public final HashSet k;
    public final ArrayList l;
    public static final Object m;

    static {
        a.m = new Object();
        new AtomicInteger(1);
    }

    public a(i i0, c c0, ExecutorService executorService0, Executor executor0) {
        e e0 = new e(i0.getApplicationContext(), c0);
        d d0 = new d(i0);
        m m0 = m.getInstance();
        r r0 = new r(new G5.e(i0, 2));
        k k0 = new k();
        super();
        this.g = new Object();
        this.k = new HashSet();
        this.l = new ArrayList();
        this.a = i0;
        this.b = e0;
        this.c = d0;
        this.d = m0;
        this.e = r0;
        this.f = k0;
        this.h = executorService0;
        this.i = executor0;
    }

    public final void a(boolean z) {
        String s;
        f6.f f0;
        Object object0 = a.m;
        __monitor_enter(object0);
        try {
            D0.c c0 = D0.c.a(this.a.getApplicationContext());
            try {
                f0 = this.c.readPersistedInstallationEntryValue();
                if(f0.isNotGenerated()) {
                    boolean z1 = this.a.getName().equals("CHIME_ANDROID_SDK");
                    k k0 = this.f;
                    if((z1 || this.a.isDefaultApp()) && f0.shouldAttemptMigration()) {
                        s = ((f6.c)this.e.get()).readIid();
                        if(TextUtils.isEmpty(s)) {
                            s = k0.createRandomFid();
                        }
                    }
                    else {
                        s = k0.createRandomFid();
                    }
                    f6.f f1 = f0.withUnregisteredFid(s);
                    f0 = this.c.insertOrUpdatePersistedInstallationEntry(f1);
                }
            }
            catch(Throwable throwable1) {
                if(c0 != null) {
                    c0.g();
                }
                throw throwable1;
            }
            if(c0 != null) {
                c0.g();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        if(z) {
            f0 = f0.withClearedAuthToken();
        }
        this.h(f0);
        d6.c c1 = new d6.c(this, z, 1);
        this.i.execute(c1);
    }

    public final f6.f b(f6.f f0) {
        String s = this.a.getOptions().getApiKey();
        String s1 = f0.getFirebaseInstallationId();
        String s2 = this.a.getOptions().getProjectId();
        String s3 = f0.getRefreshToken();
        j j0 = this.b.generateAuthToken(s, s1, s2, s3);
        switch(d6.e.b[j0.getResponseCode().ordinal()]) {
            case 1: {
                return f0.withAuthToken(j0.getToken(), j0.getTokenExpirationTimestamp(), this.d.currentTimeInSecs());
            }
            case 2: {
                return f0.withFisError("BAD CONFIG");
            }
            case 3: {
                __monitor_enter(this);
                this.j = null;
                __monitor_exit(this);
                return f0.withNoGeneratedFid();
            }
            default: {
                throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", Status.UNAVAILABLE);
            }
        }
    }

    public final f6.f c() {
        f6.f f0;
        Object object0 = a.m;
        __monitor_enter(object0);
        try {
            D0.c c0 = D0.c.a(this.a.getApplicationContext());
            try {
                f0 = this.c.readPersistedInstallationEntryValue();
            }
            catch(Throwable throwable1) {
                if(c0 != null) {
                    c0.g();
                }
                throw throwable1;
            }
            if(c0 != null) {
                c0.g();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return f0;
    }

    public final void d(f6.f f0) {
        Object object0 = a.m;
        __monitor_enter(object0);
        try {
            D0.c c0 = D0.c.a(this.a.getApplicationContext());
            try {
                this.c.insertOrUpdatePersistedInstallationEntry(f0);
            }
            catch(Throwable throwable1) {
                if(c0 != null) {
                    c0.g();
                }
                throw throwable1;
            }
            if(c0 != null) {
                c0.g();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // d6.f
    public N4.j delete() {
        Ab.r r0 = new Ab.r(this, 6);
        return N4.m.call(this.h, r0);
    }

    public final void e() {
        s.checkNotEmpty(this.a.getOptions().getApplicationId(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        s.checkNotEmpty(this.a.getOptions().getProjectId(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        s.checkNotEmpty(this.a.getOptions().getApiKey(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        s.checkArgument(this.a.getOptions().getApplicationId().contains(":"), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        String s = this.a.getOptions().getApiKey();
        s.checkArgument(m.b.matcher(s).matches(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    public final f6.f f(f6.f f0) {
        String s = f0.getFirebaseInstallationId() == null || f0.getFirebaseInstallationId().length() != 11 ? null : ((f6.c)this.e.get()).readToken();
        String s1 = this.a.getOptions().getApiKey();
        String s2 = f0.getFirebaseInstallationId();
        String s3 = this.a.getOptions().getProjectId();
        String s4 = this.a.getOptions().getApplicationId();
        g g0 = this.b.createFirebaseInstallation(s1, s2, s3, s4, s);
        switch(d6.e.a[g0.getResponseCode().ordinal()]) {
            case 1: {
                return f0.withRegisteredFid(g0.getFid(), g0.getRefreshToken(), this.d.currentTimeInSecs(), g0.getAuthToken().getToken(), g0.getAuthToken().getTokenExpirationTimestamp());
            }
            case 2: {
                return f0.withFisError("BAD CONFIG");
            }
            default: {
                throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", Status.UNAVAILABLE);
            }
        }
    }

    public final void g(Exception exception0) {
        Object object0 = this.g;
        __monitor_enter(object0);
        try {
            Iterator iterator0 = this.l.iterator();
            while(iterator0.hasNext()) {
                Object object1 = iterator0.next();
                if(((l)object1).onException(exception0)) {
                    iterator0.remove();
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // d6.f
    public N4.j getId() {
        this.e();
        __monitor_enter(this);
        String s = this.j;
        __monitor_exit(this);
        if(s != null) {
            return N4.m.forResult(s);
        }
        N4.k k0 = new N4.k();
        h h0 = new h(k0);
        Object object0 = this.g;
        __monitor_enter(object0);
        try {
            this.l.add(h0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        Ab.k k1 = new Ab.k(this, 27);
        this.h.execute(k1);
        return k0.getTask();
    }

    public static a getInstance() {
        return a.getInstance(i.getInstance());
    }

    public static a getInstance(i i0) {
        s.checkArgument(i0 != null, "Null is not a valid value of FirebaseApp.");
        return (a)i0.get(f.class);
    }

    @Override  // d6.f
    public N4.j getToken(boolean z) {
        this.e();
        N4.k k0 = new N4.k();
        d6.g g0 = new d6.g(this.d, k0);
        Object object0 = this.g;
        __monitor_enter(object0);
        try {
            this.l.add(g0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        d6.c c0 = new d6.c(this, z, 0);
        this.h.execute(c0);
        return k0.getTask();
    }

    public final void h(f6.f f0) {
        Object object0 = this.g;
        __monitor_enter(object0);
        try {
            Iterator iterator0 = this.l.iterator();
            while(iterator0.hasNext()) {
                Object object1 = iterator0.next();
                if(((l)object1).onStateReached(f0)) {
                    iterator0.remove();
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // d6.f
    public b registerFidListener(e6.a a0) {
        b b0;
        __monitor_enter(this);
        try {
            this.k.add(a0);
            b0 = new d6.d(this);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return b0;
    }
}

