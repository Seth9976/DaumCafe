package com.google.android.exoplayer2.drm;

import android.media.NotProvisionedException;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.glance.session.m;
import h4.z;
import j4.v;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import r3.k;
import w3.D;
import w3.E;
import w3.b;
import w3.c;
import w3.d;
import w3.f;
import w3.l;
import w3.n;
import w3.r;
import w3.t;
import w3.y;

public final class a implements n {
    public final e a;
    public final b b;
    public final c c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final j4.n h;
    public final z i;
    public final D j;
    public final UUID k;
    public final f l;
    public int m;
    public int n;
    public HandlerThread o;
    public d p;
    public r q;
    public DrmSession.DrmSessionException r;
    public byte[] s;
    public final List schemeDatas;
    public byte[] t;
    public t u;
    public y v;

    public a(UUID uUID0, e e0, b b0, c c0, List list0, int v, boolean z, boolean z1, byte[] arr_b, HashMap hashMap0, D d0, Looper looper0, j4.n n0, z z2) {
        super();
        if(v == 1 || v == 3) {
            j4.a.checkNotNull(arr_b);
        }
        this.k = uUID0;
        this.b = b0;
        this.c = c0;
        this.a = e0;
        this.d = v;
        this.e = z;
        this.f = z1;
        if(arr_b == null) {
            this.schemeDatas = Collections.unmodifiableList(((List)j4.a.checkNotNull(list0)));
        }
        else {
            this.t = arr_b;
            this.schemeDatas = null;
        }
        this.g = hashMap0;
        this.j = d0;
        this.h = n0;
        this.i = z2;
        this.m = 2;
        this.l = new f(this, looper0);
    }

    public final void a(boolean z) {
        long v1;
        if(this.f) {
            return;
        }
        byte[] arr_b = this.s;
        int v = this.d;
        switch(v) {
            case 0: 
            case 1: {
                if(this.t == null) {
                    this.d(arr_b, 1, z);
                    return;
                }
                if(this.m == 4 || this.e()) {
                    if(k.WIDEVINE_UUID.equals(this.k)) {
                        Pair pair0 = (Pair)j4.a.checkNotNull(E.getLicenseDurationRemainingSec(this));
                        v1 = Math.min(((long)(((Long)pair0.first))), ((long)(((Long)pair0.second))));
                    }
                    else {
                        v1 = 0x7FFFFFFFFFFFFFFFL;
                    }
                    if(v == 0 && v1 <= 60L) {
                        v.d("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + v1);
                        this.d(arr_b, 2, z);
                        return;
                    }
                    if(v1 <= 0L) {
                        this.b(new KeysExpiredException());
                        return;
                    }
                    this.m = 4;
                    m m0 = new m(28);
                    this.h.dispatch(m0);
                    return;
                }
                break;
            }
            case 2: {
                if(this.t == null || this.e()) {
                    this.d(arr_b, 2, z);
                    return;
                }
                break;
            }
            default: {
                if(v == 3) {
                    j4.a.checkNotNull(this.t);
                    j4.a.checkNotNull(this.s);
                    if(this.e()) {
                        this.d(this.t, 3, z);
                    }
                }
            }
        }
    }

    @Override  // w3.n
    public void acquire() {
        boolean z = false;
        j4.a.checkState(this.n >= 0);
        int v = this.n + 1;
        this.n = v;
        if(v == 1) {
            if(this.m == 2) {
                z = true;
            }
            j4.a.checkState(z);
            HandlerThread handlerThread0 = new HandlerThread("DrmRequestHandler");
            this.o = handlerThread0;
            handlerThread0.start();
            this.p = new d(this, this.o.getLooper());
            if(this.c(true)) {
                this.a(true);
            }
        }
    }

    public final void b(Exception exception0) {
        this.r = new DrmSession.DrmSessionException(exception0);
        net.daum.android.cafe.v5.presentation.screen.ocafe.profile.d d0 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.d(exception0, 10);
        this.h.dispatch(d0);
        if(this.m != 4) {
            this.m = 1;
        }
    }

    public final boolean c(boolean z) {
        e e0 = this.a;
        if(this.m == 3 || this.m == 4) {
            return true;
        }
        try {
            byte[] arr_b = e0.openSession();
            this.s = arr_b;
            this.q = e0.createMediaCrypto(arr_b);
            m m0 = new m(27);
            this.h.dispatch(m0);
            this.m = 3;
            j4.a.checkNotNull(this.s);
            return true;
        }
        catch(NotProvisionedException notProvisionedException0) {
            if(z) {
                ((l)this.b).provisionRequired(this);
                return false;
            }
            this.b(notProvisionedException0);
            return false;
        }
        catch(Exception exception0) {
            this.b(exception0);
            return false;
        }
    }

    public final void d(byte[] arr_b, int v, boolean z) {
        try {
            this.u = this.a.getKeyRequest(arr_b, this.schemeDatas, v, this.g);
            d d0 = this.p;
            Object object0 = j4.a.checkNotNull(this.u);
            d0.getClass();
            d0.obtainMessage(1, new w3.e(z, SystemClock.elapsedRealtime(), object0)).sendToTarget();
        }
        catch(Exception exception0) {
            if(exception0 instanceof NotProvisionedException) {
                ((l)this.b).provisionRequired(this);
                return;
            }
            this.b(exception0);
        }
    }

    public final boolean e() {
        try {
            this.a.restoreKeys(this.s, this.t);
            return true;
        }
        catch(Exception exception0) {
            v.e("DefaultDrmSession", "Error trying to restore keys.", exception0);
            this.b(exception0);
            return false;
        }
    }

    @Override  // w3.n
    public final DrmSession.DrmSessionException getError() {
        return this.m == 1 ? this.r : null;
    }

    @Override  // w3.n
    public final r getMediaCrypto() {
        return this.q;
    }

    @Override  // w3.n
    public byte[] getOfflineLicenseKeySetId() {
        return this.t;
    }

    @Override  // w3.n
    public final int getState() {
        return this.m;
    }

    public boolean hasSessionId(byte[] arr_b) {
        return Arrays.equals(this.s, arr_b);
    }

    public void onMediaDrmEvent(int v) {
        if(v == 2 && this.d == 0 && this.m == 4) {
            this.a(false);
        }
    }

    public void onProvisionCompleted() {
        if(this.c(false)) {
            this.a(true);
        }
    }

    public void onProvisionError(Exception exception0) {
        this.b(exception0);
    }

    @Override  // w3.n
    public boolean playClearSamplesWithoutKeys() {
        return this.e;
    }

    public void provision() {
        this.v = this.a.getProvisionRequest();
        d d0 = this.p;
        Object object0 = j4.a.checkNotNull(this.v);
        d0.getClass();
        d0.obtainMessage(0, new w3.e(true, SystemClock.elapsedRealtime(), object0)).sendToTarget();
    }

    @Override  // w3.n
    public Map queryKeyStatus() {
        return this.s == null ? null : this.a.queryKeyStatus(this.s);
    }

    @Override  // w3.n
    public void release() {
        int v = this.n - 1;
        this.n = v;
        if(v == 0) {
            this.m = 0;
            this.l.removeCallbacksAndMessages(null);
            this.p.removeCallbacksAndMessages(null);
            this.p = null;
            this.o.quit();
            this.o = null;
            this.q = null;
            this.r = null;
            this.u = null;
            this.v = null;
            byte[] arr_b = this.s;
            if(arr_b != null) {
                this.a.closeSession(arr_b);
                this.s = null;
                m m0 = new m(26);
                this.h.dispatch(m0);
            }
            ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.d)this.c).onSessionReleased(this);
        }
    }
}

