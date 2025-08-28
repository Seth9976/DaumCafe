package net.daum.android.cafe.activity.cafe;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class l0 extends A0 {
    public static final int $stable;
    public final String a;

    public l0(String s) {
        A.checkNotNullParameter(s, "fldId");
        super(null);
        this.a = s;
    }

    public final String component1() {
        return this.a;
    }

    public final l0 copy(String s) {
        A.checkNotNullParameter(s, "fldId");
        return new l0(s);
    }

    public static l0 copy$default(l0 l00, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = l00.a;
        }
        return l00.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof l0 ? A.areEqual(this.a, ((l0)object0).a) : false;
    }

    public final String getFldId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("GoBoardId(fldId="), this.a, ")");
    }
}

