package kotlin.reflect.jvm.internal.impl.types;

import U7.a;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.storage.o;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import x8.g;

public final class LazyWrappedType extends V0 {
    public final E c;
    public final a d;
    public final y e;

    public LazyWrappedType(E e0, a a0) {
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(a0, "computation");
        super();
        this.c = e0;
        this.d = a0;
        this.e = ((v)e0).createLazyValue(a0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.V0
    public final L a() {
        return (L)this.e.invoke();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.V0
    public boolean isComputed() {
        return ((o)this.e).isComputed();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.L
    public L refine(k k0) {
        return this.refine(k0);
    }

    public LazyWrappedType refine(k k0) {
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        kotlin.reflect.jvm.internal.impl.types.LazyWrappedType.refine.1 lazyWrappedType$refine$10 = new a(this) {
            final k $kotlinTypeRefiner;

            {
                this.$kotlinTypeRefiner = k0;
                LazyWrappedType.this = lazyWrappedType0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final L invoke() {
                g g0 = (g)LazyWrappedType.this.d.invoke();
                return this.$kotlinTypeRefiner.refineType(g0);
            }
        };
        return new LazyWrappedType(this.c, lazyWrappedType$refine$10);
    }
}

