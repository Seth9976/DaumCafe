package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import U7.a;
import i8.n;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.X;
import kotlin.reflect.jvm.internal.impl.load.java.components.e;
import kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.z;

final class LazyJavaScope.resolveProperty.1 extends Lambda implements a {
    final n $field;
    final X $propertyDescriptor;

    public LazyJavaScope.resolveProperty.1(LazyJavaScope lazyJavaScope0, n n0, X x0) {
        LazyJavaScope.this = lazyJavaScope0;
        this.$field = n0;
        this.$propertyDescriptor = x0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final z invoke() {
        return ((v)LazyJavaScope.this.a.getStorageManager()).createNullableLazyValue(new a(this.$field, this.$propertyDescriptor) {
            final n $field;
            final X $propertyDescriptor;

            {
                LazyJavaScope.this = lazyJavaScope0;
                this.$field = n0;
                this.$propertyDescriptor = x0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final g invoke() {
                return ((e)LazyJavaScope.this.a.getComponents().getJavaPropertyInitializerEvaluator()).getInitializerConstant(this.$field, this.$propertyDescriptor);
            }
        });
    }
}

