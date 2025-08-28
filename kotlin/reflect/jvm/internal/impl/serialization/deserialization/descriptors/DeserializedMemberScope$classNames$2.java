package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import U7.a;
import java.util.Set;
import kotlin.collections.s0;
import kotlin.jvm.internal.Lambda;

final class DeserializedMemberScope.classNames.2 extends Lambda implements a {
    final a $classNames;

    public DeserializedMemberScope.classNames.2(a a0) {
        this.$classNames = a0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final Set invoke() {
        return s0.toSet(((Iterable)this.$classNames.invoke()));
    }
}

