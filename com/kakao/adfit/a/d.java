package com.kakao.adfit.a;

import kotlin.jvm.internal.A;

public final class d {
    private final long a;
    private final Long b;
    private final Long c;
    private final Long d;
    private final Long e;

    public d(long v, Long long0, Long long1, Long long2, Long long3) {
        super();
        this.a = v;
        this.b = long0;
        this.c = long1;
        this.d = long2;
        this.e = long3;
    }

    public final long a() {
        return this.a;
    }

    public final Long b() {
        return this.d;
    }

    public final boolean c() {
        return this.c != null;
    }

    public final boolean d() {
        return this.e != null;
    }

    public final boolean e() {
        return this.b != null;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof d)) {
            return false;
        }
        if(this.a != ((d)object0).a) {
            return false;
        }
        if(!A.areEqual(this.b, ((d)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((d)object0).c)) {
            return false;
        }
        return A.areEqual(this.d, ((d)object0).d) ? A.areEqual(this.e, ((d)object0).e) : false;
    }

    public final boolean f() {
        return this.d != null;
    }

    @Override
    public int hashCode() {
        int v = Long.hashCode(this.a);
        int v1 = 0;
        int v2 = this.b == null ? 0 : this.b.hashCode();
        int v3 = this.c == null ? 0 : this.c.hashCode();
        int v4 = this.d == null ? 0 : this.d.hashCode();
        Long long0 = this.e;
        if(long0 != null) {
            v1 = long0.hashCode();
        }
        return (((v * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v1;
    }

    @Override
    public String toString() {
        return "AdEventTimestamps(downloadedTime=" + this.a + ", renderedTime=" + this.b + ", exposedTime=" + this.c + ", viewableTime=" + this.d + ", firstClickTime=" + this.e + ')';
    }
}

