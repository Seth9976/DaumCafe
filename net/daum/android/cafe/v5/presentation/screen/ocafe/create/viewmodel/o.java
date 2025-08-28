package net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel;

import kotlin.jvm.internal.A;

public final class o {
    public static final int $stable = 8;
    public String a;

    public o(String s) {
        A.checkNotNullParameter(s, "string");
        super();
        this.a = s;
    }

    public final String component1() {
        return this.a;
    }

    public final o copy(String s) {
        A.checkNotNullParameter(s, "string");
        return new o(s);
    }

    public static o copy$default(o o0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = o0.a;
        }
        return o0.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof o ? A.areEqual(this.a, ((o)object0).a) : false;
    }

    public final String getString() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    public final void setString(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.a = s;
    }

    @Override
    public String toString() {
        return "StringWrapper(string=" + this.a + ")";
    }
}

