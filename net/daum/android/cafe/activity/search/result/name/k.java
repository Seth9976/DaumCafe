package net.daum.android.cafe.activity.search.result.name;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class k {
    public static final int $stable;
    public static final j Companion;
    public final String a;

    static {
        k.Companion = new j(null);
    }

    public k(String s) {
        A.checkNotNullParameter(s, "displayName");
        super();
        this.a = s;
    }

    public final String component1() {
        return this.a;
    }

    public final k copy(String s) {
        A.checkNotNullParameter(s, "displayName");
        return new k(s);
    }

    public static k copy$default(k k0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = k0.a;
        }
        return k0.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof k ? A.areEqual(this.a, ((k)object0).a) : false;
    }

    public final String getDisplayName() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("PopularCafeSupport(displayName="), this.a, ")");
    }
}

