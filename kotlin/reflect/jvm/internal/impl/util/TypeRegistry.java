package kotlin.reflect.jvm.internal.impl.util;

import U7.l;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.A;
import kotlin.reflect.d;

public abstract class TypeRegistry {
    public final ConcurrentHashMap a;
    public final AtomicInteger b;

    public TypeRegistry() {
        super();
        this.a = new ConcurrentHashMap();
        this.b = new AtomicInteger(0);
    }

    public abstract int customComputeIfAbsent(ConcurrentHashMap arg1, String arg2, l arg3);

    public final x generateNullableAccessor(d d0) {
        A.checkNotNullParameter(d0, "kClass");
        return new x(d0, this.getId(d0));
    }

    public final int getId(d d0) {
        A.checkNotNullParameter(d0, "kClass");
        String s = d0.getQualifiedName();
        A.checkNotNull(s);
        kotlin.reflect.jvm.internal.impl.util.TypeRegistry.getId.1 typeRegistry$getId$10 = new l() {
            {
                TypeRegistry.this = typeRegistry0;
                super(1);
            }

            public final Integer invoke(String s) {
                A.checkNotNullParameter(s, "it");
                return TypeRegistry.this.b.getAndIncrement();
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((String)object0));
            }
        };
        return this.customComputeIfAbsent(this.a, s, typeRegistry$getId$10);
    }
}

