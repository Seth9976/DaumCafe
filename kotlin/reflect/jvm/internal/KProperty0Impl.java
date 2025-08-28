package kotlin.reflect.jvm.internal;

import U7.a;
import java.lang.reflect.Member;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.s;
import kotlin.reflect.t;
import kotlin.reflect.u;

public class KProperty0Impl extends H implements u {
    public final l n;
    public final l o;

    public KProperty0Impl(KDeclarationContainerImpl kDeclarationContainerImpl0, String s, String s1, Object object0) {
        A.checkNotNullParameter(kDeclarationContainerImpl0, "container");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "signature");
        super(kDeclarationContainerImpl0, s, s1, object0);
        kotlin.reflect.jvm.internal.KProperty0Impl._getter.1 kProperty0Impl$_getter$10 = new kotlin.reflect.jvm.internal.KProperty0Impl._getter.1(this);
        this.n = n.lazy(LazyThreadSafetyMode.PUBLICATION, kProperty0Impl$_getter$10);
        kotlin.reflect.jvm.internal.KProperty0Impl.delegateValue.1 kProperty0Impl$delegateValue$10 = new kotlin.reflect.jvm.internal.KProperty0Impl.delegateValue.1(this);
        this.o = n.lazy(LazyThreadSafetyMode.PUBLICATION, kProperty0Impl$delegateValue$10);
    }

    public KProperty0Impl(KDeclarationContainerImpl kDeclarationContainerImpl0, h0 h00) {
        A.checkNotNullParameter(kDeclarationContainerImpl0, "container");
        A.checkNotNullParameter(h00, "descriptor");
        super(kDeclarationContainerImpl0, h00);
        kotlin.reflect.jvm.internal.KProperty0Impl._getter.1 kProperty0Impl$_getter$10 = new a() {
            {
                KProperty0Impl.this = kProperty0Impl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final C invoke() {
                return new C(KProperty0Impl.this);
            }
        };
        this.n = n.lazy(LazyThreadSafetyMode.PUBLICATION, kProperty0Impl$_getter$10);
        kotlin.reflect.jvm.internal.KProperty0Impl.delegateValue.1 kProperty0Impl$delegateValue$10 = new a() {
            {
                KProperty0Impl.this = kProperty0Impl0;
                super(0);
            }

            @Override  // U7.a
            public final Object invoke() {
                Member member0 = KProperty0Impl.this.c();
                return KProperty0Impl.this.d(member0, null, null);
            }
        };
        this.o = n.lazy(LazyThreadSafetyMode.PUBLICATION, kProperty0Impl$delegateValue$10);
    }

    @Override  // kotlin.reflect.u
    public Object get() {
        return this.getGetter().call(new Object[0]);
    }

    @Override  // kotlin.reflect.u
    public Object getDelegate() {
        return this.o.getValue();
    }

    public C getGetter() {
        return (C)this.n.getValue();
    }

    @Override  // kotlin.reflect.jvm.internal.H
    public KPropertyImpl.Getter getGetter() {
        return this.getGetter();
    }

    @Override  // kotlin.reflect.jvm.internal.H, kotlin.reflect.u
    public s getGetter() {
        return this.getGetter();
    }

    @Override  // kotlin.reflect.u
    public t getGetter() {
        return this.getGetter();
    }

    @Override  // kotlin.reflect.u
    public Object invoke() {
        return this.get();
    }
}

