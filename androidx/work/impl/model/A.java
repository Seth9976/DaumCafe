package androidx.work.impl.model;

import kotlin.jvm.internal.A;

public final class a {
    public final String a;
    public final String b;

    public a(String s, String s1) {
        A.checkNotNullParameter(s, "workSpecId");
        A.checkNotNullParameter(s1, "prerequisiteId");
        super();
        this.a = s;
        this.b = s1;
    }

    public final String getPrerequisiteId() {
        return this.b;
    }

    public final String getWorkSpecId() {
        return this.a;
    }
}

