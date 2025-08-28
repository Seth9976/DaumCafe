package androidx.navigation;

import kotlin.jvm.internal.A;

public final class h {
    public final String a;
    public final m b;

    public h(String s, m m0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(m0, "argument");
        super();
        this.a = s;
        this.b = m0;
    }

    public final String component1() {
        return this.a;
    }

    public final m component2() {
        return this.b;
    }

    public final m getArgument() {
        return this.b;
    }

    public final String getName() {
        return this.a;
    }
}

