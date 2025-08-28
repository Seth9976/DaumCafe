package androidx.compose.material3.internal;

import Z7.q;
import androidx.compose.animation.j0;

public final class s {
    public static final int $stable;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;

    public s(int v, int v1, int v2, int v3, long v4) {
        super();
        this.a = v;
        this.b = v1;
        this.c = v2;
        this.d = v3;
        this.e = v4;
        this.f = ((long)v2) * 86400000L + v4 - 1L;
    }

    public final int component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final int component4() {
        return this.d;
    }

    public final long component5() {
        return this.e;
    }

    public final s copy(int v, int v1, int v2, int v3, long v4) {
        return new s(v, v1, v2, v3, v4);
    }

    public static s copy$default(s s0, int v, int v1, int v2, int v3, long v4, int v5, Object object0) {
        if((v5 & 1) != 0) {
            v = s0.a;
        }
        if((v5 & 2) != 0) {
            v1 = s0.b;
        }
        if((v5 & 4) != 0) {
            v2 = s0.c;
        }
        if((v5 & 8) != 0) {
            v3 = s0.d;
        }
        if((v5 & 16) != 0) {
            v4 = s0.e;
        }
        return s0.copy(v, v1, v2, v3, v4);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof s)) {
            return false;
        }
        if(this.a != ((s)object0).a) {
            return false;
        }
        if(this.b != ((s)object0).b) {
            return false;
        }
        if(this.c != ((s)object0).c) {
            return false;
        }
        return this.d == ((s)object0).d ? this.e == ((s)object0).e : false;
    }

    public final String format(n n0, String s) {
        return n0.formatWithSkeleton(this, s, n0.getLocale());
    }

    public final int getDaysFromStartOfWeekToFirstOfMonth() {
        return this.d;
    }

    public final long getEndUtcTimeMillis() {
        return this.f;
    }

    public final int getMonth() {
        return this.b;
    }

    public final int getNumberOfDays() {
        return this.c;
    }

    public final long getStartUtcTimeMillis() {
        return this.e;
    }

    public final int getYear() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.e) + j0.c(this.d, j0.c(this.c, j0.c(this.b, this.a * 0x1F, 0x1F), 0x1F), 0x1F);
    }

    public final int indexIn(q q0) {
        return (this.a - q0.getFirst()) * 12 + this.b - 1;
    }

    @Override
    public String toString() {
        return "CalendarMonth(year=" + this.a + ", month=" + this.b + ", numberOfDays=" + this.c + ", daysFromStartOfWeekToFirstOfMonth=" + this.d + ", startUtcTimeMillis=" + this.e + ')';
    }
}

