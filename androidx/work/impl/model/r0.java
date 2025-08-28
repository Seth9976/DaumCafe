package androidx.work.impl.model;

import kotlin.jvm.internal.A;

public final class r0 {
    public final String a;
    public final String b;

    public r0(String s, String s1) {
        A.checkNotNullParameter(s, "tag");
        A.checkNotNullParameter(s1, "workSpecId");
        super();
        this.a = s;
        this.b = s1;
    }

    public final String getTag() {
        return this.a;
    }

    public final String getWorkSpecId() {
        return this.b;
    }
}

