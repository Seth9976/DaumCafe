package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;

public final class y extends K0 {
    public static final x Companion;
    public final K0 a;
    public final K0 b;

    static {
        y.Companion = new x(null);
    }

    public y(K0 k00, K0 k01, s s0) {
        super();
        this.a = k00;
        this.b = k01;
    }

    // 去混淆评级： 低(20)
    @Override  // kotlin.reflect.jvm.internal.impl.types.K0
    public boolean approximateCapturedTypes() {
        return this.a.approximateCapturedTypes() || this.b.approximateCapturedTypes();
    }

    // 去混淆评级： 低(20)
    @Override  // kotlin.reflect.jvm.internal.impl.types.K0
    public boolean approximateContravariantCapturedTypes() {
        return this.a.approximateContravariantCapturedTypes() || this.b.approximateContravariantCapturedTypes();
    }

    public static final K0 create(K0 k00, K0 k01) {
        return y.Companion.create(k00, k01);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.K0
    public i filterAnnotations(i i0) {
        A.checkNotNullParameter(i0, "annotations");
        i i1 = this.a.filterAnnotations(i0);
        return this.b.filterAnnotations(i1);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.K0
    public E0 get(L l0) {
        A.checkNotNullParameter(l0, "key");
        E0 e00 = this.a.get(l0);
        return e00 == null ? this.b.get(l0) : e00;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.K0
    public boolean isEmpty() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.K0
    public L prepareTopLevelType(L l0, Variance variance0) {
        A.checkNotNullParameter(l0, "topLevelType");
        A.checkNotNullParameter(variance0, "position");
        L l1 = this.a.prepareTopLevelType(l0, variance0);
        return this.b.prepareTopLevelType(l1, variance0);
    }
}

