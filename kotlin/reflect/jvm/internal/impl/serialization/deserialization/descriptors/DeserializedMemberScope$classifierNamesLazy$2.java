package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import U7.a;
import java.util.Set;
import kotlin.collections.U0;
import kotlin.jvm.internal.Lambda;

final class DeserializedMemberScope.classifierNamesLazy.2 extends Lambda implements a {
    public DeserializedMemberScope.classifierNamesLazy.2(i i0) {
        i.this = i0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final Set invoke() {
        Set set0 = i.this.f();
        return set0 == null ? null : U0.plus(U0.plus(i.this.getClassNames$deserialization(), i.this.b.getTypeAliasNames()), set0);
    }
}

