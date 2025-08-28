package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import U7.l;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.A;

public final class n {
    public final String a;
    public final o b;

    public n(o o0, String s) {
        A.checkNotNullParameter(s, "className");
        this.b = o0;
        super();
        this.a = s;
    }

    public final void function(String s, l l0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(l0, "block");
        Map map0 = o.access$getSignatures$p(this.b);
        m m0 = new m(this, s);
        l0.invoke(m0);
        Pair pair0 = m0.build();
        map0.put(pair0.getFirst(), pair0.getSecond());
    }

    public final String getClassName() {
        return this.a;
    }
}

