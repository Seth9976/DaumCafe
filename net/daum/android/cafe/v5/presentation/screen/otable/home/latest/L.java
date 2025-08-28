package net.daum.android.cafe.v5.presentation.screen.otable.home.latest;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class l implements n {
    public static final int $stable;
    public final String a;

    public l(String s) {
        A.checkNotNullParameter(s, "id");
        super();
        this.a = s;
    }

    public final String component1() {
        return this.a;
    }

    public final l copy(String s) {
        A.checkNotNullParameter(s, "id");
        return new l(s);
    }

    public static l copy$default(l l0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = l0.a;
        }
        return l0.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof l ? A.areEqual(this.a, ((l)object0).a) : false;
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
        return j0.r(new StringBuilder("Unblock(id="), this.a, ")");
    }
}

