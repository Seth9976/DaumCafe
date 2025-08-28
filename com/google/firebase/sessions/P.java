package com.google.firebase.sessions;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class p {
    public final String a;

    public p(String s) {
        super();
        this.a = s;
    }

    public final String component1() {
        return this.a;
    }

    public final p copy(String s) {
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

    public final String getSessionId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a == null ? 0 : this.a.hashCode();
    }

    @Override
    public String toString() {
        return j0.q(new StringBuilder("FirebaseSessionsData(sessionId="), this.a, ')');
    }
}

