package a;

import U7.a;
import a2.b;
import kotlin.L;
import kotlin.jvm.internal.Lambda;

public final class c1 extends Lambda implements a {
    public final b a;

    public c1(b b0) {
        this.a = b0;
        super(0);
    }

    @Override  // U7.a
    public final Object invoke() {
        this.a.n.invoke();
        return L.INSTANCE;
    }
}

