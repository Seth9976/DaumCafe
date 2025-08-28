package kotlinx.serialization.internal;

import U7.a;
import kotlin.jvm.internal.A;

public final class ClassValueReferences extends ClassValue {
    public ClassValueReferences() {
        super();
    }

    @Override
    public Object computeValue(Class class0) {
        A.checkNotNullParameter(class0, "type");
        return new h0();
    }

    public final Object getOrSet(Class class0, a a0) {
        A.checkNotNullParameter(class0, "key");
        A.checkNotNullParameter(a0, "factory");
        Object object0 = this.get(class0);
        A.checkNotNullExpressionValue(object0, "get(...)");
        Object object1 = ((h0)object0).reference.get();
        return object1 == null ? ((h0)object0).getOrSetWithLock(new a() {
            final a $factory;

            {
                this.$factory = a0;
                super(0);
            }

            @Override  // U7.a
            public final Object invoke() {
                return this.$factory.invoke();
            }
        }) : object1;
    }
}

