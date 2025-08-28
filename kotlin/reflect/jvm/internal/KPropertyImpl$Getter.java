package kotlin.reflect.jvm.internal;

import U7.a;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.g0;
import kotlin.reflect.jvm.internal.impl.descriptors.i0;
import kotlin.reflect.jvm.internal.impl.resolve.e;
import kotlin.reflect.s;
import kotlin.reflect.z;

public abstract class KPropertyImpl.Getter extends F implements s {
    public final N g;
    public final l h;
    public static final z[] i;

    static {
        KPropertyImpl.Getter.i = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KPropertyImpl.Getter.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;"))};
    }

    public KPropertyImpl.Getter() {
        super();
        this.g = Q.lazySoft(new a() {
            {
                KPropertyImpl.Getter.this = kPropertyImpl$Getter0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final i0 invoke() {
                i0 i00 = KPropertyImpl.Getter.this.getProperty().getDescriptor().getGetter();
                return i00 == null ? e.createDefaultGetter(KPropertyImpl.Getter.this.getProperty().getDescriptor(), i.Companion.getEMPTY()) : i00;
            }
        });
        kotlin.reflect.jvm.internal.KPropertyImpl.Getter.caller.2 kPropertyImpl$Getter$caller$20 = new a() {
            {
                KPropertyImpl.Getter.this = kPropertyImpl$Getter0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final kotlin.reflect.jvm.internal.calls.e invoke() {
                return I.access$computeCallerForAccessor(KPropertyImpl.Getter.this, true);
            }
        };
        this.h = n.lazy(LazyThreadSafetyMode.PUBLICATION, kPropertyImpl$Getter$caller$20);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof KPropertyImpl.Getter && A.areEqual(this.getProperty(), ((KPropertyImpl.Getter)object0).getProperty());
    }

    @Override  // kotlin.reflect.jvm.internal.KCallableImpl
    public kotlin.reflect.jvm.internal.calls.e getCaller() {
        return (kotlin.reflect.jvm.internal.calls.e)this.h.getValue();
    }

    @Override  // kotlin.reflect.jvm.internal.KCallableImpl
    public c getDescriptor() {
        return this.getDescriptor();
    }

    @Override  // kotlin.reflect.jvm.internal.F
    public g0 getDescriptor() {
        return this.getDescriptor();
    }

    public i0 getDescriptor() {
        Object object0 = this.g.getValue(this, KPropertyImpl.Getter.i[0]);
        A.checkNotNullExpressionValue(object0, "<get-descriptor>(...)");
        return (i0)object0;
    }

    @Override  // kotlin.reflect.jvm.internal.F, kotlin.reflect.s
    public String getName() {
        return "<get-" + this.getProperty().getName() + '>';
    }

    @Override  // kotlin.reflect.jvm.internal.F, kotlin.reflect.s
    public abstract z getProperty();

    @Override
    public int hashCode() {
        return this.getProperty().hashCode();
    }

    @Override
    public String toString() {
        return "getter of " + this.getProperty();
    }
}

