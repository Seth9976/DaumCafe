package kotlinx.serialization.internal;

import T7.a;
import U7.l;
import kotlin.jvm.internal.A;
import kotlin.reflect.d;
import kotlinx.serialization.b;

public final class ClassValueCache implements E0 {
    public final l a;
    public final ClassValueReferences b;

    public ClassValueCache(l l0) {
        A.checkNotNullParameter(l0, "compute");
        super();
        this.a = l0;
        this.b = new ClassValueReferences();
    }

    @Override  // kotlinx.serialization.internal.E0
    public b get(d d0) {
        A.checkNotNullParameter(d0, "key");
        Class class0 = a.getJavaClass(d0);
        Object object0 = this.b.get(class0);
        A.checkNotNullExpressionValue(object0, "get(...)");
        Object object1 = ((h0)object0).reference.get();
        if(object1 == null) {
            object1 = ((h0)object0).getOrSetWithLock(new U7.a(d0) {
                final d $key$inlined;

                {
                    ClassValueCache.this = classValueCache0;
                    this.$key$inlined = d0;
                    super(0);
                }

                @Override  // U7.a
                public final Object invoke() {
                    return new m(((b)ClassValueCache.this.getCompute().invoke(this.$key$inlined)));
                }
            });
        }
        return ((m)object1).serializer;
    }

    public final l getCompute() {
        return this.a;
    }
}

