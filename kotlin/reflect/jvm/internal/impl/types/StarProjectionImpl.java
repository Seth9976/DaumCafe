package kotlin.reflect.jvm.internal.impl.types;

import U7.a;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.types.checker.k;

public final class StarProjectionImpl extends F0 {
    public final v0 a;
    public final l b;

    public StarProjectionImpl(v0 v00) {
        A.checkNotNullParameter(v00, "typeParameter");
        super();
        this.a = v00;
        kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl._type.2 starProjectionImpl$_type$20 = new a() {
            {
                StarProjectionImpl.this = starProjectionImpl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final L invoke() {
                return a0.starProjectionType(StarProjectionImpl.access$getTypeParameter$p(StarProjectionImpl.this));
            }
        };
        this.b = n.lazy(LazyThreadSafetyMode.PUBLICATION, starProjectionImpl$_type$20);
    }

    public static final v0 access$getTypeParameter$p(StarProjectionImpl starProjectionImpl0) {
        return starProjectionImpl0.a;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.F0
    public Variance getProjectionKind() {
        return Variance.OUT_VARIANCE;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.F0
    public L getType() {
        return (L)this.b.getValue();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.F0
    public boolean isStarProjection() {
        return true;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.F0
    public E0 refine(k k0) {
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        return this;
    }
}

