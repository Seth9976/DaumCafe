package kotlin.reflect.jvm.internal;

import U7.a;
import java.lang.reflect.Member;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.CallableReference;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.s;
import kotlin.reflect.x;
import kotlin.reflect.y;

public class KProperty2Impl extends H implements y {
    public final l n;
    public final l o;

    public KProperty2Impl(KDeclarationContainerImpl kDeclarationContainerImpl0, String s, String s1) {
        A.checkNotNullParameter(kDeclarationContainerImpl0, "container");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "signature");
        super(kDeclarationContainerImpl0, s, s1, CallableReference.NO_RECEIVER);
        kotlin.reflect.jvm.internal.KProperty2Impl._getter.1 kProperty2Impl$_getter$10 = new a() {
            {
                KProperty2Impl.this = kProperty2Impl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final E invoke() {
                return new E(KProperty2Impl.this);
            }
        };
        this.n = n.lazy(LazyThreadSafetyMode.PUBLICATION, kProperty2Impl$_getter$10);
        kotlin.reflect.jvm.internal.KProperty2Impl.delegateSource.1 kProperty2Impl$delegateSource$10 = new a() {
            {
                KProperty2Impl.this = kProperty2Impl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Member invoke() {
                return KProperty2Impl.this.c();
            }
        };
        this.o = n.lazy(LazyThreadSafetyMode.PUBLICATION, kProperty2Impl$delegateSource$10);
    }

    public KProperty2Impl(KDeclarationContainerImpl kDeclarationContainerImpl0, h0 h00) {
        A.checkNotNullParameter(kDeclarationContainerImpl0, "container");
        A.checkNotNullParameter(h00, "descriptor");
        super(kDeclarationContainerImpl0, h00);
        kotlin.reflect.jvm.internal.KProperty2Impl._getter.1 kProperty2Impl$_getter$10 = new kotlin.reflect.jvm.internal.KProperty2Impl._getter.1(this);
        this.n = n.lazy(LazyThreadSafetyMode.PUBLICATION, kProperty2Impl$_getter$10);
        kotlin.reflect.jvm.internal.KProperty2Impl.delegateSource.1 kProperty2Impl$delegateSource$10 = new kotlin.reflect.jvm.internal.KProperty2Impl.delegateSource.1(this);
        this.o = n.lazy(LazyThreadSafetyMode.PUBLICATION, kProperty2Impl$delegateSource$10);
    }

    @Override  // kotlin.reflect.y
    public Object get(Object object0, Object object1) {
        return this.getGetter().call(new Object[]{object0, object1});
    }

    @Override  // kotlin.reflect.y
    public Object getDelegate(Object object0, Object object1) {
        return this.d(((Member)this.o.getValue()), object0, object1);
    }

    public E getGetter() {
        return (E)this.n.getValue();
    }

    @Override  // kotlin.reflect.jvm.internal.H
    public KPropertyImpl.Getter getGetter() {
        return this.getGetter();
    }

    @Override  // kotlin.reflect.jvm.internal.H, kotlin.reflect.y
    public s getGetter() {
        return this.getGetter();
    }

    @Override  // kotlin.reflect.y
    public x getGetter() {
        return this.getGetter();
    }

    @Override  // kotlin.reflect.y
    public Object invoke(Object object0, Object object1) {
        return this.get(object0, object1);
    }
}

