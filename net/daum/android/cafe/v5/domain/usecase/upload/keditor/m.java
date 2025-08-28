package net.daum.android.cafe.v5.domain.usecase.upload.keditor;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class m extends o {
    public static final int $stable;
    public final String a;

    public m(String s) {
        A.checkNotNullParameter(s, "grpCode");
        super(null);
        this.a = s;
    }

    public final String component1() {
        return this.a;
    }

    public final m copy(String s) {
        A.checkNotNullParameter(s, "grpCode");
        return new m(s);
    }

    public static m copy$default(m m0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = m0.a;
        }
        return m0.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof m ? A.areEqual(this.a, ((m)object0).a) : false;
    }

    public final String getGrpCode() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("Cafe(grpCode="), this.a, ")");
    }
}

