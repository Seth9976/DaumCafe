package com.google.android.gms.common.api;

import N4.k;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import t4.A;
import t4.F;
import t4.Q0;
import t4.b;
import t4.e;
import t4.i;
import t4.o;
import t4.p;
import t4.q0;
import t4.t;
import t4.u0;
import t4.w;
import t4.z;

public abstract class n implements s {
    public final Context a;
    public final String b;
    public final j c;
    public final f d;
    public final b e;
    public final Looper f;
    public final int g;
    public final u0 h;
    public final w i;
    public final i j;

    public n(Activity activity0, j j0, f f0, m m0) {
        this(activity0, activity0, j0, f0, m0);
    }

    @Deprecated
    public n(Activity activity0, j j0, f f0, w w0) {
        l l0 = new l();
        l0.setMapper(w0);
        l0.setLooper(activity0.getMainLooper());
        this(activity0, j0, f0, l0.build());
    }

    public n(Context context0, Activity activity0, j j0, f f0, m m0) {
        super();
        u4.s.checkNotNull(context0, "Null context is not permitted.");
        u4.s.checkNotNull(j0, "Api must not be null.");
        u4.s.checkNotNull(m0, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        this.a = context0.getApplicationContext();
        String s = null;
        if(y4.m.isAtLeastR()) {
            try {
                s = (String)Context.class.getMethod("getAttributionTag", null).invoke(context0, null);
            }
            catch(NoSuchMethodException | IllegalAccessException | InvocationTargetException unused_ex) {
            }
        }
        this.b = s;
        this.c = j0;
        this.d = f0;
        this.f = m0.zab;
        b b0 = b.zaa(j0, f0, s);
        this.e = b0;
        this.h = new u0(this);
        i i0 = i.zam(this.a);
        this.j = i0;
        this.g = i0.zaa();
        this.i = m0.zaa;
        if(activity0 != null && !(activity0 instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            F.zad(activity0, i0, b0);
        }
        i0.zaB(this);
    }

    @Deprecated
    public n(Context context0, j j0, f f0, Looper looper0, w w0) {
        l l0 = new l();
        l0.setLooper(looper0);
        l0.setMapper(w0);
        this(context0, j0, f0, l0.build());
    }

    public n(Context context0, j j0, f f0, m m0) {
        this(context0, null, j0, f0, m0);
    }

    @Deprecated
    public n(Context context0, j j0, f f0, w w0) {
        l l0 = new l();
        l0.setMapper(w0);
        this(context0, j0, f0, l0.build());
    }

    public final u4.i a() {
        u4.i i0 = new u4.i();
        i0.zab(null);
        i0.zaa(Collections.emptySet());
        i0.zac(this.a.getClass().getName());
        i0.setRealClientPackageName(this.a.getPackageName());
        return i0;
    }

    public r asGoogleApiClient() {
        return this.h;
    }

    public N4.j doBestEffortWrite(z z0) {
        k k0 = new k();
        this.j.zax(this, 2, z0, k0, this.i);
        return k0.getTask();
    }

    public e doBestEffortWrite(e e0) {
        e0.zak();
        this.j.zaw(this, 2, e0);
        return e0;
    }

    public N4.j doRead(z z0) {
        k k0 = new k();
        this.j.zax(this, 0, z0, k0, this.i);
        return k0.getTask();
    }

    public e doRead(e e0) {
        e0.zak();
        this.j.zaw(this, 0, e0);
        return e0;
    }

    @Deprecated
    public N4.j doRegisterEventListener(t4.r r0, A a0) {
        u4.s.checkNotNull(r0);
        u4.s.checkNotNull(a0);
        u4.s.checkNotNull(r0.getListenerKey(), "Listener has already been released.");
        u4.s.checkNotNull(a0.getListenerKey(), "Listener has already been released.");
        u4.s.checkArgument(u4.r.equal(r0.getListenerKey(), a0.getListenerKey()), "Listener registration and unregistration methods must be constructed with the same ListenerHolder.");
        return this.j.zaq(this, r0, a0, com.google.android.gms.common.api.A.zaa);
    }

    public N4.j doRegisterEventListener(t t0) {
        u4.s.checkNotNull(t0);
        u4.s.checkNotNull(t0.register.getListenerKey(), "Listener has already been released.");
        u4.s.checkNotNull(t0.zaa.getListenerKey(), "Listener has already been released.");
        return this.j.zaq(this, t0.register, t0.zaa, t0.zab);
    }

    public N4.j doUnregisterEventListener(t4.l l0) {
        return this.doUnregisterEventListener(l0, 0);
    }

    public N4.j doUnregisterEventListener(t4.l l0, int v) {
        u4.s.checkNotNull(l0, "Listener key cannot be null.");
        return this.j.zar(this, l0, v);
    }

    public N4.j doWrite(z z0) {
        k k0 = new k();
        this.j.zax(this, 1, z0, k0, this.i);
        return k0.getTask();
    }

    public e doWrite(e e0) {
        e0.zak();
        this.j.zaw(this, 1, e0);
        return e0;
    }

    @Override  // com.google.android.gms.common.api.s
    public final b getApiKey() {
        return this.e;
    }

    public f getApiOptions() {
        return this.d;
    }

    public Context getApplicationContext() {
        return this.a;
    }

    public Looper getLooper() {
        return this.f;
    }

    public t4.n registerListener(Object object0, String s) {
        return o.createListenerHolder(object0, this.f, s);
    }

    public final int zaa() {
        return this.g;
    }

    public final h zab(Looper looper0, q0 q00) {
        u4.j j0 = this.a().build();
        h h0 = ((a)u4.s.checkNotNull(this.c.zaa())).buildClient(this.a, looper0, j0, this.d, q00, q00);
        String s = this.b;
        if(s != null && h0 instanceof u4.h) {
            ((u4.h)h0).setAttributionTag(s);
        }
        if(s != null && h0 instanceof p) {
            ((p)h0).zac(s);
        }
        return h0;
    }

    public final Q0 zac(Context context0, Handler handler0) {
        return new Q0(context0, handler0, this.a().build());
    }
}

