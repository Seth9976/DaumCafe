package net.daum.android.cafe.activity.popular.adapter;

import U7.a;
import kotlin.jvm.internal.A;

public final class b {
    public static final int $stable;
    public final String a;
    public final a b;

    public b(String s, a a0) {
        A.checkNotNullParameter(s, "dailyTime");
        A.checkNotNullParameter(a0, "onClick");
        super();
        this.a = s;
        this.b = a0;
    }

    public final String component1() {
        return this.a;
    }

    public final a component2() {
        return this.b;
    }

    public final b copy(String s, a a0) {
        A.checkNotNullParameter(s, "dailyTime");
        A.checkNotNullParameter(a0, "onClick");
        return new b(s, a0);
    }

    public static b copy$default(b b0, String s, a a0, int v, Object object0) {
        if((v & 1) != 0) {
            s = b0.a;
        }
        if((v & 2) != 0) {
            a0 = b0.b;
        }
        return b0.copy(s, a0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof b)) {
            return false;
        }
        return A.areEqual(this.a, ((b)object0).a) ? A.areEqual(this.b, ((b)object0).b) : false;
    }

    public final String getDailyTime() {
        return this.a;
    }

    public final a getOnClick() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "DailyFooterData(dailyTime=" + this.a + ", onClick=" + this.b + ")";
    }
}

