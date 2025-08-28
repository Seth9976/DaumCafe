package kotlin.reflect.jvm.internal;

import U7.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001A\n \u0002*\u0004\u0018\u00010\u00010\u0001\"\u0006\b\u0000\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"V", "Lkotlin/reflect/jvm/internal/impl/descriptors/h0;", "kotlin.jvm.PlatformType", "invoke", "()Lkotlin/reflect/jvm/internal/impl/descriptors/h0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class KPropertyImpl._descriptor.1 extends Lambda implements a {
    public KPropertyImpl._descriptor.1(H h0) {
        H.this = h0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final h0 invoke() {
        String s = H.this.getName();
        String s1 = H.this.getSignature();
        return H.this.getContainer().findPropertyDescriptor(s, s1);
    }
}

