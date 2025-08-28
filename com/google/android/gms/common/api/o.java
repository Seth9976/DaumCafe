package com.google.android.gms.common.api;

import K4.d;
import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.collection.f;
import androidx.fragment.app.O;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import s4.c;
import t4.e0;
import t4.f1;
import t4.j;
import t4.l1;
import u4.A;
import u4.s;

public final class o {
    public Account a;
    public final HashSet b;
    public final HashSet c;
    public int d;
    public View e;
    public final String f;
    public final String g;
    public final f h;
    public final Context i;
    public final f j;
    public j k;
    public int l;
    public q m;
    public Looper n;
    public final c o;
    public final a p;
    public final ArrayList q;
    public final ArrayList r;

    public o(Context context0) {
        super();
        this.b = new HashSet();
        this.c = new HashSet();
        this.h = new f();
        this.j = new f();
        this.l = -1;
        this.o = c.getInstance();
        this.p = d.zac;
        this.q = new ArrayList();
        this.r = new ArrayList();
        this.i = context0;
        this.n = context0.getMainLooper();
        this.f = context0.getPackageName();
        this.g = context0.getClass().getName();
    }

    public o(Context context0, p p0, q q0) {
        this(context0);
        s.checkNotNull(p0, "Must provide a connected listener");
        this.q.add(p0);
        s.checkNotNull(q0, "Must provide a connection failed listener");
        this.r.add(q0);
    }

    public final void a(com.google.android.gms.common.api.j j0, com.google.android.gms.common.api.d d0, Scope[] arr_scope) {
        HashSet hashSet0 = new HashSet(((g)s.checkNotNull(j0.zac(), "Base client builder must not be null")).getImpliedScopes(d0));
        for(int v = 0; v < arr_scope.length; ++v) {
            hashSet0.add(arr_scope[v]);
        }
        A a0 = new A(hashSet0);
        this.h.put(j0, a0);
    }

    public o addApi(com.google.android.gms.common.api.j j0) {
        s.checkNotNull(j0, "Api must not be null");
        this.j.put(j0, null);
        List list0 = ((g)s.checkNotNull(j0.zac(), "Base client builder must not be null")).getImpliedScopes(null);
        this.c.addAll(list0);
        this.b.addAll(list0);
        return this;
    }

    public o addApi(com.google.android.gms.common.api.j j0, com.google.android.gms.common.api.d d0) {
        s.checkNotNull(j0, "Api must not be null");
        s.checkNotNull(d0, "Null options are not permitted for this Api");
        this.j.put(j0, d0);
        List list0 = ((g)s.checkNotNull(j0.zac(), "Base client builder must not be null")).getImpliedScopes(d0);
        this.c.addAll(list0);
        this.b.addAll(list0);
        return this;
    }

    public o addApiIfAvailable(com.google.android.gms.common.api.j j0, com.google.android.gms.common.api.d d0, Scope[] arr_scope) {
        s.checkNotNull(j0, "Api must not be null");
        s.checkNotNull(d0, "Null options are not permitted for this Api");
        this.j.put(j0, d0);
        this.a(j0, d0, arr_scope);
        return this;
    }

    public o addApiIfAvailable(com.google.android.gms.common.api.j j0, Scope[] arr_scope) {
        s.checkNotNull(j0, "Api must not be null");
        this.j.put(j0, null);
        this.a(j0, null, arr_scope);
        return this;
    }

    public o addConnectionCallbacks(p p0) {
        s.checkNotNull(p0, "Listener must not be null");
        this.q.add(p0);
        return this;
    }

    public o addOnConnectionFailedListener(q q0) {
        s.checkNotNull(q0, "Listener must not be null");
        this.r.add(q0);
        return this;
    }

    public o addScope(Scope scope0) {
        s.checkNotNull(scope0, "Scope must not be null");
        this.b.add(scope0);
        return this;
    }

    public r build() {
        s.checkArgument(!this.j.isEmpty(), "must call addApi() to add at least one API");
        u4.j j0 = this.zaa();
        Map map0 = j0.zad();
        f f0 = new f();
        f f1 = new f();
        ArrayList arrayList0 = new ArrayList();
        boolean z = false;
        com.google.android.gms.common.api.j j1 = null;
        boolean z1 = false;
        for(Object object0: this.j.keySet()) {
            Object object1 = this.j.get(((com.google.android.gms.common.api.j)object0));
            boolean z2 = map0.get(((com.google.android.gms.common.api.j)object0)) != null;
            f0.put(((com.google.android.gms.common.api.j)object0), Boolean.valueOf(z2));
            l1 l10 = new l1(((com.google.android.gms.common.api.j)object0), z2);
            arrayList0.add(l10);
            Object object2 = s.checkNotNull(((com.google.android.gms.common.api.j)object0).zaa());
            h h0 = ((a)object2).buildClient(this.i, this.n, j0, object1, l10, l10);
            f1.put(((com.google.android.gms.common.api.j)object0).zab(), h0);
            if(((a)object2).getPriority() == 1) {
                z1 = object1 != null;
            }
            if(!h0.providesSignIn()) {
                continue;
            }
            if(j1 == null) {
                j1 = (com.google.android.gms.common.api.j)object0;
                continue;
            }
            String s = ((com.google.android.gms.common.api.j)object0).zad();
            String s1 = j1.zad();
            throw new IllegalStateException(androidx.compose.ui.contentcapture.a.s(new StringBuilder(String.valueOf(s).length() + 21 + String.valueOf(s1).length()), s, " cannot be used with ", s1));
        }
        if(j1 != null) {
            if(!z1) {
                if(this.a == null) {
                    z = true;
                }
                s.checkState(z, "Must not set an account in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead", new Object[]{j1.zad()});
                s.checkState(this.b.equals(this.c), "Must not set scopes in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead.", new Object[]{j1.zad()});
                goto label_38;
            }
            String s2 = j1.zad();
            throw new IllegalStateException(androidx.compose.ui.contentcapture.a.s(new StringBuilder(String.valueOf(s2).length() + 82), "With using ", s2, ", GamesOptions can only be specified within GoogleSignInOptions.Builder"));
        }
    label_38:
        int v = e0.zad(f1.values(), true);
        ReentrantLock reentrantLock0 = new ReentrantLock();
        r r0 = new e0(this.i, reentrantLock0, this.n, j0, this.o, this.p, f0, this.q, this.r, f1, this.l, v, arrayList0);
        Set set0 = r.a;
        __monitor_enter(set0);
        try {
            set0.add(r0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(set0);
            throw throwable0;
        }
        __monitor_exit(set0);
        if(this.l >= 0) {
            f1.zaa(this.k).zad(this.l, r0, this.m);
        }
        return r0;
    }

    public o enableAutoManage(O o0, int v, q q0) {
        j j0 = new j(o0);
        s.checkArgument(v >= 0, "clientId must be non-negative");
        this.l = v;
        this.m = q0;
        this.k = j0;
        return this;
    }

    public o enableAutoManage(O o0, q q0) {
        this.enableAutoManage(o0, 0, q0);
        return this;
    }

    public o setAccountName(String s) {
        this.a = s == null ? null : new Account(s, "com.google");
        return this;
    }

    public o setGravityForPopups(int v) {
        this.d = v;
        return this;
    }

    public o setHandler(Handler handler0) {
        s.checkNotNull(handler0, "Handler must not be null");
        this.n = handler0.getLooper();
        return this;
    }

    public o setViewForPopups(View view0) {
        s.checkNotNull(view0, "View must not be null");
        this.e = view0;
        return this;
    }

    public o useDefaultAccount() {
        this.setAccountName("<<default account>>");
        return this;
    }

    public final u4.j zaa() {
        K4.a a0 = K4.a.zaa;
        f f0 = this.j;
        com.google.android.gms.common.api.j j0 = d.zag;
        if(f0.containsKey(j0)) {
            a0 = (K4.a)f0.get(j0);
        }
        return new u4.j(this.a, this.b, this.h, this.d, this.e, this.f, this.g, a0, false);
    }
}

