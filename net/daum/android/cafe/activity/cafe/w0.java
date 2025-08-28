package net.daum.android.cafe.activity.cafe;

import kotlin.jvm.internal.A;

public final class w0 extends A0 {
    public static final int $stable;
    public final String a;
    public final long b;

    public w0() {
        this(null, 0L);
    }

    public w0(String s) {
        A.checkNotNullParameter(s, "userId");
        this(s, 0L);
    }

    public w0(String s, long v) {
        super(null);
        this.a = s;
        this.b = v;
    }

    public final String component1() {
        return this.a;
    }

    public final long component2() {
        return this.b;
    }

    public final w0 copy(String s, long v) {
        return new w0(s, v);
    }

    public static w0 copy$default(w0 w00, String s, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = w00.a;
        }
        if((v1 & 2) != 0) {
            v = w00.b;
        }
        return w00.copy(s, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof w0)) {
            return false;
        }
        return A.areEqual(this.a, ((w0)object0).a) ? this.b == ((w0)object0).b : false;
    }

    public final long getDate() {
        return this.b;
    }

    public final String getUserId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a == null ? Long.hashCode(this.b) : Long.hashCode(this.b) + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "GoUserProfile(userId=" + this.a + ", date=" + this.b + ")";
    }
}

