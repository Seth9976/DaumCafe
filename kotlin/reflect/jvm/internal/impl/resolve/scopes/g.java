package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.jvm.internal.A;

public final class g {
    public final int a;
    public final String b;

    public g(int v, String s) {
        A.checkNotNullParameter(s, "name");
        super();
        this.a = v;
        this.b = s;
    }

    public final int getMask() {
        return this.a;
    }

    public final String getName() {
        return this.b;
    }
}

