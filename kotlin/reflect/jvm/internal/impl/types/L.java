package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.reflect.d;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.k;

public final class l extends i0 {
    public final i a;

    public l(i i0) {
        A.checkNotNullParameter(i0, "annotations");
        super();
        this.a = i0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.i0
    public i0 add(i0 i00) {
        return this.add(((l)i00));
    }

    public l add(l l0) {
        return l0 == null ? this : new l(k.composeAnnotations(this.a, l0.a));
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof l ? A.areEqual(((l)object0).a, this.a) : false;
    }

    public final i getAnnotations() {
        return this.a;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.i0
    public d getKey() {
        return G.getOrCreateKotlinClass(l.class);
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.i0
    public i0 intersect(i0 i00) {
        return this.intersect(((l)i00));
    }

    // 去混淆评级： 低(20)
    public l intersect(l l0) {
        return A.areEqual(l0, this) ? this : null;
    }
}

