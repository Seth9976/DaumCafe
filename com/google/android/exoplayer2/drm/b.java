package com.google.android.exoplayer2.drm;

import android.os.Handler;
import android.os.Looper;
import h4.z;
import j4.Y;
import j4.n;
import j4.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.d;
import w3.D;
import w3.g;
import w3.j;
import w3.k;
import w3.l;
import w3.p;
import w3.q;
import w3.s;
import w3.x;

public final class b implements p {
    public static final int INITIAL_DRM_REQUEST_RETRY_COUNT = 3;
    public static final int MODE_DOWNLOAD = 2;
    public static final int MODE_PLAYBACK = 0;
    public static final int MODE_QUERY = 1;
    public static final int MODE_RELEASE = 3;
    public static final String PLAYREADY_CUSTOM_DATA_KEY = "PRCustomData";
    public final UUID a;
    public final x b;
    public final D c;
    public final HashMap d;
    public final n e;
    public final boolean f;
    public final int[] g;
    public final boolean h;
    public final l i;
    public final z j;
    public final ArrayList k;
    public final ArrayList l;
    public int m;
    public e n;
    public a o;
    public a p;
    public Looper q;
    public int r;
    public byte[] s;
    public volatile k t;

    @Deprecated
    public b(UUID uUID0, e e0, D d0, HashMap hashMap0) {
        if(hashMap0 == null) {
            hashMap0 = new HashMap();
        }
        this(uUID0, e0, d0, hashMap0, false, 3);
    }

    @Deprecated
    public b(UUID uUID0, e e0, D d0, HashMap hashMap0, boolean z) {
        if(hashMap0 == null) {
            hashMap0 = new HashMap();
        }
        this(uUID0, e0, d0, hashMap0, z, 3);
    }

    @Deprecated
    public b(UUID uUID0, e e0, D d0, HashMap hashMap0, boolean z, int v) {
        s s0 = new s(e0);
        if(hashMap0 == null) {
            hashMap0 = new HashMap();
        }
        h4.s s1 = new h4.s(v);
        this(uUID0, s0, d0, hashMap0, z, new int[0], false, s1);
    }

    public b(UUID uUID0, x x0, D d0, HashMap hashMap0, boolean z, int[] arr_v, boolean z1, z z2) {
        super();
        j4.a.checkNotNull(uUID0);
        j4.a.checkArgument(!r3.k.COMMON_PSSH_UUID.equals(uUID0), "Use C.CLEARKEY_UUID instead");
        this.a = uUID0;
        this.b = x0;
        this.c = d0;
        this.d = hashMap0;
        this.e = new n();
        this.f = z;
        this.g = arr_v;
        this.h = z1;
        this.j = z2;
        this.i = new l(this);
        this.r = 0;
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    public final a a(List list0, boolean z) {
        j4.a.checkNotNull(this.n);
        e e0 = this.n;
        d d0 = new d(this, 12);
        int v = this.r;
        byte[] arr_b = this.s;
        Object object0 = j4.a.checkNotNull(this.q);
        return new a(this.a, e0, this.i, d0, list0, v, ((boolean)(this.h | z)), z, arr_b, this.d, this.c, ((Looper)object0), this.e, this.j);
    }

    @Override  // w3.p
    public w3.n acquirePlaceholderSession(Looper looper0, int v) {
        j4.a.checkState(this.q == null || this.q == looper0);
        this.q = looper0;
        e e0 = (e)j4.a.checkNotNull(this.n);
        Class class0 = e0.getExoMediaCryptoType();
        if((!w3.z.class.equals(class0) || !w3.z.WORKAROUND_DEVICE_NEEDS_KEYS_TO_CONFIGURE_CODEC) && Y.linearSearch(this.g, v) != -1 && e0.getExoMediaCryptoType() != null) {
            if(this.t == null) {
                this.t = new k(this, looper0);
            }
            if(this.o == null) {
                a a0 = this.a(Collections.emptyList(), true);
                this.k.add(a0);
                this.o = a0;
            }
            this.o.acquire();
            return this.o;
        }
        return null;
    }

    @Override  // w3.p
    public w3.n acquireSession(Looper looper0, DrmInitData drmInitData0) {
        ArrayList arrayList0;
        j4.a.checkState(this.q == null || this.q == looper0);
        this.q = looper0;
        if(this.t == null) {
            this.t = new k(this, looper0);
        }
        a a0 = null;
        if(this.s == null) {
            UUID uUID0 = this.a;
            arrayList0 = b.b(drmInitData0, uUID0, false);
            if(arrayList0.isEmpty()) {
                DefaultDrmSessionManager.MissingSchemeDataException defaultDrmSessionManager$MissingSchemeDataException0 = new DefaultDrmSessionManager.MissingSchemeDataException(uUID0, null);
                d d0 = new d(defaultDrmSessionManager$MissingSchemeDataException0, 11);
                this.e.dispatch(d0);
                return new q(new DrmSession.DrmSessionException(defaultDrmSessionManager$MissingSchemeDataException0));
            }
        }
        else {
            arrayList0 = null;
        }
        ArrayList arrayList1 = this.k;
        boolean z = this.f;
        if(z) {
            for(Object object0: arrayList1) {
                a a1 = (a)object0;
                if(Y.areEqual(a1.schemeDatas, arrayList0)) {
                    a0 = a1;
                    break;
                }
                if(false) {
                    break;
                }
            }
        }
        else {
            a0 = this.p;
        }
        if(a0 == null) {
            a0 = this.a(arrayList0, false);
            if(!z) {
                this.p = a0;
            }
            arrayList1.add(a0);
        }
        a0.acquire();
        return a0;
    }

    public final void addListener(Handler handler0, g g0) {
        this.e.addListener(handler0, g0);
    }

    public static ArrayList b(DrmInitData drmInitData0, UUID uUID0, boolean z) {
        ArrayList arrayList0 = new ArrayList(drmInitData0.schemeDataCount);
        for(int v = 0; v < drmInitData0.schemeDataCount; ++v) {
            SchemeData drmInitData$SchemeData0 = drmInitData0.get(v);
            if((drmInitData$SchemeData0.matches(uUID0) || r3.k.CLEARKEY_UUID.equals(uUID0) && drmInitData$SchemeData0.matches(r3.k.COMMON_PSSH_UUID)) && (drmInitData$SchemeData0.data != null || z)) {
                arrayList0.add(drmInitData$SchemeData0);
            }
        }
        return arrayList0;
    }

    @Override  // w3.p
    public boolean canAcquireSession(DrmInitData drmInitData0) {
        if(this.s != null) {
            return true;
        }
        UUID uUID0 = this.a;
        if(b.b(drmInitData0, uUID0, true).isEmpty()) {
            if(drmInitData0.schemeDataCount == 1 && drmInitData0.get(0).matches(r3.k.COMMON_PSSH_UUID)) {
                v.w("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uUID0);
                return drmInitData0.schemeType != null && !"cenc".equals(drmInitData0.schemeType) && ("cbc1".equals(drmInitData0.schemeType) || "cbcs".equals(drmInitData0.schemeType) || "cens".equals(drmInitData0.schemeType)) ? Y.SDK_INT >= 25 : true;
            }
            return false;
        }
        return drmInitData0.schemeType != null && !"cenc".equals(drmInitData0.schemeType) && ("cbc1".equals(drmInitData0.schemeType) || "cbcs".equals(drmInitData0.schemeType) || "cens".equals(drmInitData0.schemeType)) ? Y.SDK_INT >= 25 : true;
    }

    // 去混淆评级： 低(20)
    @Override  // w3.p
    public Class getExoMediaCryptoType(DrmInitData drmInitData0) {
        return this.canAcquireSession(drmInitData0) ? ((e)j4.a.checkNotNull(this.n)).getExoMediaCryptoType() : null;
    }

    @Override  // w3.p
    public final void prepare() {
        int v = this.m;
        this.m = v + 1;
        if(v == 0) {
            j4.a.checkState(this.n == null);
            e e0 = this.b.acquireExoMediaDrm(this.a);
            this.n = e0;
            e0.setOnEventListener(new j(this));
        }
    }

    @Override  // w3.p
    public final void release() {
        int v = this.m - 1;
        this.m = v;
        if(v == 0) {
            ((e)j4.a.checkNotNull(this.n)).release();
            this.n = null;
        }
    }

    public final void removeListener(g g0) {
        this.e.removeListener(g0);
    }

    public void setMode(int v, byte[] arr_b) {
        j4.a.checkState(this.k.isEmpty());
        if(v == 1 || v == 3) {
            j4.a.checkNotNull(arr_b);
        }
        this.r = v;
        this.s = arr_b;
    }
}

