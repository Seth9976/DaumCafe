package net.daum.android.cafe.util.setting;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class u extends w {
    public static final int $stable;
    public final String a;

    public u(String s) {
        A.checkNotNullParameter(s, "id");
        super(null);
        this.a = s;
    }

    public final String component1() {
        return this.a;
    }

    public final u copy(String s) {
        A.checkNotNullParameter(s, "id");
        return new u(s);
    }

    public static u copy$default(u u0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = u0.a;
        }
        return u0.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof u ? A.areEqual(this.a, ((u)object0).a) : false;
    }

    public final String getId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("Login(id="), this.a, ")");
    }
}

