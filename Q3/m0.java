package Q3;

import j4.a;
import r3.h0;
import r3.i0;
import r3.j0;

public final class m0 extends j0 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final Object j;
    public final Object k;
    public static final Object l;

    static {
        m0.l = new Object();
    }

    public m0(long v, long v1, long v2, long v3, long v4, long v5, boolean z, boolean z1, boolean z2, Object object0, Object object1) {
        super();
        this.a = v;
        this.b = v1;
        this.c = v2;
        this.d = v3;
        this.e = v4;
        this.f = v5;
        this.g = z;
        this.h = z1;
        this.i = z2;
        this.k = object0;
        this.j = object1;
    }

    public m0(long v, long v1, long v2, long v3, boolean z, boolean z1, boolean z2, Object object0, Object object1) {
        this(0x8000000000000001L, 0x8000000000000001L, v, v1, v2, v3, z, z1, z2, object0, object1);
    }

    public m0(long v, boolean z, boolean z1, boolean z2) {
        this(v, z, z1, z2, null, null);
    }

    public m0(long v, boolean z, boolean z1, boolean z2, Object object0, Object object1) {
        this(v, v, 0L, 0L, z, z1, z2, object0, object1);
    }

    // 去混淆评级： 低(20)
    @Override  // r3.j0
    public int getIndexOfPeriod(Object object0) {
        return m0.l.equals(object0) ? 0 : -1;
    }

    @Override  // r3.j0
    public h0 getPeriod(int v, h0 h00, boolean z) {
        a.checkIndex(v, 0, 1);
        return z ? h00.set(null, m0.l, 0, this.c, -this.e) : h00.set(null, null, 0, this.c, -this.e);
    }

    @Override  // r3.j0
    public int getPeriodCount() {
        return 1;
    }

    @Override  // r3.j0
    public Object getUidOfPeriod(int v) {
        a.checkIndex(v, 0, 1);
        return m0.l;
    }

    @Override  // r3.j0
    public i0 getWindow(int v, i0 i00, long v1) {
        a.checkIndex(v, 0, 1);
        long v2 = this.f;
        boolean z = this.h;
        if(z && v1 != 0L) {
            long v3 = this.d;
            if(v3 == 0x8000000000000001L) {
                return i00.set(i0.SINGLE_WINDOW_UID, this.j, this.k, this.a, this.b, this.g, z, this.i, 0x8000000000000001L, this.d, 0, 0, this.e);
            }
            v2 += v1;
            return v2 > v3 ? i00.set(i0.SINGLE_WINDOW_UID, this.j, this.k, this.a, this.b, this.g, z, this.i, 0x8000000000000001L, this.d, 0, 0, this.e) : i00.set(i0.SINGLE_WINDOW_UID, this.j, this.k, this.a, this.b, this.g, z, this.i, v2, this.d, 0, 0, this.e);
        }
        return i00.set(i0.SINGLE_WINDOW_UID, this.j, this.k, this.a, this.b, this.g, z, this.i, v2, this.d, 0, 0, this.e);
    }

    @Override  // r3.j0
    public int getWindowCount() {
        return 1;
    }
}

