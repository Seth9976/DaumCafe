package a;

import U7.l;
import a2.b;
import kotlin.L;
import kotlin.jvm.internal.Lambda;

public final class a1 extends Lambda implements l {
    public final b a;

    public a1(b b0) {
        this.a = b0;
        super(1);
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        this.a.h.invoke(((Number)object0).intValue());
        return L.INSTANCE;
    }
}

