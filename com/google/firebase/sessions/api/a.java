package com.google.firebase.sessions.api;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.sync.b;

public final class a {
    public final b a;
    public c b;

    public a(b b0, c c0) {
        A.checkNotNullParameter(b0, "mutex");
        super();
        this.a = b0;
        this.b = c0;
    }

    public a(b b0, c c0, int v, s s0) {
        if((v & 2) != 0) {
            c0 = null;
        }
        this(b0, c0);
    }

    public final b component1() {
        return this.a;
    }

    public final c component2() {
        return this.b;
    }

    public final a copy(b b0, c c0) {
        A.checkNotNullParameter(b0, "mutex");
        return new a(b0, c0);
    }

    public static a copy$default(a a0, b b0, c c0, int v, Object object0) {
        if((v & 1) != 0) {
            b0 = a0.a;
        }
        if((v & 2) != 0) {
            c0 = a0.b;
        }
        return a0.copy(b0, c0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof a)) {
            return false;
        }
        return A.areEqual(this.a, ((a)object0).a) ? A.areEqual(this.b, ((a)object0).b) : false;
    }

    public final b getMutex() {
        return this.a;
    }

    public final c getSubscriber() {
        return this.b;
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        return this.b == null ? v * 0x1F : v * 0x1F + this.b.hashCode();
    }

    public final void setSubscriber(c c0) {
        this.b = c0;
    }

    @Override
    public String toString() {
        return "Dependency(mutex=" + this.a + ", subscriber=" + this.b + ')';
    }
}

