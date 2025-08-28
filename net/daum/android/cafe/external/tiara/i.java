package net.daum.android.cafe.external.tiara;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class i {
    public static final int $stable;
    public final String a;
    public final String b;

    public i(String s, String s1) {
        A.checkNotNullParameter(s, "clickUrl");
        A.checkNotNullParameter(s1, "copy");
        super();
        this.a = s;
        this.b = s1;
    }

    public final String component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final i copy(String s, String s1) {
        A.checkNotNullParameter(s, "clickUrl");
        A.checkNotNullParameter(s1, "copy");
        return new i(s, s1);
    }

    public static i copy$default(i i0, String s, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            s = i0.a;
        }
        if((v & 2) != 0) {
            s1 = i0.b;
        }
        return i0.copy(s, s1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof i)) {
            return false;
        }
        return A.areEqual(this.a, ((i)object0).a) ? A.areEqual(this.b, ((i)object0).b) : false;
    }

    public final String getClickUrl() {
        return this.a;
    }

    public final String getCopy() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("TiaraClickInfo(clickUrl=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", copy=");
        return j0.r(stringBuilder0, this.b, ")");
    }
}

