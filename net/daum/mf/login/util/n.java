package net.daum.mf.login.util;

import B.e;
import kotlin.Result;

public final class n implements u {
    public static final m Companion;
    public final Object a;

    static {
        n.Companion = new m(null);
    }

    public n(Object object0) {
        super();
        this.a = object0;
    }

    public final Object component1-d1pmJ48() {
        return this.a;
    }

    public final n copy(Object object0) {
        return new n(object0);
    }

    public static n copy$default(n n0, Result result0, int v, Object object0) {
        if((v & 1) != 0) {
            result0 = Result.box-impl(n0.a);
        }
        return n0.copy(result0.unbox-impl());
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof n ? Result.equals-impl0(this.a, ((n)object0).a) : false;
    }

    public final Object getResult-d1pmJ48() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Result.hashCode-impl(this.a);
    }

    @Override
    public String toString() {
        return e.o("SsoLogin(result=", Result.toString-impl(this.a), ")");
    }
}

