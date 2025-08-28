package kotlin.reflect.jvm.internal;

import U7.a;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.i;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.m;

public final class KMutableProperty1Impl extends KProperty1Impl implements m {
    public final l p;

    public KMutableProperty1Impl(KDeclarationContainerImpl kDeclarationContainerImpl0, String s, String s1, Object object0) {
        A.checkNotNullParameter(kDeclarationContainerImpl0, "container");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "signature");
        super(kDeclarationContainerImpl0, s, s1, object0);
        kotlin.reflect.jvm.internal.KMutableProperty1Impl._setter.1 kMutableProperty1Impl$_setter$10 = new a() {
            {
                KMutableProperty1Impl.this = kMutableProperty1Impl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final kotlin.reflect.jvm.internal.A invoke() {
                return new kotlin.reflect.jvm.internal.A(KMutableProperty1Impl.this);
            }
        };
        this.p = n.lazy(LazyThreadSafetyMode.PUBLICATION, kMutableProperty1Impl$_setter$10);
    }

    public KMutableProperty1Impl(KDeclarationContainerImpl kDeclarationContainerImpl0, h0 h00) {
        A.checkNotNullParameter(kDeclarationContainerImpl0, "container");
        A.checkNotNullParameter(h00, "descriptor");
        super(kDeclarationContainerImpl0, h00);
        kotlin.reflect.jvm.internal.KMutableProperty1Impl._setter.1 kMutableProperty1Impl$_setter$10 = new kotlin.reflect.jvm.internal.KMutableProperty1Impl._setter.1(this);
        this.p = n.lazy(LazyThreadSafetyMode.PUBLICATION, kMutableProperty1Impl$_setter$10);
    }

    @Override  // kotlin.reflect.m
    public i getSetter() {
        return this.getSetter();
    }

    public kotlin.reflect.jvm.internal.A getSetter() {
        return (kotlin.reflect.jvm.internal.A)this.p.getValue();
    }

    @Override  // kotlin.reflect.m
    public kotlin.reflect.l getSetter() {
        return this.getSetter();
    }

    @Override  // kotlin.reflect.m
    public void set(Object object0, Object object1) {
        this.getSetter().call(new Object[]{object0, object1});
    }
}

