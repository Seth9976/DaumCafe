package h4;

import android.content.Context;
import android.os.Handler;
import android.util.SparseArray;
import j4.L;
import j4.Y;
import j4.a;
import j4.n;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class p implements N, d {
    public static final Map DEFAULT_INITIAL_BITRATE_COUNTRY_GROUPS = null;
    public static final long DEFAULT_INITIAL_BITRATE_ESTIMATE = 1000000L;
    public static final long[] DEFAULT_INITIAL_BITRATE_ESTIMATES_2G = null;
    public static final long[] DEFAULT_INITIAL_BITRATE_ESTIMATES_3G = null;
    public static final long[] DEFAULT_INITIAL_BITRATE_ESTIMATES_4G = null;
    public static final long[] DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI = null;
    public static final int DEFAULT_SLIDING_WINDOW_MAX_WEIGHT = 2000;
    public final Context a;
    public final SparseArray b;
    public final n c;
    public final L d;
    public final j4.d e;
    public int f;
    public long g;
    public long h;
    public int i;
    public long j;
    public long k;
    public long l;
    public long m;
    public boolean n;
    public int o;
    public static p p;

    static {
        HashMap hashMap0 = new HashMap();
        hashMap0.put("AD", new int[]{0, 2, 0, 0});
        hashMap0.put("AE", new int[]{2, 4, 4, 4});
        hashMap0.put("AF", new int[]{4, 4, 3, 3});
        hashMap0.put("AG", new int[]{4, 2, 2, 3});
        hashMap0.put("AI", new int[]{0, 3, 2, 4});
        hashMap0.put("AL", new int[]{1, 2, 0, 1});
        hashMap0.put("AM", new int[]{2, 2, 1, 2});
        hashMap0.put("AO", new int[]{3, 4, 3, 1});
        hashMap0.put("AQ", new int[]{4, 2, 2, 2});
        hashMap0.put("AR", new int[]{2, 3, 1, 2});
        hashMap0.put("AS", new int[]{2, 2, 4, 2});
        hashMap0.put("AT", new int[]{0, 3, 0, 0});
        hashMap0.put("AU", new int[]{0, 2, 0, 1});
        hashMap0.put("AW", new int[]{1, 1, 2, 4});
        hashMap0.put("AX", new int[]{0, 1, 0, 0});
        hashMap0.put("AZ", new int[]{3, 3, 3, 3});
        hashMap0.put("BA", new int[]{1, 1, 0, 1});
        hashMap0.put("BB", new int[]{0, 3, 0, 0});
        hashMap0.put("BD", new int[]{2, 0, 4, 3});
        hashMap0.put("BE", new int[]{0, 1, 2, 3});
        hashMap0.put("BF", new int[]{4, 4, 4, 1});
        hashMap0.put("BG", new int[]{0, 1, 0, 0});
        hashMap0.put("BH", new int[]{1, 0, 3, 4});
        hashMap0.put("BI", new int[]{4, 4, 4, 4});
        hashMap0.put("BJ", new int[]{4, 4, 3, 4});
        hashMap0.put("BL", new int[]{1, 0, 4, 3});
        hashMap0.put("BM", new int[]{0, 1, 0, 0});
        hashMap0.put("BN", new int[]{4, 0, 2, 4});
        hashMap0.put("BO", new int[]{1, 3, 3, 3});
        hashMap0.put("BQ", new int[]{1, 0, 1, 0});
        hashMap0.put("BR", new int[]{2, 4, 3, 1});
        hashMap0.put("BS", new int[]{3, 1, 1, 3});
        hashMap0.put("BT", new int[]{3, 0, 3, 1});
        hashMap0.put("BW", new int[]{3, 4, 3, 3});
        hashMap0.put("BY", new int[]{0, 1, 1, 1});
        hashMap0.put("BZ", new int[]{1, 3, 2, 1});
        hashMap0.put("CA", new int[]{0, 3, 2, 2});
        hashMap0.put("CD", new int[]{3, 4, 2, 2});
        hashMap0.put("CF", new int[]{4, 3, 2, 2});
        hashMap0.put("CG", new int[]{3, 4, 1, 1});
        hashMap0.put("CH", new int[]{0, 0, 0, 0});
        hashMap0.put("CI", new int[]{3, 4, 3, 3});
        hashMap0.put("CK", new int[]{2, 0, 1, 0});
        hashMap0.put("CL", new int[]{1, 2, 2, 3});
        hashMap0.put("CM", new int[]{3, 4, 3, 2});
        hashMap0.put("CN", new int[]{1, 0, 1, 1});
        hashMap0.put("CO", new int[]{2, 3, 3, 2});
        hashMap0.put("CR", new int[]{2, 2, 4, 4});
        hashMap0.put("CU", new int[]{4, 4, 2, 1});
        hashMap0.put("CV", new int[]{2, 3, 3, 2});
        hashMap0.put("CW", new int[]{1, 1, 0, 0});
        hashMap0.put("CY", new int[]{1, 1, 0, 0});
        hashMap0.put("CZ", new int[]{0, 1, 0, 0});
        hashMap0.put("DE", new int[]{0, 1, 2, 3});
        hashMap0.put("DJ", new int[]{4, 2, 4, 4});
        hashMap0.put("DK", new int[]{0, 0, 1, 0});
        hashMap0.put("DM", new int[]{1, 1, 0, 2});
        hashMap0.put("DO", new int[]{3, 3, 4, 4});
        hashMap0.put("DZ", new int[]{3, 3, 4, 4});
        hashMap0.put("EC", new int[]{2, 3, 4, 2});
        hashMap0.put("EE", new int[]{0, 0, 0, 0});
        hashMap0.put("EG", new int[]{3, 4, 2, 1});
        hashMap0.put("EH", new int[]{2, 0, 3, 1});
        hashMap0.put("ER", new int[]{4, 2, 4, 4});
        hashMap0.put("ES", new int[]{0, 1, 1, 1});
        hashMap0.put("ET", new int[]{4, 4, 4, 1});
        hashMap0.put("FI", new int[]{0, 0, 1, 0});
        hashMap0.put("FJ", new int[]{3, 0, 4, 4});
        hashMap0.put("FK", new int[]{2, 2, 2, 1});
        hashMap0.put("FM", new int[]{3, 2, 4, 1});
        hashMap0.put("FO", new int[]{1, 1, 0, 0});
        hashMap0.put("FR", new int[]{1, 1, 1, 1});
        hashMap0.put("GA", new int[]{3, 2, 2, 2});
        hashMap0.put("GB", new int[]{0, 1, 1, 1});
        hashMap0.put("GD", new int[]{1, 1, 3, 1});
        hashMap0.put("GE", new int[]{1, 0, 1, 4});
        hashMap0.put("GF", new int[]{2, 0, 1, 3});
        hashMap0.put("GG", new int[]{1, 0, 0, 0});
        hashMap0.put("GH", new int[]{3, 3, 3, 3});
        hashMap0.put("GI", new int[]{4, 4, 0, 0});
        hashMap0.put("GL", new int[]{2, 1, 1, 2});
        hashMap0.put("GM", new int[]{4, 3, 2, 4});
        hashMap0.put("GN", new int[]{3, 4, 4, 2});
        hashMap0.put("GP", new int[]{2, 1, 3, 4});
        hashMap0.put("GQ", new int[]{4, 4, 4, 0});
        hashMap0.put("GR", new int[]{1, 1, 0, 1});
        hashMap0.put("GT", new int[]{3, 2, 2, 2});
        hashMap0.put("GU", new int[]{1, 0, 2, 2});
        hashMap0.put("GW", new int[]{3, 4, 4, 3});
        hashMap0.put("GY", new int[]{3, 2, 1, 1});
        hashMap0.put("HK", new int[]{0, 2, 3, 4});
        hashMap0.put("HN", new int[]{3, 1, 3, 3});
        hashMap0.put("HR", new int[]{1, 1, 0, 1});
        hashMap0.put("HT", new int[]{4, 4, 4, 4});
        hashMap0.put("HU", new int[]{0, 1, 0, 0});
        hashMap0.put("ID", new int[]{2, 2, 2, 3});
        hashMap0.put("IE", new int[]{1, 0, 1, 1});
        hashMap0.put("IL", new int[]{1, 0, 2, 3});
        hashMap0.put("IM", new int[]{0, 0, 0, 1});
        hashMap0.put("IN", new int[]{2, 2, 4, 3});
        hashMap0.put("IO", new int[]{4, 4, 2, 3});
        hashMap0.put("IQ", new int[]{3, 3, 4, 2});
        hashMap0.put("IR", new int[]{3, 0, 2, 1});
        hashMap0.put("IS", new int[]{0, 1, 0, 0});
        hashMap0.put("IT", new int[]{1, 1, 1, 2});
        hashMap0.put("JE", new int[]{1, 0, 0, 1});
        hashMap0.put("JM", new int[]{3, 3, 3, 4});
        hashMap0.put("JO", new int[]{1, 2, 1, 1});
        hashMap0.put("JP", new int[]{0, 2, 0, 0});
        hashMap0.put("KE", new int[]{3, 4, 3, 3});
        hashMap0.put("KG", new int[]{2, 0, 2, 2});
        hashMap0.put("KH", new int[]{1, 0, 4, 3});
        hashMap0.put("KI", new int[]{4, 4, 4, 0});
        hashMap0.put("KM", new int[]{4, 3, 2, 4});
        hashMap0.put("KN", new int[]{1, 0, 2, 4});
        hashMap0.put("KP", new int[]{4, 2, 0, 2});
        hashMap0.put("KR", new int[]{0, 1, 0, 1});
        hashMap0.put("KW", new int[]{2, 3, 1, 2});
        hashMap0.put("KY", new int[]{3, 1, 2, 3});
        hashMap0.put("KZ", new int[]{1, 2, 2, 2});
        hashMap0.put("LA", new int[]{2, 2, 1, 1});
        hashMap0.put("LB", new int[]{3, 2, 0, 0});
        hashMap0.put("LC", new int[]{1, 1, 0, 0});
        hashMap0.put("LI", new int[]{0, 0, 1, 1});
        hashMap0.put("LK", new int[]{2, 0, 2, 3});
        hashMap0.put("LR", new int[]{3, 4, 4, 2});
        hashMap0.put("LS", new int[]{3, 3, 2, 2});
        hashMap0.put("LT", new int[]{0, 0, 0, 0});
        hashMap0.put("LU", new int[]{0, 0, 0, 0});
        hashMap0.put("LV", new int[]{0, 0, 0, 0});
        hashMap0.put("LY", new int[]{3, 3, 4, 3});
        hashMap0.put("MA", new int[]{3, 2, 3, 2});
        hashMap0.put("MC", new int[]{0, 4, 0, 0});
        hashMap0.put("MD", new int[]{1, 1, 0, 0});
        hashMap0.put("ME", new int[]{1, 3, 1, 2});
        hashMap0.put("MF", new int[]{2, 3, 1, 1});
        hashMap0.put("MG", new int[]{3, 4, 2, 3});
        hashMap0.put("MH", new int[]{4, 0, 2, 4});
        hashMap0.put("MK", new int[]{1, 0, 0, 0});
        hashMap0.put("ML", new int[]{4, 4, 2, 0});
        hashMap0.put("MM", new int[]{3, 3, 2, 2});
        hashMap0.put("MN", new int[]{2, 3, 1, 1});
        hashMap0.put("MO", new int[]{0, 0, 4, 4});
        hashMap0.put("MP", new int[]{0, 2, 1, 2});
        hashMap0.put("MQ", new int[]{2, 1, 1, 3});
        hashMap0.put("MR", new int[]{4, 2, 4, 4});
        hashMap0.put("MS", new int[]{1, 4, 3, 4});
        hashMap0.put("MT", new int[]{0, 0, 0, 0});
        hashMap0.put("MU", new int[]{2, 2, 4, 4});
        hashMap0.put("MV", new int[]{4, 3, 2, 4});
        hashMap0.put("MW", new int[]{3, 1, 1, 1});
        hashMap0.put("MX", new int[]{2, 4, 3, 3});
        hashMap0.put("MY", new int[]{2, 1, 3, 3});
        hashMap0.put("MZ", new int[]{3, 3, 3, 3});
        hashMap0.put("NA", new int[]{4, 3, 3, 3});
        hashMap0.put("NC", new int[]{2, 0, 4, 4});
        hashMap0.put("NE", new int[]{4, 4, 4, 4});
        hashMap0.put("NF", new int[]{1, 2, 2, 0});
        hashMap0.put("NG", new int[]{3, 3, 2, 2});
        hashMap0.put("NI", new int[]{3, 2, 4, 3});
        hashMap0.put("NL", new int[]{0, 2, 3, 2});
        hashMap0.put("NO", new int[]{0, 2, 1, 0});
        hashMap0.put("NP", new int[]{2, 2, 2, 2});
        hashMap0.put("NR", new int[]{4, 0, 3, 2});
        hashMap0.put("NZ", new int[]{0, 0, 1, 2});
        hashMap0.put("OM", new int[]{2, 3, 0, 2});
        hashMap0.put("PA", new int[]{1, 3, 3, 3});
        hashMap0.put("PE", new int[]{2, 4, 4, 4});
        hashMap0.put("PF", new int[]{2, 1, 1, 1});
        hashMap0.put("PG", new int[]{4, 3, 3, 2});
        hashMap0.put("PH", new int[]{3, 0, 3, 4});
        hashMap0.put("PK", new int[]{3, 2, 3, 2});
        hashMap0.put("PL", new int[]{1, 0, 1, 2});
        hashMap0.put("PM", new int[]{0, 2, 2, 0});
        hashMap0.put("PR", new int[]{2, 2, 2, 2});
        hashMap0.put("PS", new int[]{3, 3, 1, 4});
        hashMap0.put("PT", new int[]{1, 1, 0, 0});
        hashMap0.put("PW", new int[]{1, 1, 3, 0});
        hashMap0.put("PY", new int[]{2, 0, 3, 3});
        hashMap0.put("QA", new int[]{2, 3, 1, 1});
        hashMap0.put("RE", new int[]{1, 0, 2, 2});
        hashMap0.put("RO", new int[]{0, 1, 1, 2});
        hashMap0.put("RS", new int[]{1, 2, 0, 0});
        hashMap0.put("RU", new int[]{0, 1, 0, 1});
        hashMap0.put("RW", new int[]{4, 4, 4, 4});
        hashMap0.put("SA", new int[]{2, 2, 2, 1});
        hashMap0.put("SB", new int[]{4, 4, 4, 1});
        hashMap0.put("SC", new int[]{4, 2, 0, 1});
        hashMap0.put("SD", new int[]{4, 4, 4, 4});
        hashMap0.put("SE", new int[]{0, 1, 0, 0});
        hashMap0.put("SG", new int[]{1, 0, 3, 3});
        hashMap0.put("SH", new int[]{4, 2, 2, 2});
        hashMap0.put("SI", new int[]{0, 1, 0, 0});
        hashMap0.put("SJ", new int[]{2, 2, 2, 4});
        hashMap0.put("SK", new int[]{0, 1, 0, 0});
        hashMap0.put("SL", new int[]{4, 3, 3, 1});
        hashMap0.put("SM", new int[]{0, 0, 1, 2});
        hashMap0.put("SN", new int[]{4, 4, 4, 3});
        hashMap0.put("SO", new int[]{3, 4, 3, 4});
        hashMap0.put("SR", new int[]{2, 2, 2, 1});
        hashMap0.put("SS", new int[]{4, 4, 4, 4});
        hashMap0.put("ST", new int[]{2, 3, 1, 2});
        hashMap0.put("SV", new int[]{2, 2, 4, 4});
        hashMap0.put("SX", new int[]{2, 4, 1, 0});
        hashMap0.put("SY", new int[]{4, 3, 1, 1});
        hashMap0.put("SZ", new int[]{4, 4, 3, 4});
        hashMap0.put("TC", new int[]{1, 2, 1, 0});
        hashMap0.put("TD", new int[]{4, 4, 4, 3});
        hashMap0.put("TG", new int[]{3, 2, 1, 0});
        hashMap0.put("TH", new int[]{1, 3, 3, 3});
        hashMap0.put("TJ", new int[]{4, 4, 4, 4});
        hashMap0.put("TL", new int[]{4, 2, 4, 4});
        hashMap0.put("TM", new int[]{4, 2, 2, 2});
        hashMap0.put("TN", new int[]{2, 1, 1, 1});
        hashMap0.put("TO", new int[]{4, 3, 4, 4});
        hashMap0.put("TR", new int[]{1, 2, 1, 1});
        hashMap0.put("TT", new int[]{1, 3, 2, 4});
        hashMap0.put("TV", new int[]{4, 2, 3, 4});
        hashMap0.put("TW", new int[]{0, 0, 0, 0});
        hashMap0.put("TZ", new int[]{3, 4, 3, 3});
        hashMap0.put("UA", new int[]{0, 3, 1, 1});
        hashMap0.put("UG", new int[]{3, 2, 2, 3});
        hashMap0.put("US", new int[]{0, 1, 2, 2});
        hashMap0.put("UY", new int[]{2, 1, 2, 2});
        hashMap0.put("UZ", new int[]{2, 2, 3, 2});
        hashMap0.put("VA", new int[]{0, 2, 2, 2});
        hashMap0.put("VC", new int[]{2, 3, 0, 2});
        hashMap0.put("VE", new int[]{4, 4, 4, 4});
        hashMap0.put("VG", new int[]{3, 1, 2, 4});
        hashMap0.put("VI", new int[]{1, 4, 4, 3});
        hashMap0.put("VN", new int[]{0, 1, 3, 4});
        hashMap0.put("VU", new int[]{4, 0, 3, 3});
        hashMap0.put("WS", new int[]{3, 2, 4, 3});
        hashMap0.put("XK", new int[]{1, 2, 1, 0});
        hashMap0.put("YE", new int[]{4, 4, 4, 3});
        hashMap0.put("YT", new int[]{2, 2, 2, 3});
        hashMap0.put("ZA", new int[]{2, 3, 2, 2});
        hashMap0.put("ZM", new int[]{3, 2, 3, 3});
        hashMap0.put("ZW", new int[]{3, 3, 2, 3});
        p.DEFAULT_INITIAL_BITRATE_COUNTRY_GROUPS = Collections.unmodifiableMap(hashMap0);
        p.DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI = new long[]{5800000L, 3500000L, 1900000L, 1000000L, 520000L};
        p.DEFAULT_INITIAL_BITRATE_ESTIMATES_2G = new long[]{204000L, 154000L, 139000L, 122000L, 102000L};
        p.DEFAULT_INITIAL_BITRATE_ESTIMATES_3G = new long[]{2200000L, 1150000L, 810000L, 640000L, 450000L};
        p.DEFAULT_INITIAL_BITRATE_ESTIMATES_4G = new long[]{4900000L, 2300000L, 1500000L, 970000L, 540000L};
    }

    @Deprecated
    public p() {
        this(null, new SparseArray(), 2000, j4.d.DEFAULT, false);
    }

    public p(Context context0, SparseArray sparseArray0, int v, j4.d d0, boolean z) {
        super();
        this.a = context0 == null ? null : context0.getApplicationContext();
        this.b = sparseArray0;
        this.c = new n();
        this.d = new L(v);
        this.e = d0;
        int v1 = context0 == null ? 0 : Y.getNetworkType(context0);
        this.i = v1;
        Long long0 = (Long)sparseArray0.get(v1);
        if(long0 == null) {
            long0 = (Long)sparseArray0.get(0);
        }
        if(long0 == null) {
            long0 = 1000000L;
        }
        this.l = (long)long0;
        if(context0 != null && z) {
            o.getInstance(context0).register(this);
        }
    }

    public final void a(int v, long v1, long v2) {
        if(v == 0 && v1 == 0L && v2 == this.m) {
            return;
        }
        this.m = v2;
        m m0 = new m(v, v1, v2);
        this.c.dispatch(m0);
    }

    @Override  // h4.d
    public void addEventListener(Handler handler0, c c0) {
        this.c.addListener(handler0, c0);
    }

    public final void b() {
        int v1;
        int v = 0;
        __monitor_enter(this);
        try {
            if(this.n) {
                v1 = this.o;
            }
            else {
                v1 = this.a == null ? 0 : Y.getNetworkType(this.a);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        if(this.i == v1) {
            __monitor_exit(this);
            return;
        }
        this.i = v1;
        if(v1 != 0 && v1 != 1 && v1 != 8) {
            try {
                SparseArray sparseArray0 = this.b;
                Long long0 = (Long)sparseArray0.get(v1);
                if(long0 == null) {
                    long0 = (Long)sparseArray0.get(0);
                }
                if(long0 == null) {
                    long0 = 1000000L;
                }
                this.l = (long)long0;
                long v2 = ((j4.N)this.e).elapsedRealtime();
                if(this.f > 0) {
                    v = (int)(v2 - this.g);
                }
                this.a(v, this.h, this.l);
                this.g = v2;
                this.h = 0L;
                this.k = 0L;
                this.j = 0L;
                this.d.reset();
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
            __monitor_exit(this);
            return;
        }
        __monitor_exit(this);
    }

    @Override  // h4.d
    public long getBitrateEstimate() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.l;
    }

    public static p getSingletonInstance(Context context0) {
        Class class0 = p.class;
        __monitor_enter(class0);
        try {
            if(p.p == null) {
                p.p = new h4.n(context0).build();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
        return p.p;
    }

    @Override  // h4.d
    public N getTransferListener() {
        return this;
    }

    @Override  // h4.N
    public void onBytesTransferred(i i0, k k0, boolean z, int v) {
        __monitor_enter(this);
        if(!z) {
            __monitor_exit(this);
            return;
        }
        this.h += (long)v;
        __monitor_exit(this);
    }

    @Override  // h4.N
    public void onTransferEnd(i i0, k k0, boolean z) {
        __monitor_enter(this);
        try {
            if(z) {
                a.checkState(this.f > 0);
                long v = ((j4.N)this.e).elapsedRealtime();
                int v1 = (int)(v - this.g);
                this.j += (long)v1;
                long v2 = this.h;
                this.k += v2;
                if(v1 > 0) {
                    this.d.addSample(((int)Math.sqrt(v2)), ((float)v2) * 8000.0f / ((float)v1));
                    if(this.j >= 2000L || this.k >= 0x80000L) {
                        this.l = (long)this.d.getPercentile(0.5f);
                    }
                    this.a(v1, this.h, this.l);
                    this.g = v;
                    this.h = 0L;
                }
                --this.f;
                goto label_20;
            }
            goto label_22;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_20:
        __monitor_exit(this);
        return;
    label_22:
        __monitor_exit(this);
    }

    @Override  // h4.N
    public void onTransferInitializing(i i0, k k0, boolean z) {
    }

    @Override  // h4.N
    public void onTransferStart(i i0, k k0, boolean z) {
        __monitor_enter(this);
        try {
            if(z) {
                if(this.f == 0) {
                    this.g = ((j4.N)this.e).elapsedRealtime();
                }
                ++this.f;
                goto label_9;
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_9:
        __monitor_exit(this);
        return;
    label_11:
        __monitor_exit(this);
    }

    @Override  // h4.d
    public void removeEventListener(c c0) {
        this.c.removeListener(c0);
    }

    public void setNetworkTypeOverride(int v) {
        __monitor_enter(this);
        try {
            this.o = v;
            this.n = true;
            this.b();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

