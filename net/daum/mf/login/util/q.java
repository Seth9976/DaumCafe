package net.daum.mf.login.util;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class q implements r {
    public static final DaumLoginUri.Login.Kakao.Companion Companion;
    public final String a;

    static {
        q.Companion = new DaumLoginUri.Login.Kakao.Companion(null);
    }

    public q(String s) {
        A.checkNotNullParameter(s, "redirectUrl");
        super();
        this.a = s;
    }

    public final String component1() {
        return this.a;
    }

    public final q copy(String s) {
        A.checkNotNullParameter(s, "redirectUrl");
        return new q(s);
    }

    public static q copy$default(q q0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = q0.a;
        }
        return q0.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof q ? A.areEqual(this.a, ((q)object0).a) : false;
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
        return j0.r(new StringBuilder("Kakao(redirectUrl="), this.a, ")");
    }
}

