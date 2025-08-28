package t4;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.api.h;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import s4.d;
import u4.j;
import u4.s;

public final class i0 implements m1, z0 {
    public final Lock a;
    public final Condition b;
    public final Context c;
    public final d d;
    public final h0 e;
    public final Map f;
    public final HashMap g;
    public final j h;
    public final Map i;
    public final a j;
    public volatile f0 k;
    public ConnectionResult l;
    public int m;
    public final e0 n;
    public final x0 o;

    public i0(Context context0, e0 e00, Lock lock0, Looper looper0, d d0, Map map0, j j0, Map map1, a a0, ArrayList arrayList0, x0 x00) {
        super();
        this.g = new HashMap();
        this.l = null;
        this.c = context0;
        this.a = lock0;
        this.d = d0;
        this.f = map0;
        this.h = j0;
        this.i = map1;
        this.j = a0;
        this.n = e00;
        this.o = x00;
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((l1)arrayList0.get(v1)).zaa(this);
        }
        this.e = new h0(this, looper0);
        this.b = lock0.newCondition();
        this.k = new X(this);
    }

    public final void a(ConnectionResult connectionResult0) {
        this.a.lock();
        try {
            this.l = connectionResult0;
            this.k = new X(this);
            this.k.zad();
            this.b.signalAll();
        }
        catch(Throwable throwable0) {
            this.a.unlock();
            throw throwable0;
        }
        this.a.unlock();
    }

    @Override  // t4.m1
    public final void onConnected(Bundle bundle0) {
        this.a.lock();
        try {
            this.k.zag(bundle0);
        }
        catch(Throwable throwable0) {
            this.a.unlock();
            throw throwable0;
        }
        this.a.unlock();
    }

    @Override  // t4.m1
    public final void onConnectionSuspended(int v) {
        this.a.lock();
        try {
            this.k.zai(v);
        }
        catch(Throwable throwable0) {
            this.a.unlock();
            throw throwable0;
        }
        this.a.unlock();
    }

    @Override  // t4.m1
    public final void zaa(ConnectionResult connectionResult0, com.google.android.gms.common.api.j j0, boolean z) {
        this.a.lock();
        try {
            this.k.zah(connectionResult0, j0, z);
        }
        catch(Throwable throwable0) {
            this.a.unlock();
            throw throwable0;
        }
        this.a.unlock();
    }

    @Override  // t4.z0
    public final ConnectionResult zab() {
        this.zaq();
        while(this.k instanceof W) {
            try {
                this.b.await();
            }
            catch(InterruptedException unused_ex) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
        }
        if(this.k instanceof K) {
            return ConnectionResult.RESULT_SUCCESS;
        }
        ConnectionResult connectionResult0 = this.l;
        return connectionResult0 == null ? new ConnectionResult(13, null) : connectionResult0;
    }

    @Override  // t4.z0
    public final ConnectionResult zac(long v, TimeUnit timeUnit0) {
        this.zaq();
        for(long v1 = timeUnit0.toNanos(v); this.k instanceof W; v1 = this.b.awaitNanos(v1)) {
            try {
                if(v1 <= 0L) {
                    this.zar();
                    return new ConnectionResult(14, null);
                }
            }
            catch(InterruptedException unused_ex) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
        }
        if(this.k instanceof K) {
            return ConnectionResult.RESULT_SUCCESS;
        }
        ConnectionResult connectionResult0 = this.l;
        return connectionResult0 == null ? new ConnectionResult(13, null) : connectionResult0;
    }

    @Override  // t4.z0
    public final ConnectionResult zad(com.google.android.gms.common.api.j j0) {
        c c0 = j0.zab();
        Map map0 = this.f;
        if(map0.containsKey(c0)) {
            if(((h)map0.get(c0)).isConnected()) {
                return ConnectionResult.RESULT_SUCCESS;
            }
            return this.g.containsKey(c0) ? ((ConnectionResult)this.g.get(c0)) : null;
        }
        return null;
    }

    @Override  // t4.z0
    public final e zae(e e0) {
        e0.zak();
        this.k.zaa(e0);
        return e0;
    }

    @Override  // t4.z0
    public final e zaf(e e0) {
        e0.zak();
        return this.k.zab(e0);
    }

    @Override  // t4.z0
    public final void zaq() {
        this.k.zae();
    }

    @Override  // t4.z0
    public final void zar() {
        if(this.k.zaj()) {
            this.g.clear();
        }
    }

    @Override  // t4.z0
    public final void zas(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
        printWriter0.append(s).append("mState=").println(this.k);
        for(Object object0: this.i.keySet()) {
            printWriter0.append(s).append(((com.google.android.gms.common.api.j)object0).zad()).println(":");
            ((h)s.checkNotNull(((h)this.f.get(((com.google.android.gms.common.api.j)object0).zab())))).dump(s + "  ", fileDescriptor0, printWriter0, arr_s);
        }
    }

    @Override  // t4.z0
    public final void zat() {
        if(this.k instanceof K) {
            K k0 = (K)this.k;
            if(k0.b) {
                k0.b = false;
                k0.a.n.x.zab();
                k0.zaj();
            }
        }
    }

    @Override  // t4.z0
    public final void zau() {
    }

    @Override  // t4.z0
    public final boolean zaw() {
        return this.k instanceof K;
    }

    @Override  // t4.z0
    public final boolean zax() {
        return this.k instanceof W;
    }

    @Override  // t4.z0
    public final boolean zay(v v0) {
        return false;
    }
}

