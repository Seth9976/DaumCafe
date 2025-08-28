package net.daum.android.cafe.activity.cafe;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class q0 extends A0 {
    public static final int $stable;
    public final String a;

    public q0() {
        this(null, 1, null);
    }

    public q0(String s) {
        super(null);
        this.a = s;
    }

    public q0(String s, int v, s s1) {
        if((v & 1) != 0) {
            s = null;
        }
        this(s);
    }

    public final String component1() {
        return this.a;
    }

    public final q0 copy(String s) {
        return new q0(s);
    }

    public static q0 copy$default(q0 q00, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = q00.a;
        }
        return q00.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof q0 ? A.areEqual(this.a, ((q0)object0).a) : false;
    }

    public final String getCurrentBannerSrc() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a == null ? 0 : this.a.hashCode();
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("GoHomeEdit(currentBannerSrc="), this.a, ")");
    }
}

