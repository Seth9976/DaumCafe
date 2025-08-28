package t4;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.fragment.app.O;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.q;
import com.google.android.gms.common.api.r;
import com.google.android.gms.common.api.u;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import s4.c;
import u4.J;
import u4.j;
import u4.s;

public final class e0 extends r implements x0 {
    public final Lock b;
    public final J c;
    public z0 d;
    public final int e;
    public final Context f;
    public final Looper g;
    public final LinkedList h;
    public volatile boolean i;
    public final long j;
    public final long k;
    public final c0 l;
    public final c m;
    public w0 n;
    public final Map o;
    public Set p;
    public final j q;
    public final Map r;
    public final a s;
    public final o t;
    public final ArrayList u;
    public Integer v;
    public HashSet w;
    public final Y0 x;

    public e0(Context context0, Lock lock0, Looper looper0, j j0, c c0, a a0, Map map0, List list0, List list1, Map map1, int v, int v1, ArrayList arrayList0) {
        super();
        this.d = null;
        this.h = new LinkedList();
        this.j = 120000L;
        this.k = 5000L;
        this.p = new HashSet();
        this.t = new o();
        this.v = null;
        this.w = null;
        Y y0 = new Y(this);
        this.f = context0;
        this.b = lock0;
        this.c = new J(looper0, y0);
        this.g = looper0;
        this.l = new c0(this, looper0);
        this.m = c0;
        this.e = v;
        if(v >= 0) {
            this.v = v1;
        }
        this.r = map0;
        this.o = map1;
        this.u = arrayList0;
        this.x = new Y0();
        for(Object object0: list0) {
            this.c.zaf(((p)object0));
        }
        for(Object object1: list1) {
            this.c.zag(((q)object1));
        }
        this.q = j0;
        this.s = a0;
    }

    public final String a() {
        StringWriter stringWriter0 = new StringWriter();
        this.dump("", null, new PrintWriter(stringWriter0), null);
        return stringWriter0.toString();
    }

    public static void b(e0 e00) {
        e00.b.lock();
        if(e00.i) {
            try {
                e00.e();
            }
            catch(Throwable throwable0) {
                e00.b.unlock();
                throw throwable0;
            }
        }
        e00.b.unlock();
    }

    @Override  // com.google.android.gms.common.api.r
    public final ConnectionResult blockingConnect() {
        ConnectionResult connectionResult0;
        boolean z = true;
        s.checkState(Looper.myLooper() != Looper.getMainLooper(), "blockingConnect must not be called on the UI thread");
        Lock lock0 = this.b;
        lock0.lock();
        try {
            if(this.e >= 0) {
                if(this.v == null) {
                    z = false;
                }
                s.checkState(z, "Sign-in mode should have been set explicitly by auto-manage.");
            }
            else {
                Integer integer0 = this.v;
                if(integer0 == null) {
                    this.v = e0.zad(this.o.values(), false);
                }
                else if(((int)integer0) == 2) {
                    throw new IllegalStateException("Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
                }
            }
            this.d(((int)(((Integer)s.checkNotNull(this.v)))));
            this.c.zab();
            connectionResult0 = ((z0)s.checkNotNull(this.d)).zab();
        }
        catch(Throwable throwable0) {
            lock0.unlock();
            throw throwable0;
        }
        lock0.unlock();
        return connectionResult0;
    }

    @Override  // com.google.android.gms.common.api.r
    public final ConnectionResult blockingConnect(long v, TimeUnit timeUnit0) {
        ConnectionResult connectionResult0;
        s.checkState(Looper.myLooper() != Looper.getMainLooper(), "blockingConnect must not be called on the UI thread");
        s.checkNotNull(timeUnit0, "TimeUnit must not be null");
        Lock lock0 = this.b;
        lock0.lock();
        try {
            Integer integer0 = this.v;
            if(integer0 == null) {
                this.v = e0.zad(this.o.values(), false);
            }
            else if(((int)integer0) == 2) {
                throw new IllegalStateException("Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            this.d(((int)(((Integer)s.checkNotNull(this.v)))));
            this.c.zab();
            connectionResult0 = ((z0)s.checkNotNull(this.d)).zac(v, timeUnit0);
        }
        catch(Throwable throwable0) {
            lock0.unlock();
            throw throwable0;
        }
        lock0.unlock();
        return connectionResult0;
    }

    public final boolean c() {
        if(!this.i) {
            return false;
        }
        this.i = false;
        this.l.removeMessages(2);
        this.l.removeMessages(1);
        w0 w00 = this.n;
        if(w00 != null) {
            w00.zab();
            this.n = null;
        }
        return true;
    }

    @Override  // com.google.android.gms.common.api.r
    public final u clearDefaultAccountAndReconnect() {
        s.checkState(this.isConnected(), "GoogleApiClient is not connected yet.");
        s.checkState(this.v == null || ((int)this.v) != 2, "Cannot use clearDefaultAccountAndReconnect with GOOGLE_SIGN_IN_API");
        u u0 = new x(this);
        if(this.o.containsKey(w4.a.CLIENT_KEY)) {
            w4.a.zaa.zaa(this).setResultCallback(new b0(this, ((x)u0), false, this));
            return u0;
        }
        AtomicReference atomicReference0 = new AtomicReference();
        Z z0 = new Z(this, atomicReference0, ((x)u0));
        a0 a00 = new a0(((x)u0));
        com.google.android.gms.common.api.o o0 = new com.google.android.gms.common.api.o(this.f);
        o0.addApi(w4.a.API);
        o0.addConnectionCallbacks(z0);
        o0.addOnConnectionFailedListener(a00);
        o0.setHandler(this.l);
        r r0 = o0.build();
        atomicReference0.set(r0);
        r0.connect();
        return u0;
    }

    @Override  // com.google.android.gms.common.api.r
    public final void connect() {
        int v1;
        boolean z;
        int v;
        Lock lock0 = this.b;
        lock0.lock();
        try {
            v = 2;
            z = false;
            if(this.e < 0) {
                Integer integer0 = this.v;
                if(integer0 == null) {
                    this.v = e0.zad(this.o.values(), false);
                }
                else if(((int)integer0) == 2) {
                    throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
                }
            }
            else {
                s.checkState(this.v != null, "Sign-in mode should have been set explicitly by auto-manage.");
            }
            v1 = (int)(((Integer)s.checkNotNull(this.v)));
            lock0.lock();
            switch(v1) {
                case 2: {
                    goto label_20;
                }
                case 1: 
                case 3: {
                    v = v1;
                    z = true;
                    goto label_21;
                }
            }
        }
        catch(Throwable throwable0) {
            lock0.unlock();
            throw throwable0;
        }
        v = v1;
        goto label_21;
    label_20:
        z = true;
        try {
        label_21:
            s.checkArgument(z, "Illegal sign-in mode: " + v);
            this.d(v);
            this.e();
            goto label_28;
        }
        catch(Throwable throwable1) {
            try {
                lock0.unlock();
                throw throwable1;
            label_28:
                lock0.unlock();
                goto label_33;
            }
            catch(Throwable throwable0) {
            }
        }
        lock0.unlock();
        throw throwable0;
    label_33:
        lock0.unlock();
    }

    @Override  // com.google.android.gms.common.api.r
    public final void connect(int v) {
        Lock lock0 = this.b;
        lock0.lock();
        boolean z = true;
        if(v != 1 && v != 3) {
            if(v == 2) {
                v = 2;
            }
            else {
                z = false;
            }
        }
        try {
            s.checkArgument(z, "Illegal sign-in mode: " + v);
            this.d(v);
            this.e();
        }
        catch(Throwable throwable0) {
            lock0.unlock();
            throw throwable0;
        }
        lock0.unlock();
    }

    public final void d(int v) {
        String s1;
        Integer integer0 = this.v;
        boolean z2 = false;
        if(integer0 == null) {
            z2 = true;
            this.v = v;
        }
        else if(((int)integer0) == v) {
            z2 = true;
        }
        if(z2) {
            if(this.d != null) {
                return;
            }
            boolean z = false;
            boolean z1 = false;
            for(Object object0: this.o.values()) {
                z |= ((h)object0).requiresSignIn();
                z1 |= ((h)object0).providesSignIn();
            }
            switch(((int)this.v)) {
                case 1: {
                    if(!z) {
                        throw new IllegalStateException("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                    }
                    if(z1) {
                        throw new IllegalStateException("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    }
                    break;
                }
                case 2: {
                    if(z) {
                        this.d = B.zag(this.f, this, this.b, this.g, this.m, this.o, this.q, this.r, this.s, this.u);
                        return;
                    }
                }
            }
            this.d = new i0(this.f, this, this.b, this.g, this.m, this.o, this.q, this.r, this.s, this.u, this);
            return;
        }
        String s = "SIGN_IN_MODE_REQUIRED";
        switch(v) {
            case 1: {
                s1 = "SIGN_IN_MODE_REQUIRED";
                break;
            }
            case 2: {
                s1 = "SIGN_IN_MODE_OPTIONAL";
                break;
            }
            case 3: {
                s1 = "SIGN_IN_MODE_NONE";
                break;
            }
            default: {
                s1 = "UNKNOWN";
            }
        }
        switch(((int)this.v)) {
            case 1: {
                break;
            }
            case 2: {
                s = "SIGN_IN_MODE_OPTIONAL";
                break;
            }
            case 3: {
                s = "SIGN_IN_MODE_NONE";
                break;
            }
            default: {
                s = "UNKNOWN";
            }
        }
        throw new IllegalStateException(androidx.compose.ui.contentcapture.a.t(new StringBuilder(s.length() + (s1.length() + 51)), "Cannot use sign-in mode: ", s1, ". Mode was already set to ", s));
    }

    @Override  // com.google.android.gms.common.api.r
    public final void disconnect() {
        Lock lock0 = this.b;
        lock0.lock();
        try {
            this.x.zab();
            z0 z00 = this.d;
            if(z00 != null) {
                z00.zar();
            }
            this.t.zab();
            LinkedList linkedList0 = this.h;
            for(Object object0: linkedList0) {
                ((e)object0).zan(null);
                ((e)object0).cancel();
            }
            linkedList0.clear();
            if(this.d != null) {
                this.c();
                this.c.zaa();
                goto label_22;
            }
            goto label_24;
        }
        catch(Throwable throwable0) {
        }
        lock0.unlock();
        throw throwable0;
    label_22:
        lock0.unlock();
        return;
    label_24:
        lock0.unlock();
    }

    @Override  // com.google.android.gms.common.api.r
    public final void dump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
        printWriter0.append(s).append("mContext=").println(this.f);
        printWriter0.append(s).append("mResuming=").print(this.i);
        printWriter0.append(" mWorkQueue.size()=").print(this.h.size());
        printWriter0.append(" mUnconsumedApiCalls.size()=").println(this.x.a.size());
        z0 z00 = this.d;
        if(z00 != null) {
            z00.zas(s, fileDescriptor0, printWriter0, arr_s);
        }
    }

    public final void e() {
        this.c.zab();
        ((z0)s.checkNotNull(this.d)).zaq();
    }

    @Override  // com.google.android.gms.common.api.r
    public final e enqueue(e e0) {
        e e1;
        z0 z00;
        com.google.android.gms.common.api.j j0 = e0.getApi();
        s.checkArgument(this.o.containsKey(e0.getClientKey()), "GoogleApiClient is not configured to use " + (j0 == null ? "the API" : j0.zad()) + " required for this call.");
        Lock lock0 = this.b;
        lock0.lock();
        try {
            z00 = this.d;
            if(z00 == null) {
                this.h.add(e0);
                goto label_7;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            lock0.unlock();
            throw throwable0;
        }
    label_7:
        lock0.unlock();
        return e0;
        try {
        label_9:
            e1 = z00.zae(e0);
        }
        catch(Throwable throwable0) {
            lock0.unlock();
            throw throwable0;
        }
        lock0.unlock();
        return e1;
    }

    @Override  // com.google.android.gms.common.api.r
    public final e execute(e e0) {
        com.google.android.gms.common.api.j j0 = e0.getApi();
        s.checkArgument(this.o.containsKey(e0.getClientKey()), "GoogleApiClient is not configured to use " + (j0 == null ? "the API" : j0.zad()) + " required for this call.");
        this.b.lock();
        try {
            z0 z00 = this.d;
            if(z00 == null) {
                throw new IllegalStateException("GoogleApiClient is not connected yet.");
            }
            if(this.i) {
                this.h.add(e0);
                while(!this.h.isEmpty()) {
                    e e1 = (e)this.h.remove();
                    this.x.a.add(e1);
                    e1.zan(this.x.b);
                    e1.setFailedResult(Status.RESULT_INTERNAL_ERROR);
                }
            }
            else {
                e0 = z00.zaf(e0);
            }
        }
        catch(Throwable throwable0) {
            this.b.unlock();
            throw throwable0;
        }
        this.b.unlock();
        return e0;
    }

    @Override  // com.google.android.gms.common.api.r
    public final h getClient(com.google.android.gms.common.api.c c0) {
        h h0 = (h)this.o.get(c0);
        s.checkNotNull(h0, "Appropriate Api was not requested.");
        return h0;
    }

    @Override  // com.google.android.gms.common.api.r
    public final ConnectionResult getConnectionResult(com.google.android.gms.common.api.j j0) {
        ConnectionResult connectionResult1;
        ConnectionResult connectionResult0;
        this.b.lock();
        try {
            if(!this.isConnected() && !this.i) {
                throw new IllegalStateException("Cannot invoke getConnectionResult unless GoogleApiClient is connected");
            }
            if(!this.o.containsKey(j0.zab())) {
                throw new IllegalArgumentException(j0.zad() + " was never registered with GoogleApiClient");
            }
            connectionResult0 = ((z0)s.checkNotNull(this.d)).zad(j0);
            if(connectionResult0 == null) {
                if(this.i) {
                    connectionResult1 = ConnectionResult.RESULT_SUCCESS;
                }
                else {
                    Log.w("GoogleApiClientImpl", this.a());
                    Log.wtf("GoogleApiClientImpl", j0.zad() + " requested in getConnectionResult is not connected but is not present in the failed  connections map", new Exception());
                    connectionResult1 = new ConnectionResult(8, null);
                }
                goto label_17;
            }
            goto label_19;
        }
        catch(Throwable throwable0) {
        }
        this.b.unlock();
        throw throwable0;
    label_17:
        this.b.unlock();
        return connectionResult1;
    label_19:
        this.b.unlock();
        return connectionResult0;
    }

    @Override  // com.google.android.gms.common.api.r
    public final Context getContext() {
        return this.f;
    }

    @Override  // com.google.android.gms.common.api.r
    public final Looper getLooper() {
        return this.g;
    }

    @Override  // com.google.android.gms.common.api.r
    public final boolean hasApi(com.google.android.gms.common.api.j j0) {
        return this.o.containsKey(j0.zab());
    }

    @Override  // com.google.android.gms.common.api.r
    public final boolean hasConnectedApi(com.google.android.gms.common.api.j j0) {
        if(!this.isConnected()) {
            return false;
        }
        h h0 = (h)this.o.get(j0.zab());
        return h0 != null && h0.isConnected();
    }

    @Override  // com.google.android.gms.common.api.r
    public final boolean isConnected() {
        return this.d != null && this.d.zaw();
    }

    @Override  // com.google.android.gms.common.api.r
    public final boolean isConnecting() {
        return this.d != null && this.d.zax();
    }

    @Override  // com.google.android.gms.common.api.r
    public final boolean isConnectionCallbacksRegistered(p p0) {
        return this.c.zaj(p0);
    }

    @Override  // com.google.android.gms.common.api.r
    public final boolean isConnectionFailedListenerRegistered(q q0) {
        return this.c.zak(q0);
    }

    @Override  // com.google.android.gms.common.api.r
    public final boolean maybeSignIn(v v0) {
        return this.d != null && this.d.zay(v0);
    }

    @Override  // com.google.android.gms.common.api.r
    public final void maybeSignOut() {
        z0 z00 = this.d;
        if(z00 != null) {
            z00.zau();
        }
    }

    @Override  // com.google.android.gms.common.api.r
    public final void reconnect() {
        this.disconnect();
        this.connect();
    }

    @Override  // com.google.android.gms.common.api.r
    public final void registerConnectionCallbacks(p p0) {
        this.c.zaf(p0);
    }

    @Override  // com.google.android.gms.common.api.r
    public final void registerConnectionFailedListener(q q0) {
        this.c.zag(q0);
    }

    @Override  // com.google.android.gms.common.api.r
    public final n registerListener(Object object0) {
        n n0;
        Lock lock0 = this.b;
        lock0.lock();
        try {
            n0 = this.t.zaa(object0, this.g, "NO_TYPE");
        }
        catch(Throwable throwable0) {
            lock0.unlock();
            throw throwable0;
        }
        lock0.unlock();
        return n0;
    }

    @Override  // com.google.android.gms.common.api.r
    public final void stopAutoManage(O o0) {
        t4.j j0 = new t4.j(o0);
        int v = this.e;
        if(v < 0) {
            throw new IllegalStateException("Called stopAutoManage but automatic lifecycle management is not enabled.");
        }
        f1.zaa(j0).zae(v);
    }

    @Override  // com.google.android.gms.common.api.r
    public final void unregisterConnectionCallbacks(p p0) {
        this.c.zah(p0);
    }

    @Override  // com.google.android.gms.common.api.r
    public final void unregisterConnectionFailedListener(q q0) {
        this.c.zai(q0);
    }

    @Override  // t4.x0
    public final void zaa(ConnectionResult connectionResult0) {
        if(!this.m.isPlayServicesPossiblyUpdating(this.f, connectionResult0.getErrorCode())) {
            this.c();
        }
        if(!this.i) {
            this.c.zac(connectionResult0);
            this.c.zaa();
        }
    }

    @Override  // t4.x0
    public final void zab(Bundle bundle0) {
        while(true) {
            LinkedList linkedList0 = this.h;
            if(linkedList0.isEmpty()) {
                break;
            }
            this.execute(((e)linkedList0.remove()));
        }
        this.c.zad(bundle0);
    }

    @Override  // t4.x0
    public final void zac(int v, boolean z) {
        if(v == 1) {
            if(!z && !this.i) {
                this.i = true;
                if(this.n == null) {
                    try {
                        Context context0 = this.f.getApplicationContext();
                        d0 d00 = new d0(this);
                        this.n = this.m.zac(context0, d00);
                    }
                    catch(SecurityException unused_ex) {
                    }
                }
                Message message0 = this.l.obtainMessage(1);
                this.l.sendMessageDelayed(message0, this.j);
                Message message1 = this.l.obtainMessage(2);
                this.l.sendMessageDelayed(message1, this.k);
            }
            v = 1;
        }
        BasePendingResult[] arr_basePendingResult = (BasePendingResult[])this.x.a.toArray(new BasePendingResult[0]);
        for(int v1 = 0; v1 < arr_basePendingResult.length; ++v1) {
            arr_basePendingResult[v1].forceFailureUnlessReady(Y0.zaa);
        }
        this.c.zae(v);
        this.c.zaa();
        if(v == 2) {
            this.e();
        }
    }

    public static int zad(Iterable iterable0, boolean z) {
        boolean z1 = false;
        boolean z2 = false;
        for(Object object0: iterable0) {
            z1 |= ((h)object0).requiresSignIn();
            z2 |= ((h)object0).providesSignIn();
        }
        if(z1) {
            return !z2 || !z ? 1 : 2;
        }
        return 3;
    }

    @Override  // com.google.android.gms.common.api.r
    public final void zao(W0 w00) {
        Lock lock0 = this.b;
        lock0.lock();
        try {
            if(this.w == null) {
                this.w = new HashSet();
            }
            this.w.add(w00);
        }
        catch(Throwable throwable0) {
            lock0.unlock();
            throw throwable0;
        }
        lock0.unlock();
    }

    @Override  // com.google.android.gms.common.api.r
    public final void zap(W0 w00) {
        Lock lock0 = this.b;
        lock0.lock();
        try {
            HashSet hashSet0 = this.w;
            if(hashSet0 == null) {
                goto label_23;
            }
            else if(!hashSet0.remove(w00)) {
                Log.wtf("GoogleApiClientImpl", "Failed to remove pending transform - this may lead to memory leaks!", new Exception());
            }
            else {
                lock0.lock();
                goto label_8;
            }
            goto label_28;
        }
        catch(Throwable throwable0) {
            lock0.unlock();
            throw throwable0;
        }
        try {
        label_8:
            HashSet hashSet1 = this.w;
            if(hashSet1 == null) {
                goto label_18;
            }
            else {
                boolean z = hashSet1.isEmpty();
                goto label_15;
            }
        }
        catch(Throwable throwable1) {
            try {
                lock0.unlock();
                throw throwable1;
            label_15:
                lock0.unlock();
                if(z) {
                    goto label_19;
                label_18:
                    lock0.unlock();
                label_19:
                    z0 z00 = this.d;
                    if(z00 != null) {
                        z00.zat();
                        goto label_28;
                    label_23:
                        Log.wtf("GoogleApiClientImpl", "Attempted to remove pending transform when no transforms are registered.", new Exception());
                    }
                }
                goto label_28;
            }
            catch(Throwable throwable0) {
            }
            lock0.unlock();
            throw throwable0;
        }
    label_28:
        lock0.unlock();
    }
}

