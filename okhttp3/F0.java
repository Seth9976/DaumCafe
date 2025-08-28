package okhttp3;

import U7.l;
import kotlin.jvm.internal.A;

public final class f0 implements h0 {
    public final l a;

    public f0(l l0) {
        this.a = l0;
        super();
    }

    @Override  // okhttp3.h0
    public final D0 intercept(e0 e00) {
        A.checkNotNullParameter(e00, "it");
        return (D0)this.a.invoke(e00);
    }
}

