package net.daum.android.cafe.v5.domain.feature;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class s {
    public static final int $stable;
    public final String a;
    public final String b;

    public s(String s, String s1) {
        A.checkNotNullParameter(s, "first");
        A.checkNotNullParameter(s1, "last");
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

    public final s copy(String s, String s1) {
        A.checkNotNullParameter(s, "first");
        A.checkNotNullParameter(s1, "last");
        return new s(s, s1);
    }

    public static s copy$default(s s0, String s1, String s2, int v, Object object0) {
        if((v & 1) != 0) {
            s1 = s0.a;
        }
        if((v & 2) != 0) {
            s2 = s0.b;
        }
        return s0.copy(s1, s2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof s)) {
            return false;
        }
        return A.areEqual(this.a, ((s)object0).a) ? A.areEqual(this.b, ((s)object0).b) : false;
    }

    public final String getFirst() {
        return this.a;
    }

    public final String getLast() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("TooltipParam(first=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", last=");
        return j0.r(stringBuilder0, this.b, ")");
    }
}

