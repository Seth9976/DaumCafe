package Vc;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class t implements N {
    public static final int $stable;
    public final String a;
    public final String b;

    public t(String s, String s1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "grpName");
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

    public final t copy(String s, String s1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "grpName");
        return new t(s, s1);
    }

    public static t copy$default(t t0, String s, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            s = t0.a;
        }
        if((v & 2) != 0) {
            s1 = t0.b;
        }
        return t0.copy(s, s1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof t)) {
            return false;
        }
        return A.areEqual(this.a, ((t)object0).a) ? A.areEqual(this.b, ((t)object0).b) : false;
    }

    public final String getGrpCode() {
        return this.a;
    }

    public final String getGrpName() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("GoCafePopularTab(grpCode=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", grpName=");
        return j0.r(stringBuilder0, this.b, ")");
    }
}

