package androidx.navigation;

import U7.l;
import kotlin.jvm.internal.A;

public abstract class i {
    public static final h navArgument(String s, l l0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(l0, "builder");
        n n0 = new n();
        l0.invoke(n0);
        return new h(s, n0.build());
    }
}

