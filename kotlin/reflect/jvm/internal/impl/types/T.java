package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;

public class t extends K0 {
    public final K0 a;

    public t(K0 k00) {
        A.checkNotNullParameter(k00, "substitution");
        super();
        this.a = k00;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.K0
    public boolean approximateCapturedTypes() {
        return this.a.approximateCapturedTypes();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.K0
    public boolean approximateContravariantCapturedTypes() {
        return this.a.approximateContravariantCapturedTypes();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.K0
    public i filterAnnotations(i i0) {
        A.checkNotNullParameter(i0, "annotations");
        return this.a.filterAnnotations(i0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.K0
    public E0 get(L l0) {
        A.checkNotNullParameter(l0, "key");
        return this.a.get(l0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.K0
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.K0
    public L prepareTopLevelType(L l0, Variance variance0) {
        A.checkNotNullParameter(l0, "topLevelType");
        A.checkNotNullParameter(variance0, "position");
        return this.a.prepareTopLevelType(l0, variance0);
    }
}

