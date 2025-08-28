package kotlin.reflect.jvm.internal;

import U7.a;
import java.lang.reflect.Array;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.collections.i0;
import kotlin.collections.m0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.KParameter.Kind;
import kotlin.reflect.KVisibility;
import kotlin.reflect.c;
import kotlin.reflect.full.IllegalCallableAccessException;
import kotlin.reflect.jvm.b;
import kotlin.reflect.jvm.d;
import kotlin.reflect.jvm.internal.calls.e;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.e0;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.q;

public abstract class KCallableImpl implements c, L {
    public final N b;
    public final N c;
    public final N d;
    public final N e;
    public final N f;

    public KCallableImpl() {
        super();
        N n0 = Q.lazySoft(new a() {
            {
                KCallableImpl.this = kCallableImpl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return Z.computeAnnotations(KCallableImpl.this.getDescriptor());
            }
        });
        A.checkNotNullExpressionValue(n0, "lazySoft { descriptor.computeAnnotations() }");
        this.b = n0;
        N n1 = Q.lazySoft(new a() {
            {
                KCallableImpl.this = kCallableImpl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final ArrayList invoke() {
                int v1;
                kotlin.reflect.jvm.internal.impl.descriptors.c c0 = KCallableImpl.this.getDescriptor();
                ArrayList arrayList0 = new ArrayList();
                int v = 0;
                if(KCallableImpl.this.isBound()) {
                    v1 = 0;
                }
                else {
                    k0 k00 = Z.getInstanceReceiverParameter(c0);
                    if(k00 == null) {
                        v1 = 0;
                    }
                    else {
                        kotlin.reflect.jvm.internal.KCallableImpl._parameters.1.1 kCallableImpl$_parameters$1$10 = new a() {
                            final k0 $instanceReceiver;

                            {
                                this.$instanceReceiver = k00;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                return this.invoke();
                            }

                            public final e0 invoke() {
                                return this.$instanceReceiver;
                            }
                        };
                        arrayList0.add(new KParameterImpl(KCallableImpl.this, 0, KParameter.Kind.INSTANCE, kCallableImpl$_parameters$1$10));
                        v1 = 1;
                    }
                    k0 k01 = c0.getExtensionReceiverParameter();
                    if(k01 != null) {
                        kotlin.reflect.jvm.internal.KCallableImpl._parameters.1.2 kCallableImpl$_parameters$1$20 = new a() {
                            final k0 $extensionReceiver;

                            {
                                this.$extensionReceiver = k00;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                return this.invoke();
                            }

                            public final e0 invoke() {
                                return this.$extensionReceiver;
                            }
                        };
                        arrayList0.add(new KParameterImpl(KCallableImpl.this, v1, KParameter.Kind.EXTENSION_RECEIVER, kCallableImpl$_parameters$1$20));
                        ++v1;
                    }
                }
                int v2 = c0.getValueParameters().size();
                while(v < v2) {
                    kotlin.reflect.jvm.internal.KCallableImpl._parameters.1.3 kCallableImpl$_parameters$1$30 = new a(v) {
                        final kotlin.reflect.jvm.internal.impl.descriptors.c $descriptor;
                        final int $i;

                        {
                            this.$descriptor = c0;
                            this.$i = v;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            return this.invoke();
                        }

                        public final e0 invoke() {
                            Object object0 = this.$descriptor.getValueParameters().get(this.$i);
                            A.checkNotNullExpressionValue(object0, "descriptor.valueParameters[i]");
                            return (e0)object0;
                        }
                    };
                    arrayList0.add(new KParameterImpl(KCallableImpl.this, v1, KParameter.Kind.VALUE, kCallableImpl$_parameters$1$30));
                    ++v;
                    ++v1;
                }
                if(KCallableImpl.this.b() && c0 instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.a && arrayList0.size() > 1) {
                    m0.sortWith(arrayList0, new s());
                }
                arrayList0.trimToSize();
                return arrayList0;
            }
        });
        A.checkNotNullExpressionValue(n1, "lazySoft {\n        val d…ze()\n        result\n    }");
        this.c = n1;
        N n2 = Q.lazySoft(new a() {
            {
                KCallableImpl.this = kCallableImpl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final KTypeImpl invoke() {
                kotlin.reflect.jvm.internal.impl.types.L l0 = KCallableImpl.this.getDescriptor().getReturnType();
                A.checkNotNull(l0);
                return new KTypeImpl(l0, new a() {
                    {
                        KCallableImpl.this = kCallableImpl0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }

                    public final Type invoke() {
                        Type type0 = KCallableImpl.access$extractContinuationArgument(KCallableImpl.this);
                        return type0 == null ? KCallableImpl.this.getCaller().getReturnType() : type0;
                    }
                });
            }
        });
        A.checkNotNullExpressionValue(n2, "lazySoft {\n        KType…eturnType\n        }\n    }");
        this.d = n2;
        N n3 = Q.lazySoft(new a() {
            {
                KCallableImpl.this = kCallableImpl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                List list0 = KCallableImpl.this.getDescriptor().getTypeParameters();
                A.checkNotNullExpressionValue(list0, "descriptor.typeParameters");
                KCallableImpl kCallableImpl0 = KCallableImpl.this;
                List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                for(Object object0: list0) {
                    A.checkNotNullExpressionValue(((v0)object0), "descriptor");
                    list1.add(new KTypeParameterImpl(kCallableImpl0, ((v0)object0)));
                }
                return list1;
            }
        });
        A.checkNotNullExpressionValue(n3, "lazySoft {\n        descr…this, descriptor) }\n    }");
        this.e = n3;
        N n4 = Q.lazySoft(new a() {
            {
                KCallableImpl.this = kCallableImpl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Object[] invoke() {
                int v = KCallableImpl.this.getParameters().size();
                int v1 = KCallableImpl.this.isSuspend() + v;
                int v2 = (KCallableImpl.this.getParameters().size() + 0x1F) / 0x20;
                Object[] arr_object = new Object[v1 + v2 + 1];
                Iterable iterable0 = KCallableImpl.this.getParameters();
                KCallableImpl kCallableImpl0 = KCallableImpl.this;
                for(Object object0: iterable0) {
                    KParameterImpl kParameterImpl0 = (KParameterImpl)(((q)object0));
                    if(kParameterImpl0.isOptional() && !Z.isInlineClassType(kParameterImpl0.getType())) {
                        arr_object[kParameterImpl0.getIndex()] = Z.defaultPrimitiveValue(d.getJavaType(kParameterImpl0.getType()));
                    }
                    else if(kParameterImpl0.isVararg()) {
                        arr_object[kParameterImpl0.getIndex()] = KCallableImpl.access$defaultEmptyArray(kCallableImpl0, kParameterImpl0.getType());
                    }
                }
                for(int v3 = 0; v3 < v2; ++v3) {
                    arr_object[v1 + v3] = 0;
                }
                return arr_object;
            }
        });
        A.checkNotNullExpressionValue(n4, "lazySoft {\n        val p…\n\n        arguments\n    }");
        this.f = n4;
    }

    public static Object a(kotlin.reflect.A a0) {
        Class class0 = T7.a.getJavaClass(b.getJvmErasure(a0));
        if(!class0.isArray()) {
            throw new KotlinReflectionInternalError("Cannot instantiate the default empty array of type " + class0.getSimpleName() + ", because it is not an array type");
        }
        Object object0 = Array.newInstance(class0.getComponentType(), 0);
        A.checkNotNullExpressionValue(object0, "type.jvmErasure.java.run…\"\n            )\n        }");
        return object0;
    }

    public static final Object access$defaultEmptyArray(KCallableImpl kCallableImpl0, kotlin.reflect.A a0) {
        kCallableImpl0.getClass();
        return KCallableImpl.a(a0);
    }

    public static final Type access$extractContinuationArgument(KCallableImpl kCallableImpl0) {
        if(kCallableImpl0.isSuspend()) {
            Object object0 = s0.lastOrNull(kCallableImpl0.getCaller().getParameterTypes());
            ParameterizedType parameterizedType0 = object0 instanceof ParameterizedType ? ((ParameterizedType)object0) : null;
            if(A.areEqual((parameterizedType0 == null ? null : parameterizedType0.getRawType()), kotlin.coroutines.d.class)) {
                Type[] arr_type = parameterizedType0.getActualTypeArguments();
                A.checkNotNullExpressionValue(arr_type, "continuationType.actualTypeArguments");
                Object object1 = b0.single(arr_type);
                WildcardType wildcardType0 = object1 instanceof WildcardType ? ((WildcardType)object1) : null;
                if(wildcardType0 != null) {
                    Type[] arr_type1 = wildcardType0.getLowerBounds();
                    return arr_type1 == null ? null : ((Type)b0.first(arr_type1));
                }
            }
        }
        return null;
    }

    // 去混淆评级： 低(20)
    public final boolean b() {
        return A.areEqual(this.getName(), "<init>") && this.getContainer().getJClass().isAnnotation();
    }

    @Override  // kotlin.reflect.c
    public Object call(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "args");
        try {
            return this.getCaller().call(arr_object);
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new IllegalCallableAccessException(illegalAccessException0);
        }
    }

    @Override  // kotlin.reflect.c
    public Object callBy(Map map0) {
        Object object1;
        A.checkNotNullParameter(map0, "args");
        if(this.b()) {
            Iterable iterable0 = this.getParameters();
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                q q0 = (q)object0;
                if(map0.containsKey(q0)) {
                    object1 = map0.get(q0);
                    if(object1 == null) {
                        throw new IllegalArgumentException("Annotation argument value cannot be null (" + q0 + ')');
                    }
                }
                else if(((KParameterImpl)q0).isOptional()) {
                    object1 = null;
                }
                else {
                    if(!((KParameterImpl)q0).isVararg()) {
                        throw new IllegalArgumentException("No argument provided for a required parameter: " + ((KParameterImpl)q0));
                    }
                    object1 = KCallableImpl.a(((KParameterImpl)q0).getType());
                }
                arrayList0.add(object1);
            }
            e e0 = this.getDefaultCaller();
            if(e0 != null) {
                try {
                    return e0.call(arrayList0.toArray(new Object[0]));
                }
                catch(IllegalAccessException illegalAccessException0) {
                    throw new IllegalCallableAccessException(illegalAccessException0);
                }
            }
            throw new KotlinReflectionInternalError("This callable does not support a default call: " + this.getDescriptor());
        }
        return this.callDefaultMethod$kotlin_reflection(map0, null);
    }

    public final Object callDefaultMethod$kotlin_reflection(Map map0, kotlin.coroutines.d d0) {
        A.checkNotNullParameter(map0, "args");
        List list0 = this.getParameters();
        boolean z = false;
        if(list0.isEmpty()) {
            try {
                return this.getCaller().call((this.isSuspend() ? new kotlin.coroutines.d[]{d0} : new kotlin.coroutines.d[0]));
            }
            catch(IllegalAccessException illegalAccessException0) {
                throw new IllegalCallableAccessException(illegalAccessException0);
            }
        }
        int v = this.isSuspend() + list0.size();
        Object[] arr_object = (Object[])((Object[])this.f.invoke()).clone();
        if(this.isSuspend()) {
            arr_object[list0.size()] = d0;
        }
        int v1 = 0;
        for(Object object0: list0) {
            q q0 = (q)object0;
            if(map0.containsKey(q0)) {
                arr_object[((KParameterImpl)q0).getIndex()] = map0.get(((KParameterImpl)q0));
            }
            else if(((KParameterImpl)q0).isOptional()) {
                int v2 = v1 / 0x20 + v;
                Object object1 = arr_object[v2];
                A.checkNotNull(object1, "null cannot be cast to non-null type kotlin.Int");
                arr_object[v2] = (int)(((int)(((Integer)object1))) | 1 << v1 % 0x20);
                z = true;
            }
            else if(!((KParameterImpl)q0).isVararg()) {
                throw new IllegalArgumentException("No argument provided for a required parameter: " + ((KParameterImpl)q0));
            }
            if(((KParameterImpl)q0).getKind() == KParameter.Kind.VALUE) {
                ++v1;
            }
        }
        if(!z) {
            try {
                e e0 = this.getCaller();
                Object[] arr_object1 = Arrays.copyOf(arr_object, v);
                A.checkNotNullExpressionValue(arr_object1, "copyOf(this, newSize)");
                return e0.call(arr_object1);
            }
            catch(IllegalAccessException illegalAccessException1) {
                throw new IllegalCallableAccessException(illegalAccessException1);
            }
        }
        e e1 = this.getDefaultCaller();
        if(e1 != null) {
            try {
                return e1.call(arr_object);
            }
            catch(IllegalAccessException illegalAccessException2) {
                throw new IllegalCallableAccessException(illegalAccessException2);
            }
        }
        throw new KotlinReflectionInternalError("This callable does not support a default call: " + this.getDescriptor());
    }

    @Override  // kotlin.reflect.c
    public List getAnnotations() {
        Object object0 = this.b.invoke();
        A.checkNotNullExpressionValue(object0, "_annotations()");
        return (List)object0;
    }

    public abstract e getCaller();

    public abstract KDeclarationContainerImpl getContainer();

    public abstract e getDefaultCaller();

    public abstract kotlin.reflect.jvm.internal.impl.descriptors.c getDescriptor();

    @Override  // kotlin.reflect.c
    public abstract String getName();

    @Override  // kotlin.reflect.c
    public List getParameters() {
        Object object0 = this.c.invoke();
        A.checkNotNullExpressionValue(object0, "_parameters()");
        return (List)object0;
    }

    @Override  // kotlin.reflect.c
    public kotlin.reflect.A getReturnType() {
        Object object0 = this.d.invoke();
        A.checkNotNullExpressionValue(object0, "_returnType()");
        return (kotlin.reflect.A)object0;
    }

    @Override  // kotlin.reflect.c
    public List getTypeParameters() {
        Object object0 = this.e.invoke();
        A.checkNotNullExpressionValue(object0, "_typeParameters()");
        return (List)object0;
    }

    @Override  // kotlin.reflect.c
    public KVisibility getVisibility() {
        G g0 = this.getDescriptor().getVisibility();
        A.checkNotNullExpressionValue(g0, "descriptor.visibility");
        return Z.toKVisibility(g0);
    }

    @Override  // kotlin.reflect.c
    public boolean isAbstract() {
        return this.getDescriptor().getModality() == Modality.ABSTRACT;
    }

    public abstract boolean isBound();

    @Override  // kotlin.reflect.c
    public boolean isFinal() {
        return this.getDescriptor().getModality() == Modality.FINAL;
    }

    @Override  // kotlin.reflect.c
    public boolean isOpen() {
        return this.getDescriptor().getModality() == Modality.OPEN;
    }

    @Override  // kotlin.reflect.c
    public abstract boolean isSuspend();
}

