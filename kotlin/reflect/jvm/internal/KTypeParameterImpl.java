package kotlin.reflect.jvm.internal;

import U7.a;
import e8.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.P;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.B;
import kotlin.reflect.KVariance;
import kotlin.reflect.d;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.load.kotlin.T;
import kotlin.reflect.z;

public final class KTypeParameterImpl implements B, u {
    public final v0 b;
    public final N c;
    public final L d;
    public static final z[] e;

    static {
        KTypeParameterImpl.e = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KTypeParameterImpl.class), "upperBounds", "getUpperBounds()Ljava/util/List;"))};
    }

    public KTypeParameterImpl(L l0, v0 v00) {
        A.checkNotNullParameter(v00, "descriptor");
        Object object0;
        super();
        this.b = v00;
        this.c = Q.lazySoft(new a() {
            {
                KTypeParameterImpl.this = kTypeParameterImpl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                List list0 = KTypeParameterImpl.this.getDescriptor().getUpperBounds();
                A.checkNotNullExpressionValue(list0, "descriptor.upperBounds");
                List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                for(Object object0: list0) {
                    list1.add(new KTypeImpl(((kotlin.reflect.jvm.internal.impl.types.L)object0), null, 2, null));
                }
                return list1;
            }
        });
        if(l0 == null) {
            m m0 = this.getDescriptor().getContainingDeclaration();
            A.checkNotNullExpressionValue(m0, "descriptor.containingDeclaration");
            if(m0 instanceof f) {
                object0 = KTypeParameterImpl.a(((f)m0));
                A.checkNotNullExpressionValue(object0, "when (val declaration = … $declaration\")\n        }");
                l0 = (L)object0;
            }
            else {
                if(!(m0 instanceof c)) {
                    throw new KotlinReflectionInternalError("Unknown type parameter container: " + m0);
                }
                g g0 = null;
                m m1 = ((c)m0).getContainingDeclaration();
                A.checkNotNullExpressionValue(m1, "declaration.containingDeclaration");
                if(m1 instanceof f) {
                    object0 = m0.accept(new e(KTypeParameterImpl.a(((f)m1))), kotlin.L.INSTANCE);
                    A.checkNotNullExpressionValue(object0, "when (val declaration = … $declaration\")\n        }");
                    l0 = (L)object0;
                }
                else {
                    kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.g g1 = m0 instanceof kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.g ? ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.g)m0) : null;
                    if(g1 == null) {
                        throw new KotlinReflectionInternalError("Non-class callable descriptor must be deserialized: " + m0);
                    }
                    kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.f f0 = g1.getContainerSource();
                    kotlin.reflect.jvm.internal.impl.load.kotlin.A a0 = f0 instanceof kotlin.reflect.jvm.internal.impl.load.kotlin.A ? ((kotlin.reflect.jvm.internal.impl.load.kotlin.A)f0) : null;
                    T t0 = a0 == null ? null : a0.getKnownJvmBinaryClass();
                    if(t0 instanceof g) {
                        g0 = (g)t0;
                    }
                    if(g0 != null) {
                        Class class0 = g0.getKlass();
                        if(class0 != null) {
                            d d0 = T7.a.getKotlinClass(class0);
                            A.checkNotNull(d0, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
                            object0 = m0.accept(new e(((KClassImpl)d0)), kotlin.L.INSTANCE);
                            A.checkNotNullExpressionValue(object0, "when (val declaration = … $declaration\")\n        }");
                            l0 = (L)object0;
                            this.d = l0;
                            return;
                        }
                    }
                    throw new KotlinReflectionInternalError("Container of deserialized member is not resolved: " + g1);
                }
            }
        }
        this.d = l0;
    }

    public static KClassImpl a(f f0) {
        Class class0 = Z.toJavaClass(f0);
        d d0 = class0 == null ? null : T7.a.getKotlinClass(class0);
        if(((KClassImpl)d0) == null) {
            throw new KotlinReflectionInternalError("Type parameter container is not resolved: " + f0.getContainingDeclaration());
        }
        return (KClassImpl)d0;
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof KTypeParameterImpl && A.areEqual(this.d, ((KTypeParameterImpl)object0).d) && A.areEqual(this.getName(), ((KTypeParameterImpl)object0).getName());
    }

    @Override  // kotlin.reflect.jvm.internal.u
    public h getDescriptor() {
        return this.getDescriptor();
    }

    public v0 getDescriptor() {
        return this.b;
    }

    @Override  // kotlin.reflect.B
    public String getName() {
        String s = this.getDescriptor().getName().asString();
        A.checkNotNullExpressionValue(s, "descriptor.name.asString()");
        return s;
    }

    @Override  // kotlin.reflect.B
    public List getUpperBounds() {
        Object object0 = this.c.getValue(this, KTypeParameterImpl.e[0]);
        A.checkNotNullExpressionValue(object0, "<get-upperBounds>(...)");
        return (List)object0;
    }

    @Override  // kotlin.reflect.B
    public KVariance getVariance() {
        switch(K.$EnumSwitchMapping$0[this.getDescriptor().getVariance().ordinal()]) {
            case 1: {
                return KVariance.INVARIANT;
            }
            case 2: {
                return KVariance.IN;
            }
            case 3: {
                return KVariance.OUT;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override
    public int hashCode() {
        return this.getName().hashCode() + this.d.hashCode() * 0x1F;
    }

    @Override  // kotlin.reflect.B
    public boolean isReified() {
        return this.getDescriptor().isReified();
    }

    @Override
    public String toString() {
        return P.Companion.toString(this);
    }
}

