package kotlin.reflect.jvm.internal;

import U7.a;
import java.lang.reflect.Member;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.s;
import kotlin.reflect.v;
import kotlin.reflect.w;

public class KProperty1Impl extends H implements w {
    public final l n;
    public final l o;

    public KProperty1Impl(KDeclarationContainerImpl kDeclarationContainerImpl0, String s, String s1, Object object0) {
        A.checkNotNullParameter(kDeclarationContainerImpl0, "container");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "signature");
        super(kDeclarationContainerImpl0, s, s1, object0);
        kotlin.reflect.jvm.internal.KProperty1Impl._getter.1 kProperty1Impl$_getter$10 = new a() {
            {
                KProperty1Impl.this = kProperty1Impl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final D invoke() {
                return new D(KProperty1Impl.this);
            }
        };
        this.n = n.lazy(LazyThreadSafetyMode.PUBLICATION, kProperty1Impl$_getter$10);
        kotlin.reflect.jvm.internal.KProperty1Impl.delegateSource.1 kProperty1Impl$delegateSource$10 = new a() {
            {
                KProperty1Impl.this = kProperty1Impl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Member invoke() {
                return KProperty1Impl.this.c();
            }
        };
        this.o = n.lazy(LazyThreadSafetyMode.PUBLICATION, kProperty1Impl$delegateSource$10);
    }

    public KProperty1Impl(KDeclarationContainerImpl kDeclarationContainerImpl0, h0 h00) {
        A.checkNotNullParameter(kDeclarationContainerImpl0, "container");
        A.checkNotNullParameter(h00, "descriptor");
        super(kDeclarationContainerImpl0, h00);
        kotlin.reflect.jvm.internal.KProperty1Impl._getter.1 kProperty1Impl$_getter$10 = new kotlin.reflect.jvm.internal.KProperty1Impl._getter.1(this);
        this.n = n.lazy(LazyThreadSafetyMode.PUBLICATION, kProperty1Impl$_getter$10);
        kotlin.reflect.jvm.internal.KProperty1Impl.delegateSource.1 kProperty1Impl$delegateSource$10 = new kotlin.reflect.jvm.internal.KProperty1Impl.delegateSource.1(this);
        this.o = n.lazy(LazyThreadSafetyMode.PUBLICATION, kProperty1Impl$delegateSource$10);
    }

    @Override  // kotlin.reflect.w
    public Object get(Object object0) {
        return this.getGetter().call(new Object[]{object0});
    }

    @Override  // kotlin.reflect.w
    public Object getDelegate(Object object0) {
        return this.d(((Member)this.o.getValue()), object0, null);
    }

    public D getGetter() {
        return (D)this.n.getValue();
    }

    @Override  // kotlin.reflect.jvm.internal.H
    public KPropertyImpl.Getter getGetter() {
        return this.getGetter();
    }

    @Override  // kotlin.reflect.jvm.internal.H, kotlin.reflect.w
    public s getGetter() {
        return this.getGetter();
    }

    @Override  // kotlin.reflect.w
    public v getGetter() {
        return this.getGetter();
    }

    @Override  // kotlin.reflect.w
    public Object invoke(Object object0) {
        return this.get(object0);
    }
}

