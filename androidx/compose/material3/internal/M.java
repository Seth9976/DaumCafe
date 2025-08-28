package androidx.compose.material3.internal;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class m implements Comparable {
    public static final int $stable;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public m(int v, int v1, int v2, long v3) {
        super();
        this.b = v;
        this.c = v1;
        this.d = v2;
        this.e = v3;
    }

    public int compareTo(m m0) {
        return A.compare(this.e, m0.e);
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((m)object0));
    }

    public final int component1() {
        return this.b;
    }

    public final int component2() {
        return this.c;
    }

    public final int component3() {
        return this.d;
    }

    public final long component4() {
        return this.e;
    }

    public final m copy(int v, int v1, int v2, long v3) {
        return new m(v, v1, v2, v3);
    }

    public static m copy$default(m m0, int v, int v1, int v2, long v3, int v4, Object object0) {
        if((v4 & 1) != 0) {
            v = m0.b;
        }
        if((v4 & 2) != 0) {
            v1 = m0.c;
        }
        if((v4 & 4) != 0) {
            v2 = m0.d;
        }
        if((v4 & 8) != 0) {
            v3 = m0.e;
        }
        return m0.copy(v, v1, v2, v3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof m)) {
            return false;
        }
        if(this.b != ((m)object0).b) {
            return false;
        }
        if(this.c != ((m)object0).c) {
            return false;
        }
        return this.d == ((m)object0).d ? this.e == ((m)object0).e : false;
    }

    public final String format(n n0, String s) {
        return n0.formatWithSkeleton(this, s, n0.getLocale());
    }

    public final int getDayOfMonth() {
        return this.d;
    }

    public final int getMonth() {
        return this.c;
    }

    public final long getUtcTimeMillis() {
        return this.e;
    }

    public final int getYear() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.e) + j0.c(this.d, j0.c(this.c, this.b * 0x1F, 0x1F), 0x1F);
    }

    @Override
    public String toString() {
        return "CalendarDate(year=" + this.b + ", month=" + this.c + ", dayOfMonth=" + this.d + ", utcTimeMillis=" + this.e + ')';
    }
}

