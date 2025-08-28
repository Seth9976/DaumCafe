package kotlin.reflect.jvm.internal.impl.resolve;

import U7.p;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.b;

public final class m implements p {
    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((b)object0), ((b)object1));
    }

    public Pair invoke(b b0, b b1) {
        return new Pair(b0, b1);
    }
}

