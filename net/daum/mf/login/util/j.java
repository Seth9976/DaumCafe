package net.daum.mf.login.util;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class j implements u {
    public static final i Companion;
    public final String a;

    static {
        j.Companion = new i(null);
    }

    public j(String s) {
        super();
        this.a = s;
    }

    public final String component1() {
        return this.a;
    }

    public final j copy(String s) {
        return new j(s);
    }

    public static j copy$default(j j0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = j0.a;
        }
        return j0.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof j ? A.areEqual(this.a, ((j)object0).a) : false;
    }

    public final String getMessage() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a == null ? 0 : this.a.hashCode();
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("Error(message="), this.a, ")");
    }
}

