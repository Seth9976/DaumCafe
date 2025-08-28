package androidx.work.impl.model;

import kotlin.jvm.internal.A;

public final class x {
    public final String a;
    public final String b;

    public x(String s, String s1) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "workSpecId");
        super();
        this.a = s;
        this.b = s1;
    }

    public final String getName() {
        return this.a;
    }

    public final String getWorkSpecId() {
        return this.b;
    }
}

