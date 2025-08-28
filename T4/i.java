package t4;

import N4.e;
import N4.k;
import android.app.Application;
import android.content.Context;
import android.os.Handler.Callback;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import androidx.collection.h;
import androidx.compose.ui.contentcapture.a;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import s4.c;
import u4.K;
import u4.l;
import u4.s;
import u4.t;
import u4.v;
import u4.w;
import w4.p;
import y4.j;

public final class i implements Handler.Callback {
    public long b;
    public boolean c;
    public TelemetryData d;
    public w e;
    public final Context f;
    public final c g;
    public final K h;
    public final AtomicInteger i;
    public final AtomicInteger j;
    public final ConcurrentHashMap k;
    public F l;
    public final h m;
    public final h n;
    public final E4.i o;
    public volatile boolean p;
    public static final Status q;
    public static final Object r;
    public static i s;
    public static final Status zaa;

    static {
        i.zaa = new Status(4, "Sign-out occurred while this API call was in progress.");
        i.q = new Status(4, "The user must be signed in to make this API call.");
        i.r = new Object();
    }

    public i(Context context0, Looper looper0, c c0) {
        super();
        this.b = 10000L;
        this.c = false;
        this.i = new AtomicInteger(1);
        this.j = new AtomicInteger(0);
        this.k = new ConcurrentHashMap(5, 0.75f, 1);
        this.l = null;
        this.m = new h();
        this.n = new h();
        this.p = true;
        this.f = context0;
        E4.i i0 = new E4.i(looper0, this);
        this.o = i0;
        this.g = c0;
        this.h = new K(c0);
        if(j.isAuto(context0)) {
            this.p = false;
        }
        i0.sendMessage(i0.obtainMessage(6));
    }

    public final boolean a() {
        if(this.c) {
            return false;
        }
        RootTelemetryConfiguration rootTelemetryConfiguration0 = t.getInstance().getConfig();
        if(rootTelemetryConfiguration0 != null && !rootTelemetryConfiguration0.getMethodInvocationTelemetryEnabled()) {
            return false;
        }
        switch(this.h.zaa(this.f, 203400000)) {
            case -1: 
            case 0: {
                return true;
            }
            default: {
                return false;
            }
        }
    }

    public static Status b(b b0, ConnectionResult connectionResult0) {
        String s = b0.zab();
        String s1 = String.valueOf(connectionResult0);
        return new Status(connectionResult0, a.t(new StringBuilder(String.valueOf(s).length() + 0x3F + s1.length()), "API: ", s, " is not available on this device. Connection failed with: ", s1));
    }

    public final q0 c(n n0) {
        b b0 = n0.getApiKey();
        ConcurrentHashMap concurrentHashMap0 = this.k;
        q0 q00 = (q0)concurrentHashMap0.get(b0);
        if(q00 == null) {
            q00 = new q0(this, n0);
            concurrentHashMap0.put(b0, q00);
        }
        if(q00.zaz()) {
            this.n.add(b0);
        }
        q00.zao();
        return q00;
    }

    public final void d(k k0, int v, n n0) {
        if(v != 0) {
            b b0 = n0.getApiKey();
            e e0 = null;
            if(this.a()) {
                RootTelemetryConfiguration rootTelemetryConfiguration0 = t.getInstance().getConfig();
                if(rootTelemetryConfiguration0 == null) {
                    e0 = new C0(this, v, b0, System.currentTimeMillis(), SystemClock.elapsedRealtime());
                }
                else if(rootTelemetryConfiguration0.getMethodInvocationTelemetryEnabled()) {
                    boolean z = rootTelemetryConfiguration0.getMethodTimingTelemetryEnabled();
                    q0 q00 = (q0)this.k.get(b0);
                    if(q00 == null) {
                        e0 = new C0(this, v, b0, (z ? System.currentTimeMillis() : 0L), (z ? SystemClock.elapsedRealtime() : 0L));
                    }
                    else if(q00.zaf() instanceof u4.h) {
                        u4.h h0 = (u4.h)q00.zaf();
                        if(!h0.hasConnectionInfo() || h0.isConnecting()) {
                            e0 = new C0(this, v, b0, (z ? System.currentTimeMillis() : 0L), (z ? SystemClock.elapsedRealtime() : 0L));
                        }
                        else {
                            ConnectionTelemetryConfiguration connectionTelemetryConfiguration0 = C0.a(q00, h0, v);
                            if(connectionTelemetryConfiguration0 != null) {
                                ++q00.l;
                                boolean z1 = connectionTelemetryConfiguration0.getMethodTimingTelemetryEnabled();
                                e0 = new C0(this, v, b0, (z1 ? System.currentTimeMillis() : 0L), (z1 ? SystemClock.elapsedRealtime() : 0L));
                            }
                        }
                    }
                }
            }
            if(e0 != null) {
                this.o.getClass();
                k0.getTask().addOnCompleteListener(new k0(this.o), e0);
            }
        }
    }

    @Override  // android.os.Handler$Callback
    public final boolean handleMessage(Message message0) {
        Feature feature0;
        int v = message0.what;
        E4.i i0 = this.o;
        ConcurrentHashMap concurrentHashMap0 = this.k;
        Context context0 = this.f;
        long v1 = 300000L;
        q0 q00 = null;
        switch(v) {
            case 1: {
                if(((Boolean)message0.obj).booleanValue()) {
                    v1 = 10000L;
                }
                this.b = v1;
                i0.removeMessages(12);
                for(Object object0: concurrentHashMap0.keySet()) {
                    i0.sendMessageDelayed(i0.obtainMessage(12, ((b)object0)), this.b);
                }
                return true;
            }
            case 2: {
                g1 g10 = (g1)message0.obj;
                for(Object object1: g10.zab()) {
                    b b0 = (b)object1;
                    q0 q01 = (q0)concurrentHashMap0.get(b0);
                    if(q01 == null) {
                        g10.zac(b0, new ConnectionResult(13), null);
                        return true;
                    }
                    if(q01.b.isConnected()) {
                        String s = q01.zaf().getEndpointPackageName();
                        g10.zac(b0, ConnectionResult.RESULT_SUCCESS, s);
                    }
                    else {
                        ConnectionResult connectionResult0 = q01.zad();
                        if(connectionResult0 == null) {
                            q01.zat(g10);
                            q01.zao();
                        }
                        else {
                            g10.zac(b0, connectionResult0, null);
                        }
                    }
                }
                return true;
            }
            case 3: {
                for(Object object2: concurrentHashMap0.values()) {
                    ((q0)object2).zan();
                    ((q0)object2).zao();
                }
                return true;
            }
            case 5: {
                int v3 = message0.arg1;
                ConnectionResult connectionResult1 = (ConnectionResult)message0.obj;
                for(Object object3: concurrentHashMap0.values()) {
                    q0 q03 = (q0)object3;
                    if(q03.zab() == v3) {
                        q00 = q03;
                        break;
                    }
                    if(false) {
                        break;
                    }
                }
                if(q00 != null) {
                    if(connectionResult1.getErrorCode() == 13) {
                        String s1 = this.g.getErrorString(connectionResult1.getErrorCode());
                        String s2 = connectionResult1.getErrorMessage();
                        q00.c(new Status(17, a.t(new StringBuilder(String.valueOf(s1).length() + 69 + String.valueOf(s2).length()), "Error resolution was canceled by the user, original error message: ", s1, ": ", s2)));
                        return true;
                    }
                    q00.c(i.b(q00.c, connectionResult1));
                    return true;
                }
                Log.wtf("GoogleApiManager", "Could not find API instance " + v3 + " while trying to fail enqueued calls.", new Exception());
                return true;
            }
            case 6: {
                if(context0.getApplicationContext() instanceof Application) {
                    d.initialize(((Application)context0.getApplicationContext()));
                    d.getInstance().addListener(new l0(this));
                    if(!d.getInstance().readCurrentStateIfPossible(true)) {
                        this.b = 300000L;
                        return true;
                    }
                }
                break;
            }
            case 7: {
                this.c(((n)message0.obj));
                return true;
            }
            case 9: {
                if(concurrentHashMap0.containsKey(message0.obj)) {
                    ((q0)concurrentHashMap0.get(message0.obj)).zau();
                    return true;
                }
                break;
            }
            case 10: {
                h h0 = this.n;
                for(Object object4: h0) {
                    q0 q04 = (q0)concurrentHashMap0.remove(((b)object4));
                    if(q04 != null) {
                        q04.zav();
                    }
                }
                h0.clear();
                return true;
            }
            case 11: {
                if(concurrentHashMap0.containsKey(message0.obj)) {
                    ((q0)concurrentHashMap0.get(message0.obj)).zaw();
                    return true;
                }
                break;
            }
            case 12: {
                if(concurrentHashMap0.containsKey(message0.obj)) {
                    ((q0)concurrentHashMap0.get(message0.obj)).zaA();
                    return true;
                }
                break;
            }
            case 4: 
            case 8: 
            case 13: {
                G0 g00 = (G0)message0.obj;
                q0 q02 = (q0)concurrentHashMap0.get(g00.zac.getApiKey());
                if(q02 == null) {
                    q02 = this.c(g00.zac);
                }
                if(q02.zaz() && this.j.get() != g00.zab) {
                    g00.zaa.zad(i.zaa);
                    q02.zav();
                    return true;
                }
                q02.zap(g00.zaa);
                return true;
            }
            case 14: {
                G g0 = (G)message0.obj;
                b b1 = g0.zaa();
                if(!concurrentHashMap0.containsKey(b1)) {
                    g0.zab().setResult(Boolean.FALSE);
                    return true;
                }
                g0.zab().setResult(Boolean.valueOf(((q0)concurrentHashMap0.get(b1)).k(false)));
                return true;
            }
            case 15: {
                r0 r00 = (r0)message0.obj;
                if(concurrentHashMap0.containsKey(r00.a)) {
                    q0 q05 = (q0)concurrentHashMap0.get(r00.a);
                    if(q05.j.contains(r00) && !q05.i) {
                        if(!q05.b.isConnected()) {
                            q05.zao();
                            return true;
                        }
                        q05.e();
                        return true;
                    }
                }
                break;
            }
            case 16: {
                r0 r01 = (r0)message0.obj;
                if(concurrentHashMap0.containsKey(r01.a)) {
                    q0 q06 = (q0)concurrentHashMap0.get(r01.a);
                    if(q06.j.remove(r01)) {
                        q06.m.o.removeMessages(15, r01);
                        q06.m.o.removeMessages(16, r01);
                        LinkedList linkedList0 = q06.a;
                        ArrayList arrayList0 = new ArrayList(linkedList0.size());
                        Iterator iterator5 = linkedList0.iterator();
                        while(true) {
                            boolean z = iterator5.hasNext();
                            feature0 = r01.b;
                            if(!z) {
                                break;
                            }
                            Object object5 = iterator5.next();
                            d1 d10 = (d1)object5;
                            if(d10 instanceof y0) {
                                Feature[] arr_feature = ((y0)d10).zab(q06);
                                if(arr_feature != null && y4.b.contains(arr_feature, feature0)) {
                                    arrayList0.add(d10);
                                }
                            }
                        }
                        int v4 = arrayList0.size();
                        for(int v2 = 0; v2 < v4; ++v2) {
                            d1 d11 = (d1)arrayList0.get(v2);
                            linkedList0.remove(d11);
                            d11.zae(new UnsupportedApiCallException(feature0));
                        }
                        return true;
                    }
                }
                break;
            }
            case 17: {
                TelemetryData telemetryData0 = this.d;
                if(telemetryData0 != null) {
                    if(telemetryData0.zaa() > 0 || this.a()) {
                        if(this.e == null) {
                            this.e = v.getClient(context0);
                        }
                        ((p)this.e).log(telemetryData0);
                    }
                    this.d = null;
                    return true;
                }
                break;
            }
            case 18: {
                D0 d00 = (D0)message0.obj;
                MethodInvocation methodInvocation0 = d00.a;
                int v5 = d00.b;
                if(Long.compare(d00.c, 0L) == 0) {
                    TelemetryData telemetryData1 = new TelemetryData(v5, Arrays.asList(new MethodInvocation[]{methodInvocation0}));
                    if(this.e == null) {
                        this.e = v.getClient(context0);
                    }
                    ((p)this.e).log(telemetryData1);
                    return true;
                }
                TelemetryData telemetryData2 = this.d;
                if(telemetryData2 != null) {
                    List list0 = telemetryData2.zab();
                    if(telemetryData2.zaa() != v5 || list0 != null && list0.size() >= d00.d) {
                        i0.removeMessages(17);
                        TelemetryData telemetryData3 = this.d;
                        if(telemetryData3 != null) {
                            if(telemetryData3.zaa() > 0 || this.a()) {
                                if(this.e == null) {
                                    this.e = v.getClient(context0);
                                }
                                ((p)this.e).log(telemetryData3);
                            }
                            this.d = null;
                        }
                    }
                    else {
                        this.d.zac(methodInvocation0);
                    }
                }
                if(this.d == null) {
                    ArrayList arrayList1 = new ArrayList();
                    arrayList1.add(methodInvocation0);
                    this.d = new TelemetryData(v5, arrayList1);
                    i0.sendMessageDelayed(i0.obtainMessage(17), d00.c);
                    return true;
                }
                break;
            }
            case 19: {
                this.c = false;
                return true;
            }
            default: {
                Log.w("GoogleApiManager", "Unknown message id: " + v);
                return false;
            }
        }
        return true;
    }

    public static void reportSignOut() {
        Object object0 = i.r;
        __monitor_enter(object0);
        try {
            i i0 = i.s;
            if(i0 != null) {
                i0.j.incrementAndGet();
                Message message0 = i0.o.obtainMessage(10);
                i0.o.sendMessageAtFrontOfQueue(message0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public final void zaA() {
        Message message0 = this.o.obtainMessage(3);
        this.o.sendMessage(message0);
    }

    public final void zaB(n n0) {
        Message message0 = this.o.obtainMessage(7, n0);
        this.o.sendMessage(message0);
    }

    public final void zaC(F f0) {
        Object object0 = i.r;
        __monitor_enter(object0);
        try {
            if(this.l != f0) {
                this.l = f0;
                this.m.clear();
            }
            this.m.addAll(f0.g);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public final int zaa() {
        return this.i.getAndIncrement();
    }

    public static i zal() {
        Object object0 = i.r;
        __monitor_enter(object0);
        try {
            s.checkNotNull(i.s, "Must guarantee manager is non-null before using getInstance");
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return i.s;
    }

    public static i zam(Context context0) {
        Object object0 = i.r;
        __monitor_enter(object0);
        try {
            if(i.s == null) {
                Looper looper0 = l.getOrStartHandlerThread().getLooper();
                i.s = new i(context0.getApplicationContext(), looper0, c.getInstance());
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return i.s;
    }

    public final N4.j zao(Iterable iterable0) {
        g1 g10 = new g1(iterable0);
        Message message0 = this.o.obtainMessage(2, g10);
        this.o.sendMessage(message0);
        return g10.zaa();
    }

    public final N4.j zap(n n0) {
        G g0 = new G(n0.getApiKey());
        Message message0 = this.o.obtainMessage(14, g0);
        this.o.sendMessage(message0);
        return g0.zab().getTask();
    }

    public final N4.j zaq(n n0, r r0, A a0, Runnable runnable0) {
        k k0 = new k();
        this.d(k0, r0.zaa(), n0);
        G0 g00 = new G0(new a1(new H0(r0, a0, runnable0), k0), this.j.get(), n0);
        Message message0 = this.o.obtainMessage(8, g00);
        this.o.sendMessage(message0);
        return k0.getTask();
    }

    public final N4.j zar(n n0, t4.l l0, int v) {
        k k0 = new k();
        this.d(k0, v, n0);
        G0 g00 = new G0(new c1(l0, k0), this.j.get(), n0);
        Message message0 = this.o.obtainMessage(13, g00);
        this.o.sendMessage(message0);
        return k0.getTask();
    }

    public final void zaw(n n0, int v, t4.e e0) {
        G0 g00 = new G0(new Z0(v, e0), this.j.get(), n0);
        Message message0 = this.o.obtainMessage(4, g00);
        this.o.sendMessage(message0);
    }

    public final void zax(n n0, int v, z z0, k k0, t4.w w0) {
        this.d(k0, z0.zaa(), n0);
        G0 g00 = new G0(new b1(v, z0, k0, w0), this.j.get(), n0);
        Message message0 = this.o.obtainMessage(4, g00);
        this.o.sendMessage(message0);
    }

    public final void zaz(ConnectionResult connectionResult0, int v) {
        if(!this.g.zah(this.f, connectionResult0, v)) {
            Message message0 = this.o.obtainMessage(5, v, 0, connectionResult0);
            this.o.sendMessage(message0);
        }
    }
}

