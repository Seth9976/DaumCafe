package kotlin.reflect.jvm.internal;

import U7.a;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.i;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.g0;
import kotlin.reflect.jvm.internal.impl.descriptors.j0;
import kotlin.reflect.jvm.internal.impl.resolve.e;
import kotlin.reflect.z;

public abstract class KPropertyImpl.Setter extends F implements i {
    public final N g;
    public final l h;
    public static final z[] i;

    static {
        KPropertyImpl.Setter.i = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KPropertyImpl.Setter.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;"))};
    }

    public KPropertyImpl.Setter() {
        super();
        this.g = Q.lazySoft(new a() {
            {
                KPropertyImpl.Setter.this = kPropertyImpl$Setter0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final j0 invoke() {
                j0 j00 = KPropertyImpl.Setter.this.getProperty().getDescriptor().getSetter();
                return j00 == null ? e.createDefaultSetter(KPropertyImpl.Setter.this.getProperty().getDescriptor(), kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY(), kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY()) : j00;
            }
        });
        kotlin.reflect.jvm.internal.KPropertyImpl.Setter.caller.2 kPropertyImpl$Setter$caller$20 = new a() {
            {
                KPropertyImpl.Setter.this = kPropertyImpl$Setter0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final kotlin.reflect.jvm.internal.calls.e invoke() {
                return I.access$computeCallerForAccessor(KPropertyImpl.Setter.this, false);
            }
        };
        this.h = n.lazy(LazyThreadSafetyMode.PUBLICATION, kPropertyImpl$Setter$caller$20);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof KPropertyImpl.Setter && A.areEqual(this.getProperty(), ((KPropertyImpl.Setter)object0).getProperty());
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

    public j0 getDescriptor() {
        Object object0 = this.g.getValue(this, KPropertyImpl.Setter.i[0]);
        A.checkNotNullExpressionValue(object0, "<get-descriptor>(...)");
        return (j0)object0;
    }

    @Override  // kotlin.reflect.jvm.internal.F, kotlin.reflect.i
    public String getName() {
        return "<set-" + this.getProperty().getName() + '>';
    }

    @Override  // kotlin.reflect.jvm.internal.F, kotlin.reflect.i
    public abstract z getProperty();

    @Override
    public int hashCode() {
        return this.getProperty().hashCode();
    }

    @Override
    public String toString() {
        return "setter of " + this.getProperty();
    }
}

