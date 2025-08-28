package net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class l implements x {
    public static final int $stable;
    public final String a;

    public l(String s) {
        A.checkNotNullParameter(s, "url");
        super();
        this.a = s;
    }

    public final String component1() {
        return this.a;
    }

    public final l copy(String s) {
        A.checkNotNullParameter(s, "url");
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

    public final String getUrl() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("Banner(url="), this.a, ")");
    }
}

