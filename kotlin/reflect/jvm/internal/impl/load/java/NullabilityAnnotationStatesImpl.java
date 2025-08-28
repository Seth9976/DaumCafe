package kotlin.reflect.jvm.internal.impl.load.java;

import U7.l;
import java.util.Map;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.x;

public final class NullabilityAnnotationStatesImpl implements I {
    public final Map a;
    public final x b;

    public NullabilityAnnotationStatesImpl(Map map0) {
        A.checkNotNullParameter(map0, "states");
        super();
        this.a = map0;
        x x0 = new v("Java nullability annotation states").createMemoizedFunctionWithNullableValues(new l() {
            {
                NullabilityAnnotationStatesImpl.this = nullabilityAnnotationStatesImpl0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Object invoke(d d0) {
                A.checkNotNullExpressionValue(d0, "it");
                return h.findValueForMostSpecificFqname(d0, NullabilityAnnotationStatesImpl.this.getStates());
            }
        });
        A.checkNotNullExpressionValue(x0, "storageManager.createMem…cificFqname(states)\n    }");
        this.b = x0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.I
    public Object get(d d0) {
        A.checkNotNullParameter(d0, "fqName");
        return this.b.invoke(d0);
    }

    public final Map getStates() {
        return this.a;
    }
}

