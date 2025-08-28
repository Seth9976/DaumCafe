package net.daum.android.cafe.activity.cafe;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class r {
    public static final int $stable;
    public final String a;
    public final String b;

    public r(String s, String s1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldId");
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

    public final r copy(String s, String s1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldId");
        return new r(s, s1);
    }

    public static r copy$default(r r0, String s, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            s = r0.a;
        }
        if((v & 2) != 0) {
            s1 = r0.b;
        }
        return r0.copy(s, s1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof r)) {
            return false;
        }
        return A.areEqual(this.a, ((r)object0).a) ? A.areEqual(this.b, ((r)object0).b) : false;
    }

    public final String getFldId() {
        return this.b;
    }

    public final String getGrpCode() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("BoardChangedEvent(grpCode=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", fldId=");
        return j0.r(stringBuilder0, this.b, ")");
    }
}

