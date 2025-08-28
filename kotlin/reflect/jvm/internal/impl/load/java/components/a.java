package kotlin.reflect.jvm.internal.impl.load.java.components;

import U7.l;
import kotlin.L;
import kotlin.reflect.jvm.internal.impl.descriptors.c;

public final class a implements l {
    public final b b;

    public a(b b0) {
        super();
        this.b = b0;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((c)object0));
    }

    public L invoke(c c0) {
        if(c0 == null) {
            throw new IllegalArgumentException("Argument for @NotNull parameter \'descriptor\' of kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1.invoke must not be null");
        }
        this.b.a.reportCannotInferVisibility(c0);
        return L.INSTANCE;
    }
}

