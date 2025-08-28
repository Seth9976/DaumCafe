package net.daum.android.cafe.activity.search.result.name;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class d {
    public static final int $stable;
    public static final c Companion;
    public final String a;

    static {
        d.Companion = new c(null);
    }

    public d(String s) {
        A.checkNotNullParameter(s, "displayName");
        super();
        this.a = s;
    }

    public final String component1() {
        return this.a;
    }

    public final d copy(String s) {
        A.checkNotNullParameter(s, "displayName");
        return new d(s);
    }

    public static d copy$default(d d0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = d0.a;
        }
        return d0.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof d ? A.areEqual(this.a, ((d)object0).a) : false;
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
        return j0.r(new StringBuilder("GameCafeSupport(displayName="), this.a, ")");
    }
}

