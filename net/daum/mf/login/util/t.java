package net.daum.mf.login.util;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class t implements u {
    public static final DaumLoginUri.Unify.Companion Companion;
    public final String a;

    static {
        t.Companion = new DaumLoginUri.Unify.Companion(null);
    }

    public t(String s) {
        A.checkNotNullParameter(s, "redirectUrl");
        super();
        this.a = s;
    }

    public final String component1() {
        return this.a;
    }

    public final t copy(String s) {
        A.checkNotNullParameter(s, "redirectUrl");
        return new t(s);
    }

    public static t copy$default(t t0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = t0.a;
        }
        return t0.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof t ? A.areEqual(this.a, ((t)object0).a) : false;
    }

    public final String getRedirectUrl() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("Unify(redirectUrl="), this.a, ")");
    }
}

