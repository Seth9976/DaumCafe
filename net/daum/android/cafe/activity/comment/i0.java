package net.daum.android.cafe.activity.comment;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class i0 extends k0 {
    public static final int $stable;
    public final String a;

    public i0(String s) {
        A.checkNotNullParameter(s, "gepCode");
        super(null);
        this.a = s;
    }

    public final String component1() {
        return this.a;
    }

    public final i0 copy(String s) {
        A.checkNotNullParameter(s, "gepCode");
        return new i0(s);
    }

    public static i0 copy$default(i0 i00, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = i00.a;
        }
        return i00.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof i0 ? A.areEqual(this.a, ((i0)object0).a) : false;
    }

    public final String getGepCode() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("StartJoinActivity(gepCode="), this.a, ")");
    }
}

