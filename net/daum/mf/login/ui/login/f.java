package net.daum.mf.login.ui.login;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class f implements h {
    public final String a;

    public f(String s) {
        A.checkNotNullParameter(s, "loginId");
        super();
        this.a = s;
    }

    public final String component1() {
        return this.a;
    }

    public final f copy(String s) {
        A.checkNotNullParameter(s, "loginId");
        return new f(s);
    }

    public static f copy$default(f f0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = f0.a;
        }
        return f0.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof f ? A.areEqual(this.a, ((f)object0).a) : false;
    }

    public final String getLoginId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("Login(loginId="), this.a, ")");
    }
}

