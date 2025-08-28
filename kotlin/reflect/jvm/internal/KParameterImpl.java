package kotlin.reflect.jvm.internal;

import U7.a;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KParameter.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.e0;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.i0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.r;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.q;
import kotlin.reflect.z;

public final class KParameterImpl implements q {
    public final KCallableImpl b;
    public final int c;
    public final KParameter.Kind d;
    public final N e;
    public final N f;
    public static final z[] g;

    static {
        KParameterImpl.g = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KParameterImpl.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KParameterImpl.class), "annotations", "getAnnotations()Ljava/util/List;"))};
    }

    public KParameterImpl(KCallableImpl kCallableImpl0, int v, KParameter.Kind kParameter$Kind0, a a0) {
        A.checkNotNullParameter(kCallableImpl0, "callable");
        A.checkNotNullParameter(kParameter$Kind0, "kind");
        A.checkNotNullParameter(a0, "computeDescriptor");
        super();
        this.b = kCallableImpl0;
        this.c = v;
        this.d = kParameter$Kind0;
        this.e = Q.lazySoft(a0);
        this.f = Q.lazySoft(new a() {
            {
                KParameterImpl.this = kParameterImpl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return Z.computeAnnotations(KParameterImpl.access$getDescriptor(KParameterImpl.this));
            }
        });
    }

    public final e0 a() {
        Object object0 = this.e.getValue(this, KParameterImpl.g[0]);
        A.checkNotNullExpressionValue(object0, "<get-descriptor>(...)");
        return (e0)object0;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof KParameterImpl && A.areEqual(this.b, ((KParameterImpl)object0).b) && this.getIndex() == ((KParameterImpl)object0).getIndex();
    }

    @Override  // kotlin.reflect.q
    public List getAnnotations() {
        Object object0 = this.f.getValue(this, KParameterImpl.g[1]);
        A.checkNotNullExpressionValue(object0, "<get-annotations>(...)");
        return (List)object0;
    }

    public final KCallableImpl getCallable() {
        return this.b;
    }

    @Override  // kotlin.reflect.q
    public int getIndex() {
        return this.c;
    }

    @Override  // kotlin.reflect.q
    public KParameter.Kind getKind() {
        return this.d;
    }

    @Override  // kotlin.reflect.q
    public String getName() {
        e0 e00 = this.a();
        z0 z00 = e00 instanceof z0 ? ((z0)e00) : null;
        if(z00 == null) {
            return null;
        }
        if(((i0)z00).getContainingDeclaration().hasSynthesizedParameterNames()) {
            return null;
        }
        i i0 = ((r)z00).getName();
        A.checkNotNullExpressionValue(i0, "valueParameter.name");
        return i0.isSpecial() ? null : i0.asString();
    }

    @Override  // kotlin.reflect.q
    public kotlin.reflect.A getType() {
        L l0 = this.a().getType();
        A.checkNotNullExpressionValue(l0, "descriptor.type");
        return new KTypeImpl(l0, new a() {
            {
                KParameterImpl.this = kParameterImpl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Type invoke() {
                e0 e00 = KParameterImpl.this.a();
                if(e00 instanceof k0 && A.areEqual(Z.getInstanceReceiverParameter(KParameterImpl.this.getCallable().getDescriptor()), e00) && KParameterImpl.this.getCallable().getDescriptor().getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
                    m m0 = KParameterImpl.this.getCallable().getDescriptor().getContainingDeclaration();
                    A.checkNotNull(m0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    Type type0 = Z.toJavaClass(((f)m0));
                    if(type0 == null) {
                        throw new KotlinReflectionInternalError("Cannot determine receiver Java type of inherited declaration: " + e00);
                    }
                    return type0;
                }
                return (Type)KParameterImpl.this.getCallable().getCaller().getParameterTypes().get(KParameterImpl.this.getIndex());
            }
        });
    }

    @Override
    public int hashCode() {
        return this.getIndex() + this.b.hashCode() * 0x1F;
    }

    @Override  // kotlin.reflect.q
    public boolean isOptional() {
        e0 e00 = this.a();
        z0 z00 = e00 instanceof z0 ? ((z0)e00) : null;
        return z00 == null ? false : DescriptorUtilsKt.declaresOrInheritsDefaultValue(z00);
    }

    @Override  // kotlin.reflect.q
    public boolean isVararg() {
        e0 e00 = this.a();
        return e00 instanceof z0 && ((i0)(((z0)e00))).getVarargElementType() != null;
    }

    @Override
    public String toString() {
        return ReflectionObjectRenderer.INSTANCE.renderParameter(this);
    }
}

