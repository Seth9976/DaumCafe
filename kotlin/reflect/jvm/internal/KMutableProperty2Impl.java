package kotlin.reflect.jvm.internal;

import U7.a;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.i;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.o;

public final class KMutableProperty2Impl extends KProperty2Impl implements o {
    public final l p;

    public KMutableProperty2Impl(KDeclarationContainerImpl kDeclarationContainerImpl0, String s, String s1) {
        A.checkNotNullParameter(kDeclarationContainerImpl0, "container");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "signature");
        super(kDeclarationContainerImpl0, s, s1);
        kotlin.reflect.jvm.internal.KMutableProperty2Impl._setter.1 kMutableProperty2Impl$_setter$10 = new a() {
            {
                KMutableProperty2Impl.this = kMutableProperty2Impl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final B invoke() {
                return new B(KMutableProperty2Impl.this);
            }
        };
        this.p = n.lazy(LazyThreadSafetyMode.PUBLICATION, kMutableProperty2Impl$_setter$10);
    }

    public KMutableProperty2Impl(KDeclarationContainerImpl kDeclarationContainerImpl0, h0 h00) {
        A.checkNotNullParameter(kDeclarationContainerImpl0, "container");
        A.checkNotNullParameter(h00, "descriptor");
        super(kDeclarationContainerImpl0, h00);
        kotlin.reflect.jvm.internal.KMutableProperty2Impl._setter.1 kMutableProperty2Impl$_setter$10 = new kotlin.reflect.jvm.internal.KMutableProperty2Impl._setter.1(this);
        this.p = n.lazy(LazyThreadSafetyMode.PUBLICATION, kMutableProperty2Impl$_setter$10);
    }

    @Override  // kotlin.reflect.o
    public i getSetter() {
        return this.getSetter();
    }

    public B getSetter() {
        return (B)this.p.getValue();
    }

    @Override  // kotlin.reflect.o
    public kotlin.reflect.n getSetter() {
        return this.getSetter();
    }

    @Override  // kotlin.reflect.o
    public void set(Object object0, Object object1, Object object2) {
        this.getSetter().call(new Object[]{object0, object1, object2});
    }
}

