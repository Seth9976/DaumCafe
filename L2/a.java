package l2;

import coil.decode.DataSource;
import coil.request.m;
import coil.request.w;
import kotlin.jvm.internal.s;

public final class a implements f {
    public final int a;
    public final boolean b;

    public a() {
        this(0, false, 3, null);
    }

    public a(int v) {
        this(v, false, 2, null);
    }

    public a(int v, boolean z) {
        super();
        this.a = v;
        this.b = z;
        if(v <= 0) {
            throw new IllegalArgumentException("durationMillis must be > 0.");
        }
    }

    public a(int v, boolean z, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 100;
        }
        if((v1 & 2) != 0) {
            z = false;
        }
        this(v, z);
    }

    @Override  // l2.f
    public g create(h h0, m m0) {
        if(!(m0 instanceof w)) {
            return f.NONE.create(h0, m0);
        }
        return ((w)m0).getDataSource() == DataSource.MEMORY_CACHE ? f.NONE.create(h0, m0) : new b(h0, m0, this.a, this.b);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof a && this.a == ((a)object0).a && this.b == ((a)object0).b;
    }

    public final int getDurationMillis() {
        return this.a;
    }

    public final boolean getPreferExactIntrinsicSize() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.b) + this.a * 0x1F;
    }
}

