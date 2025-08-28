package kotlin.reflect.jvm.internal;

import U7.a;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.B;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.E;
import kotlin.reflect.f;
import kotlin.reflect.jvm.b;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.I;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.R0;
import kotlin.reflect.z;

public final class KTypeImpl implements B {
    public final L b;
    public final N c;
    public final N d;
    public final N e;
    public static final z[] f;

    static {
        KTypeImpl.f = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KTypeImpl.class), "classifier", "getClassifier()Lkotlin/reflect/KClassifier;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KTypeImpl.class), "arguments", "getArguments()Ljava/util/List;"))};
    }

    public KTypeImpl(L l0, a a0) {
        A.checkNotNullParameter(l0, "type");
        super();
        this.b = l0;
        N n0 = null;
        N n1 = a0 instanceof N ? ((N)a0) : null;
        if(n1 != null) {
            n0 = n1;
        }
        else if(a0 != null) {
            n0 = Q.lazySoft(a0);
        }
        this.c = n0;
        this.d = Q.lazySoft(new a() {
            {
                KTypeImpl.this = kTypeImpl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final f invoke() {
                return KTypeImpl.access$convert(KTypeImpl.this, KTypeImpl.this.getType());
            }
        });
        this.e = Q.lazySoft(new a(a0) {
            final a $computeJavaType;

            {
                KTypeImpl.this = kTypeImpl0;
                this.$computeJavaType = a0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                E e0;
                List list0 = KTypeImpl.this.getType().getArguments();
                if(list0.isEmpty()) {
                    return h0.emptyList();
                }
                kotlin.reflect.jvm.internal.KTypeImpl.arguments.2.parameterizedTypeArguments.2 kTypeImpl$arguments$2$parameterizedTypeArguments$20 = new a() {
                    {
                        KTypeImpl.this = kTypeImpl0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }

                    public final List invoke() {
                        Type type0 = KTypeImpl.this.getJavaType();
                        A.checkNotNull(type0);
                        return ReflectClassUtilKt.getParameterizedTypeArguments(type0);
                    }
                };
                l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, kTypeImpl$arguments$2$parameterizedTypeArguments$20);
                a a0 = this.$computeJavaType;
                KTypeImpl kTypeImpl0 = KTypeImpl.this;
                List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                int v = 0;
                for(Object object0: list0) {
                    if(v < 0) {
                        h0.throwIndexOverflow();
                    }
                    if(((E0)object0).isStarProjection()) {
                        e0 = E.Companion.getSTAR();
                    }
                    else {
                        L l1 = ((E0)object0).getType();
                        A.checkNotNullExpressionValue(l1, "typeProjection.type");
                        KTypeImpl kTypeImpl1 = new KTypeImpl(l1, (a0 == null ? null : new a(v, l0) {
                            final int $i;
                            final l $parameterizedTypeArguments$delegate;

                            {
                                KTypeImpl.this = kTypeImpl0;
                                this.$i = v;
                                this.$parameterizedTypeArguments$delegate = l0;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                return this.invoke();
                            }

                            public final Type invoke() {
                                Type type1;
                                Type type0 = KTypeImpl.this.getJavaType();
                                if(type0 instanceof Class) {
                                    type1 = ((Class)type0).isArray() ? ((Class)type0).getComponentType() : Object.class;
                                    A.checkNotNullExpressionValue(type1, "{\n                      …                        }");
                                    return type1;
                                }
                                if(type0 instanceof GenericArrayType) {
                                    if(this.$i != 0) {
                                        throw new KotlinReflectionInternalError("Array type has been queried for a non-0th argument: " + KTypeImpl.this);
                                    }
                                    type1 = ((GenericArrayType)type0).getGenericComponentType();
                                    A.checkNotNullExpressionValue(type1, "{\n                      …                        }");
                                    return type1;
                                }
                                if(!(type0 instanceof ParameterizedType)) {
                                    throw new KotlinReflectionInternalError("Non-generic type has been queried for arguments: " + KTypeImpl.this);
                                }
                                type1 = (Type)kotlin.reflect.jvm.internal.KTypeImpl.arguments.2.invoke$lambda$0(this.$parameterizedTypeArguments$delegate).get(this.$i);
                                if(type1 instanceof WildcardType) {
                                    Type[] arr_type = ((WildcardType)type1).getLowerBounds();
                                    A.checkNotNullExpressionValue(arr_type, "argument.lowerBounds");
                                    Type type2 = (Type)b0.firstOrNull(arr_type);
                                    if(type2 == null) {
                                        Type[] arr_type1 = ((WildcardType)type1).getUpperBounds();
                                        A.checkNotNullExpressionValue(arr_type1, "argument.upperBounds");
                                        type1 = (Type)b0.first(arr_type1);
                                    }
                                    else {
                                        type1 = type2;
                                    }
                                }
                                A.checkNotNullExpressionValue(type1, "{\n                      …                        }");
                                return type1;
                            }
                        }));
                        switch(J.$EnumSwitchMapping$0[((E0)object0).getProjectionKind().ordinal()]) {
                            case 1: {
                                e0 = E.Companion.invariant(kTypeImpl1);
                                break;
                            }
                            case 2: {
                                e0 = E.Companion.contravariant(kTypeImpl1);
                                break;
                            }
                            case 3: {
                                e0 = E.Companion.covariant(kTypeImpl1);
                                break;
                            }
                            default: {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                    }
                    list1.add(e0);
                    ++v;
                }
                return list1;
            }

            private static final List invoke$lambda$0(l l0) {
                return (List)l0.getValue();
            }
        });
    }

    public KTypeImpl(L l0, a a0, int v, s s0) {
        if((v & 2) != 0) {
            a0 = null;
        }
        this(l0, a0);
    }

    public final f a(L l0) {
        h h0 = l0.getConstructor().getDeclarationDescriptor();
        if(h0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.f) {
            Class class0 = Z.toJavaClass(((kotlin.reflect.jvm.internal.impl.descriptors.f)h0));
            if(class0 == null) {
                return null;
            }
            if(class0.isArray()) {
                E0 e00 = (E0)s0.singleOrNull(l0.getArguments());
                if(e00 != null) {
                    L l1 = e00.getType();
                    if(l1 != null) {
                        f f0 = this.a(l1);
                        if(f0 == null) {
                            throw new KotlinReflectionInternalError("Cannot determine classifier for array element type: " + this);
                        }
                        return new KClassImpl(Z.createArrayType(T7.a.getJavaClass(b.getJvmErasure(f0))));
                    }
                }
                return new KClassImpl(class0);
            }
            if(!R0.isNullableType(l0)) {
                Class class1 = ReflectClassUtilKt.getPrimitiveByWrapper(class0);
                if(class1 != null) {
                    class0 = class1;
                }
                return new KClassImpl(class0);
            }
            return new KClassImpl(class0);
        }
        if(h0 instanceof v0) {
            return new KTypeParameterImpl(null, ((v0)h0));
        }
        if(h0 instanceof u0) {
            throw new NotImplementedError("An operation is not implemented: Type alias classifiers are not yet supported");
        }
        return null;
    }

    public static final f access$convert(KTypeImpl kTypeImpl0, L l0) {
        return kTypeImpl0.a(l0);
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof KTypeImpl && A.areEqual(this.b, ((KTypeImpl)object0).b) && A.areEqual(this.getClassifier(), ((KTypeImpl)object0).getClassifier()) && A.areEqual(this.getArguments(), ((KTypeImpl)object0).getArguments());
    }

    @Override  // kotlin.jvm.internal.B
    public List getAnnotations() {
        return Z.computeAnnotations(this.b);
    }

    @Override  // kotlin.jvm.internal.B
    public List getArguments() {
        Object object0 = this.e.getValue(this, KTypeImpl.f[1]);
        A.checkNotNullExpressionValue(object0, "<get-arguments>(...)");
        return (List)object0;
    }

    @Override  // kotlin.jvm.internal.B
    public f getClassifier() {
        return (f)this.d.getValue(this, KTypeImpl.f[0]);
    }

    @Override  // kotlin.jvm.internal.B
    public Type getJavaType() {
        return this.c == null ? null : ((Type)this.c.invoke());
    }

    public final L getType() {
        return this.b;
    }

    @Override
    public int hashCode() {
        int v = this.b.hashCode();
        f f0 = this.getClassifier();
        return f0 == null ? this.getArguments().hashCode() + v * 961 : this.getArguments().hashCode() + (v * 0x1F + f0.hashCode()) * 0x1F;
    }

    @Override  // kotlin.jvm.internal.B
    public boolean isMarkedNullable() {
        return this.b.isMarkedNullable();
    }

    public final KTypeImpl makeNullableAsSpecified$kotlin_reflection(boolean z) {
        L l0 = this.b;
        if(!I.isFlexible(l0) && this.isMarkedNullable() == z) {
            return this;
        }
        L l1 = R0.makeNullableAsSpecified(l0, z);
        A.checkNotNullExpressionValue(l1, "makeNullableAsSpecified(type, nullable)");
        return new KTypeImpl(l1, this.c);
    }

    @Override
    public String toString() {
        return ReflectionObjectRenderer.INSTANCE.renderType(this.b);
    }
}

