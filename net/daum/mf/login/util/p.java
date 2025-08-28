package net.daum.mf.login.util;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class p implements r {
    public static final DaumLoginUri.Login.Daum.Companion Companion;
    public final String a;

    static {
        p.Companion = new DaumLoginUri.Login.Daum.Companion(null);
    }

    public p(String s) {
        A.checkNotNullParameter(s, "redirectUrl");
        super();
        this.a = s;
    }

    public final String component1() {
        return this.a;
    }

    public final p copy(String s) {
        A.checkNotNullParameter(s, "redirectUrl");
        return new p(s);
    }

    public static p copy$default(p p0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = p0.a;
        }
        return p0.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof p ? A.areEqual(this.a, ((p)object0).a) : false;
    }

    @Override  // net.daum.mf.login.util.r
    public String getRedirectUrl() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("Daum(redirectUrl="), this.a, ")");
    }
}

