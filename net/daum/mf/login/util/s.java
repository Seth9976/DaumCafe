package net.daum.mf.login.util;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class s implements u {
    public static final DaumLoginUri.Logout.Companion Companion;
    public final String a;

    static {
        s.Companion = new DaumLoginUri.Logout.Companion(null);
    }

    public s(String s) {
        A.checkNotNullParameter(s, "redirectUrl");
        super();
        this.a = s;
    }

    public final String component1() {
        return this.a;
    }

    public final s copy(String s) {
        A.checkNotNullParameter(s, "redirectUrl");
        return new s(s);
    }

    public static s copy$default(s s0, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            s1 = s0.a;
        }
        return s0.copy(s1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof s ? A.areEqual(this.a, ((s)object0).a) : false;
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
        return j0.r(new StringBuilder("Logout(redirectUrl="), this.a, ")");
    }
}

