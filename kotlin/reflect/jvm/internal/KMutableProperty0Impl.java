package kotlin.reflect.jvm.internal;

import U7.a;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.i;
import kotlin.reflect.j;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.k;

public final class KMutableProperty0Impl extends KProperty0Impl implements k {
    public final l p;

    public KMutableProperty0Impl(KDeclarationContainerImpl kDeclarationContainerImpl0, String s, String s1, Object object0) {
        A.checkNotNullParameter(kDeclarationContainerImpl0, "container");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "signature");
        super(kDeclarationContainerImpl0, s, s1, object0);
        kotlin.reflect.jvm.internal.KMutableProperty0Impl._setter.1 kMutableProperty0Impl$_setter$10 = new kotlin.reflect.jvm.internal.KMutableProperty0Impl._setter.1(this);
        this.p = n.lazy(LazyThreadSafetyMode.PUBLICATION, kMutableProperty0Impl$_setter$10);
    }

    public KMutableProperty0Impl(KDeclarationContainerImpl kDeclarationContainerImpl0, h0 h00) {
        A.checkNotNullParameter(kDeclarationContainerImpl0, "container");
        A.checkNotNullParameter(h00, "descriptor");
        super(kDeclarationContainerImpl0, h00);
        kotlin.reflect.jvm.internal.KMutableProperty0Impl._setter.1 kMutableProperty0Impl$_setter$10 = new a() {
            {
                KMutableProperty0Impl.this = kMutableProperty0Impl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final z invoke() {
                return new z(KMutableProperty0Impl.this);
            }
        };
        this.p = n.lazy(LazyThreadSafetyMode.PUBLICATION, kMutableProperty0Impl$_setter$10);
    }

    @Override  // kotlin.reflect.k
    public i getSetter() {
        return this.getSetter();
    }

    @Override  // kotlin.reflect.k
    public j getSetter() {
        return this.getSetter();
    }

    public z getSetter() {
        return (z)this.p.getValue();
    }

    @Override  // kotlin.reflect.k
    public void set(Object object0) {
        this.getSetter().call(new Object[]{object0});
    }
}

