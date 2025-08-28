package t4;

import N4.k;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import androidx.collection.f;
import androidx.compose.ui.contentcapture.a;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.q;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import u4.r;
import u4.s;

public final class q0 implements p, q, m1 {
    public final LinkedList a;
    public final h b;
    public final b c;
    public final E d;
    public final HashSet e;
    public final HashMap f;
    public final int g;
    public final Q0 h;
    public boolean i;
    public final ArrayList j;
    public ConnectionResult k;
    public int l;
    public final i m;

    public q0(i i0, n n0) {
        this.m = i0;
        super();
        this.a = new LinkedList();
        this.e = new HashSet();
        this.f = new HashMap();
        this.j = new ArrayList();
        this.k = null;
        this.l = 0;
        h h0 = n0.zab(i0.o.getLooper(), this);
        this.b = h0;
        this.c = n0.getApiKey();
        this.d = new E();
        this.g = n0.zaa();
        if(h0.requiresSignIn()) {
            this.h = n0.zac(i0.f, i0.o);
            return;
        }
        this.h = null;
    }

    public final Feature a(Feature[] arr_feature) {
        if(arr_feature != null && arr_feature.length != 0) {
            Feature[] arr_feature1 = this.b.getAvailableFeatures();
            int v = 0;
            if(arr_feature1 == null) {
                arr_feature1 = new Feature[0];
            }
            f f0 = new f(arr_feature1.length);
            for(int v1 = 0; v1 < arr_feature1.length; ++v1) {
                Feature feature0 = arr_feature1[v1];
                f0.put(feature0.getName(), feature0.getVersion());
            }
            while(v < arr_feature.length) {
                Feature feature1 = arr_feature[v];
                Long long0 = (Long)f0.get(feature1.getName());
                if(long0 != null && ((long)long0) >= feature1.getVersion()) {
                    ++v;
                    continue;
                }
                return feature1;
            }
        }
        return null;
    }

    public final void b(ConnectionResult connectionResult0) {
        HashSet hashSet0 = this.e;
        for(Object object0: hashSet0) {
            String s = r.equal(connectionResult0, ConnectionResult.RESULT_SUCCESS) ? this.b.getEndpointPackageName() : null;
            ((g1)object0).zac(this.c, connectionResult0, s);
        }
        hashSet0.clear();
    }

    public final void c(Status status0) {
        s.checkHandlerThread(this.m.o);
        this.d(status0, null, false);
    }

    public final void d(Status status0, Exception exception0, boolean z) {
        s.checkHandlerThread(this.m.o);
        if((status0 == null ? 1 : 0) == (exception0 == null ? 1 : 0)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator iterator0 = this.a.iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            d1 d10 = (d1)object0;
            if(!z || d10.zac == 2) {
                if(status0 == null) {
                    d10.zae(exception0);
                }
                else {
                    d10.zad(status0);
                }
                iterator0.remove();
            }
        }
    }

    public final void e() {
        LinkedList linkedList0 = this.a;
        ArrayList arrayList0 = new ArrayList(linkedList0);
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            d1 d10 = (d1)arrayList0.get(v1);
            if(!this.b.isConnected()) {
                break;
            }
            if(this.i(d10)) {
                linkedList0.remove(d10);
            }
        }
    }

    public final void f() {
        h h0 = this.b;
        this.zan();
        this.b(ConnectionResult.RESULT_SUCCESS);
        if(this.i) {
            this.m.o.removeMessages(11, this.c);
            this.m.o.removeMessages(9, this.c);
            this.i = false;
        }
        Iterator iterator0 = this.f.values().iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            H0 h00 = (H0)object0;
            if(this.a(h00.zaa.getRequiredFeatures()) == null) {
                try {
                    k k0 = new k();
                    ((J0)h00.zaa).e.a.accept(h0, k0);
                }
                catch(DeadObjectException unused_ex) {
                    this.onConnectionSuspended(3);
                    h0.disconnect("DeadObjectException thrown while calling register listener method.");
                    break;
                }
                catch(RemoteException unused_ex) {
                    iterator0.remove();
                }
            }
            else {
                iterator0.remove();
            }
        }
        this.e();
        this.h();
    }

    public final void g(int v) {
        this.zan();
        this.i = true;
        String s = this.b.getLastDisconnectMessage();
        E e0 = this.d;
        e0.getClass();
        StringBuilder stringBuilder0 = new StringBuilder("The connection to Google Play services was lost");
        if(v == 1) {
            stringBuilder0.append(" due to service disconnection.");
        }
        else if(v == 3) {
            stringBuilder0.append(" due to dead object exception.");
        }
        if(s != null) {
            stringBuilder0.append(" Last reason for disconnect: ");
            stringBuilder0.append(s);
        }
        e0.a(true, new Status(20, stringBuilder0.toString()));
        Message message0 = Message.obtain(this.m.o, 9, this.c);
        this.m.o.sendMessageDelayed(message0, 5000L);
        Message message1 = Message.obtain(this.m.o, 11, this.c);
        this.m.o.sendMessageDelayed(message1, 120000L);
        this.m.h.zac();
        for(Object object0: this.f.values()) {
            ((H0)object0).zac.run();
        }
    }

    public final void h() {
        this.m.o.removeMessages(12, this.c);
        Message message0 = this.m.o.obtainMessage(12, this.c);
        this.m.o.sendMessageDelayed(message0, this.m.b);
    }

    public final boolean i(d1 d10) {
        if(!(d10 instanceof y0)) {
            boolean z = this.zaz();
            d10.zag(this.d, z);
            try {
                d10.zaf(this);
            }
            catch(DeadObjectException unused_ex) {
                this.onConnectionSuspended(1);
                this.b.disconnect("DeadObjectException thrown while running ApiCallRunner.");
            }
            return true;
        }
        Feature feature0 = this.a(((y0)d10).zab(this));
        if(feature0 == null) {
            boolean z1 = this.zaz();
            d10.zag(this.d, z1);
            try {
                d10.zaf(this);
            }
            catch(DeadObjectException unused_ex) {
                this.onConnectionSuspended(1);
                this.b.disconnect("DeadObjectException thrown while running ApiCallRunner.");
            }
            return true;
        }
        String s = this.b.getClass().getName();
        String s1 = feature0.getName();
        long v = feature0.getVersion();
        StringBuilder stringBuilder0 = new StringBuilder(s.length() + 77 + String.valueOf(s1).length());
        z.z(stringBuilder0, s, " could not execute call because it requires feature (", s1, ", ");
        stringBuilder0.append(v);
        stringBuilder0.append(").");
        Log.w("GoogleApiManager", stringBuilder0.toString());
        if(this.m.p && ((y0)d10).zaa(this)) {
            r0 r00 = new r0(this.c, feature0);
            int v1 = this.j.indexOf(r00);
            if(v1 >= 0) {
                r0 r01 = (r0)this.j.get(v1);
                this.m.o.removeMessages(15, r01);
                Message message0 = Message.obtain(this.m.o, 15, r01);
                this.m.getClass();
                this.m.o.sendMessageDelayed(message0, 5000L);
                return false;
            }
            this.j.add(r00);
            Message message1 = Message.obtain(this.m.o, 15, r00);
            this.m.getClass();
            this.m.o.sendMessageDelayed(message1, 5000L);
            Message message2 = Message.obtain(this.m.o, 16, r00);
            this.m.getClass();
            this.m.o.sendMessageDelayed(message2, 120000L);
            ConnectionResult connectionResult0 = new ConnectionResult(2, null);
            if(!this.j(connectionResult0)) {
                this.m.g.zah(this.m.f, connectionResult0, this.g);
            }
            return false;
        }
        ((y0)d10).zae(new UnsupportedApiCallException(feature0));
        return true;
    }

    public final boolean j(ConnectionResult connectionResult0) {
        Object object0 = i.r;
        __monitor_enter(object0);
        try {
            if(this.m.l != null && this.m.m.contains(this.c)) {
                this.m.l.zah(connectionResult0, this.g);
                goto label_8;
            }
            goto label_10;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_8:
        __monitor_exit(object0);
        return true;
    label_10:
        __monitor_exit(object0);
        return false;
    }

    public final boolean k(boolean z) {
        s.checkHandlerThread(this.m.o);
        h h0 = this.b;
        if(h0.isConnected() && this.f.size() == 0) {
            if(this.d.a.isEmpty() && this.d.b.isEmpty()) {
                h0.disconnect("Timing out service connection.");
                return true;
            }
            if(z) {
                this.h();
            }
        }
        return false;
    }

    @Override  // com.google.android.gms.common.api.p, t4.m1
    public final void onConnected(Bundle bundle0) {
        Looper looper0 = Looper.myLooper();
        i i0 = this.m;
        if(looper0 == i0.o.getLooper()) {
            this.f();
            return;
        }
        m0 m00 = new m0(this);
        i0.o.post(m00);
    }

    @Override  // com.google.android.gms.common.api.q
    public final void onConnectionFailed(ConnectionResult connectionResult0) {
        this.zar(connectionResult0, null);
    }

    @Override  // com.google.android.gms.common.api.p, t4.m1
    public final void onConnectionSuspended(int v) {
        Looper looper0 = Looper.myLooper();
        i i0 = this.m;
        if(looper0 == i0.o.getLooper()) {
            this.g(v);
            return;
        }
        n0 n00 = new n0(this, v);
        i0.o.post(n00);
    }

    public final boolean zaA() {
        return this.k(true);
    }

    @Override  // t4.m1
    public final void zaa(ConnectionResult connectionResult0, j j0, boolean z) {
        throw null;
    }

    public final int zab() {
        return this.g;
    }

    public final ConnectionResult zad() {
        s.checkHandlerThread(this.m.o);
        return this.k;
    }

    public final h zaf() {
        return this.b;
    }

    public final Map zah() {
        return this.f;
    }

    public final void zan() {
        s.checkHandlerThread(this.m.o);
        this.k = null;
    }

    public final void zao() {
        i i0 = this.m;
        s.checkHandlerThread(i0.o);
        h h0 = this.b;
        if(!h0.isConnected() && !h0.isConnecting()) {
            try {
                int v = i0.h.zab(i0.f, h0);
                if(v != 0) {
                    ConnectionResult connectionResult0 = new ConnectionResult(v, null);
                    Log.w("GoogleApiManager", "The service for " + h0.getClass().getName() + " is not available: " + connectionResult0.toString());
                    this.zar(connectionResult0, null);
                    return;
                }
            }
            catch(IllegalStateException illegalStateException0) {
                this.zar(new ConnectionResult(10), illegalStateException0);
                return;
            }
            t0 t00 = new t0(i0, h0, this.c);
            if(h0.requiresSignIn()) {
                ((Q0)s.checkNotNull(this.h)).zae(t00);
            }
            try {
                h0.connect(t00);
            }
            catch(SecurityException securityException0) {
                this.zar(new ConnectionResult(10), securityException0);
            }
        }
    }

    public final void zap(d1 d10) {
        s.checkHandlerThread(this.m.o);
        boolean z = this.b.isConnected();
        LinkedList linkedList0 = this.a;
        if(z) {
            if(this.i(d10)) {
                this.h();
                return;
            }
            linkedList0.add(d10);
            return;
        }
        linkedList0.add(d10);
        if(this.k != null && this.k.hasResolution()) {
            this.zar(this.k, null);
            return;
        }
        this.zao();
    }

    public final void zar(ConnectionResult connectionResult0, Exception exception0) {
        s.checkHandlerThread(this.m.o);
        Q0 q00 = this.h;
        if(q00 != null) {
            q00.zaf();
        }
        this.zan();
        this.m.h.zac();
        this.b(connectionResult0);
        if(this.b instanceof w4.q && connectionResult0.getErrorCode() != 24) {
            this.m.c = true;
            Message message0 = this.m.o.obtainMessage(19);
            this.m.o.sendMessageDelayed(message0, 300000L);
        }
        if(connectionResult0.getErrorCode() == 4) {
            this.c(i.q);
            return;
        }
        if(this.a.isEmpty()) {
            this.k = connectionResult0;
            return;
        }
        if(exception0 != null) {
            s.checkHandlerThread(this.m.o);
            this.d(null, exception0, false);
            return;
        }
        if(this.m.p) {
            this.d(i.b(this.c, connectionResult0), null, true);
            if(this.a.isEmpty()) {
                return;
            }
            if(this.j(connectionResult0)) {
                return;
            }
            if(!this.m.g.zah(this.m.f, connectionResult0, this.g)) {
                if(connectionResult0.getErrorCode() == 18) {
                    this.i = true;
                }
                if(this.i) {
                    Message message1 = Message.obtain(this.m.o, 9, this.c);
                    this.m.getClass();
                    this.m.o.sendMessageDelayed(message1, 5000L);
                    return;
                }
                this.c(i.b(this.c, connectionResult0));
            }
            return;
        }
        this.c(i.b(this.c, connectionResult0));
    }

    public final void zas(ConnectionResult connectionResult0) {
        s.checkHandlerThread(this.m.o);
        String s = this.b.getClass().getName();
        String s1 = String.valueOf(connectionResult0);
        String s2 = a.t(new StringBuilder(s.length() + 25 + s1.length()), "onSignInFailed for ", s, " with ", s1);
        this.b.disconnect(s2);
        this.zar(connectionResult0, null);
    }

    public final void zat(g1 g10) {
        s.checkHandlerThread(this.m.o);
        this.e.add(g10);
    }

    public final void zau() {
        s.checkHandlerThread(this.m.o);
        if(this.i) {
            this.zao();
        }
    }

    public final void zav() {
        s.checkHandlerThread(this.m.o);
        this.c(i.zaa);
        this.d.zaf();
        l[] arr_l = (l[])this.f.keySet().toArray(new l[0]);
        for(int v = 0; v < arr_l.length; ++v) {
            this.zap(new c1(arr_l[v], new k()));
        }
        this.b(new ConnectionResult(4));
        h h0 = this.b;
        if(h0.isConnected()) {
            h0.onUserSignOut(new p0(this));
        }
    }

    public final void zaw() {
        i i0 = this.m;
        s.checkHandlerThread(i0.o);
        if(this.i) {
            i0.o.removeMessages(11, this.c);
            i0.o.removeMessages(9, this.c);
            this.i = false;
            this.c((i0.g.isGooglePlayServicesAvailable(i0.f) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error.")));
            this.b.disconnect("Timing out connection while resuming.");
        }
    }

    public final boolean zaz() {
        return this.b.requiresSignIn();
    }
}

