package androidx.room;

import F9.d;
import U7.l;
import Vc.m0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class j0 {
    public final String a;
    public final m0 b;

    public j0(String s) {
        A.checkNotNullParameter(s, "sql");
        this(s, null, 2, null);
    }

    public j0(String s, l l0) {
        A.checkNotNullParameter(s, "sql");
        A.checkNotNullParameter(l0, "onBindStatement");
        super();
        this.a = s;
        this.b = new m0(l0, 1);
    }

    public j0(String s, l l0, int v, s s1) {
        if((v & 2) != 0) {
            l0 = new d(20);
        }
        this(s, l0);
    }

    public final l getBindingFunction() {
        return this.b;
    }

    public final String getSql() {
        return this.a;
    }
}

