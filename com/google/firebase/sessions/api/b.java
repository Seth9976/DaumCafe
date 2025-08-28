package com.google.firebase.sessions.api;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class b {
    public final String a;

    public b(String s) {
        A.checkNotNullParameter(s, "sessionId");
        super();
        this.a = s;
    }

    public final String component1() {
        return this.a;
    }

    public final b copy(String s) {
        A.checkNotNullParameter(s, "sessionId");
        return new b(s);
    }

    public static b copy$default(b b0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = b0.a;
        }
        return b0.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof b ? A.areEqual(this.a, ((b)object0).a) : false;
    }

    public final String getSessionId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return j0.q(new StringBuilder("SessionDetails(sessionId="), this.a, ')');
    }
}

