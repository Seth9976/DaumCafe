package kotlin.reflect.jvm.internal;

import U7.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.L;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001A\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlin/reflect/jvm/internal/impl/descriptors/L;", "kotlin.jvm.PlatformType", "invoke", "()Lkotlin/reflect/jvm/internal/impl/descriptors/L;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class KFunctionImpl.descriptor.2 extends Lambda implements a {
    final String $name;

    public KFunctionImpl.descriptor.2(y y0, String s) {
        y.this = y0;
        this.$name = s;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final L invoke() {
        String s = y.access$getSignature$p(y.this);
        return y.this.getContainer().findFunctionDescriptor(this.$name, s);
    }
}

