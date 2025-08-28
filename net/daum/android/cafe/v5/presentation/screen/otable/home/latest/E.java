package net.daum.android.cafe.v5.presentation.screen.otable.home.latest;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class e implements n {
    public static final int $stable;
    public final String a;

    public e(String s) {
        A.checkNotNullParameter(s, "openUrl");
        super();
        this.a = s;
    }

    public final String component1() {
        return this.a;
    }

    public final e copy(String s) {
        A.checkNotNullParameter(s, "openUrl");
        return new e(s);
    }

    public static e copy$default(e e0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = e0.a;
        }
        return e0.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof e ? A.areEqual(this.a, ((e)object0).a) : false;
    }

    public final String getOpenUrl() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("Banner(openUrl="), this.a, ")");
    }
}

