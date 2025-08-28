package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import U7.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.L;

final class CapturedTypeConstructorKt.createCapturedIfNeeded.1 extends Lambda implements a {
    final E0 $this_createCapturedIfNeeded;

    public CapturedTypeConstructorKt.createCapturedIfNeeded.1(E0 e00) {
        this.$this_createCapturedIfNeeded = e00;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final L invoke() {
        L l0 = this.$this_createCapturedIfNeeded.getType();
        A.checkNotNullExpressionValue(l0, "this@createCapturedIfNeeded.type");
        return l0;
    }
}

