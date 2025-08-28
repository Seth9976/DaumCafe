package kotlin.reflect.jvm.internal;

import U7.a;
import androidx.compose.animation.j0;
import e8.m;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.builtins.d;
import kotlin.reflect.jvm.internal.impl.builtins.e;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.l;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.r;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.z;

public final class KClassImpl.Data extends KDeclarationContainerImpl.Data {
    public final N c;
    public final N d;
    public final N e;
    public final N f;
    public final N g;
    public final N h;
    public final O i;
    public final N j;
    public final N k;
    public final N l;
    public final N m;
    public final N n;
    public final N o;
    public final N p;
    public final N q;
    public final N r;
    public final N s;
    public final N t;
    public static final z[] u;

    static {
        KClassImpl.Data.u = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KClassImpl.Data.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KClassImpl.Data.class), "annotations", "getAnnotations()Ljava/util/List;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KClassImpl.Data.class), "simpleName", "getSimpleName()Ljava/lang/String;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KClassImpl.Data.class), "qualifiedName", "getQualifiedName()Ljava/lang/String;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KClassImpl.Data.class), "constructors", "getConstructors()Ljava/util/Collection;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KClassImpl.Data.class), "nestedClasses", "getNestedClasses()Ljava/util/Collection;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KClassImpl.Data.class), "objectInstance", "getObjectInstance()Ljava/lang/Object;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KClassImpl.Data.class), "typeParameters", "getTypeParameters()Ljava/util/List;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KClassImpl.Data.class), "supertypes", "getSupertypes()Ljava/util/List;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KClassImpl.Data.class), "sealedSubclasses", "getSealedSubclasses()Ljava/util/List;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KClassImpl.Data.class), "declaredNonStaticMembers", "getDeclaredNonStaticMembers()Ljava/util/Collection;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KClassImpl.Data.class), "declaredStaticMembers", "getDeclaredStaticMembers()Ljava/util/Collection;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KClassImpl.Data.class), "inheritedNonStaticMembers", "getInheritedNonStaticMembers()Ljava/util/Collection;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KClassImpl.Data.class), "inheritedStaticMembers", "getInheritedStaticMembers()Ljava/util/Collection;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KClassImpl.Data.class), "allNonStaticMembers", "getAllNonStaticMembers()Ljava/util/Collection;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KClassImpl.Data.class), "allStaticMembers", "getAllStaticMembers()Ljava/util/Collection;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KClassImpl.Data.class), "declaredMembers", "getDeclaredMembers()Ljava/util/Collection;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KClassImpl.Data.class), "allMembers", "getAllMembers()Ljava/util/Collection;"))};
    }

    public KClassImpl.Data(KClassImpl kClassImpl0) {
        super(kClassImpl0);
        this.c = Q.lazySoft(new a() {
            {
                KClassImpl.this = kClassImpl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final f invoke() {
                c c0 = KClassImpl.access$getClassId(KClassImpl.this);
                m m0 = ((KClassImpl.Data)KClassImpl.this.getData().invoke()).getModuleData();
                f f0 = c0.isLocal() ? m0.getDeserialization().deserializeClass(c0) : FindClassInModuleKt.findClassAcrossModuleDependencies(m0.getModule(), c0);
                if(f0 != null) {
                    return f0;
                }
                KClassImpl.access$reportUnresolvedClass(KClassImpl.this);
                throw null;
            }
        });
        this.d = Q.lazySoft(new a() {
            {
                KClassImpl.Data.this = kClassImpl$Data0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return Z.computeAnnotations(KClassImpl.Data.this.getDescriptor());
            }
        });
        this.e = Q.lazySoft(new a(this) {
            {
                KClassImpl.this = kClassImpl0;
                KClassImpl.Data.this = kClassImpl$Data0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final String invoke() {
                if(KClassImpl.this.getJClass().isAnonymousClass()) {
                    return null;
                }
                c c0 = KClassImpl.access$getClassId(KClassImpl.this);
                if(c0.isLocal()) {
                    return KClassImpl.Data.access$calculateLocalClassName(KClassImpl.Data.this, KClassImpl.this.getJClass());
                }
                String s = c0.getShortClassName().asString();
                A.checkNotNullExpressionValue(s, "classId.shortClassName.asString()");
                return s;
            }
        });
        this.f = Q.lazySoft(new a() {
            {
                KClassImpl.this = kClassImpl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final String invoke() {
                if(KClassImpl.this.getJClass().isAnonymousClass()) {
                    return null;
                }
                c c0 = KClassImpl.access$getClassId(KClassImpl.this);
                return c0.isLocal() ? null : c0.asSingleFqName().asString();
            }
        });
        this.g = Q.lazySoft(new a() {
            {
                KClassImpl.this = kClassImpl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                Iterable iterable0 = KClassImpl.this.getConstructorDescriptors();
                KClassImpl kClassImpl0 = KClassImpl.this;
                List list0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                for(Object object0: iterable0) {
                    list0.add(new y(kClassImpl0, ((l)object0)));
                }
                return list0;
            }
        });
        this.h = Q.lazySoft(new a() {
            {
                KClassImpl.Data.this = kClassImpl$Data0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                o o0 = KClassImpl.Data.this.getDescriptor().getUnsubstitutedInnerClassesScope();
                A.checkNotNullExpressionValue(o0, "descriptor.unsubstitutedInnerClassesScope");
                Iterable iterable0 = r.getContributedDescriptors$default(o0, null, null, 3, null);
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: iterable0) {
                    if(!kotlin.reflect.jvm.internal.impl.resolve.f.isEnumEntry(((kotlin.reflect.jvm.internal.impl.descriptors.m)object0))) {
                        arrayList0.add(object0);
                    }
                }
                List list0 = new ArrayList();
                for(Object object1: arrayList0) {
                    kotlin.reflect.jvm.internal.impl.descriptors.m m0 = (kotlin.reflect.jvm.internal.impl.descriptors.m)object1;
                    f f0 = m0 instanceof f ? ((f)m0) : null;
                    Class class0 = f0 == null ? null : Z.toJavaClass(f0);
                    KClassImpl kClassImpl0 = class0 == null ? null : new KClassImpl(class0);
                    if(kClassImpl0 != null) {
                        list0.add(kClassImpl0);
                    }
                }
                return list0;
            }
        });
        this.i = Q.lazy(new a(kClassImpl0) {
            {
                KClassImpl.Data.this = kClassImpl$Data0;
                KClassImpl.this = kClassImpl0;
                super(0);
            }

            @Override  // U7.a
            public final Object invoke() {
                f f0 = KClassImpl.Data.this.getDescriptor();
                if(f0.getKind() != ClassKind.OBJECT) {
                    return null;
                }
                Object object0 = (!f0.isCompanionObject() || e.isMappedIntrinsicCompanionObject(d.INSTANCE, f0) ? KClassImpl.this.getJClass().getDeclaredField("INSTANCE") : KClassImpl.this.getJClass().getEnclosingClass().getDeclaredField(f0.getName().asString())).get(null);
                A.checkNotNull(object0, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl");
                return object0;
            }
        });
        this.j = Q.lazySoft(new a(kClassImpl0) {
            {
                KClassImpl.Data.this = kClassImpl$Data0;
                KClassImpl.this = kClassImpl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                List list0 = KClassImpl.Data.this.getDescriptor().getDeclaredTypeParameters();
                A.checkNotNullExpressionValue(list0, "descriptor.declaredTypeParameters");
                KClassImpl kClassImpl0 = KClassImpl.this;
                List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                for(Object object0: list0) {
                    A.checkNotNullExpressionValue(((v0)object0), "descriptor");
                    list1.add(new KTypeParameterImpl(kClassImpl0, ((v0)object0)));
                }
                return list1;
            }
        });
        this.k = Q.lazySoft(new a(kClassImpl0) {
            {
                KClassImpl.Data.this = kClassImpl$Data0;
                KClassImpl.this = kClassImpl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                Collection collection0 = KClassImpl.Data.this.getDescriptor().getTypeConstructor().getSupertypes();
                A.checkNotNullExpressionValue(collection0, "descriptor.typeConstructor.supertypes");
                ArrayList arrayList0 = new ArrayList(collection0.size());
                KClassImpl.Data kClassImpl$Data0 = KClassImpl.Data.this;
                KClassImpl kClassImpl0 = KClassImpl.this;
                for(Object object0: collection0) {
                    A.checkNotNullExpressionValue(((L)object0), "kotlinType");
                    arrayList0.add(new KTypeImpl(((L)object0), new a(kClassImpl$Data0, kClassImpl0) {
                        final L $kotlinType;

                        {
                            this.$kotlinType = l0;
                            KClassImpl.Data.this = kClassImpl$Data0;
                            KClassImpl.this = kClassImpl0;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            return this.invoke();
                        }

                        public final Type invoke() {
                            Type type0;
                            h h0 = this.$kotlinType.getConstructor().getDeclarationDescriptor();
                            if(!(h0 instanceof f)) {
                                throw new KotlinReflectionInternalError("Supertype not a class: " + h0);
                            }
                            Class class0 = Z.toJavaClass(((f)h0));
                            if(class0 == null) {
                                throw new KotlinReflectionInternalError("Unsupported superclass of " + KClassImpl.Data.this + ": " + h0);
                            }
                            if(A.areEqual(KClassImpl.this.getJClass().getSuperclass(), class0)) {
                                type0 = KClassImpl.this.getJClass().getGenericSuperclass();
                                A.checkNotNullExpressionValue(type0, "{\n                      …ass\n                    }");
                                return type0;
                            }
                            Class[] arr_class = KClassImpl.this.getJClass().getInterfaces();
                            A.checkNotNullExpressionValue(arr_class, "jClass.interfaces");
                            int v = b0.indexOf(arr_class, class0);
                            if(v < 0) {
                                throw new KotlinReflectionInternalError("No superclass of " + KClassImpl.Data.this + " in Java reflection for " + h0);
                            }
                            type0 = KClassImpl.this.getJClass().getGenericInterfaces()[v];
                            A.checkNotNullExpressionValue(type0, "{\n                      …ex]\n                    }");
                            return type0;
                        }
                    }));
                }
                if(!n.isSpecialClassWithNoSupertypes(KClassImpl.Data.this.getDescriptor())) {
                    if(!arrayList0.isEmpty()) {
                        for(Object object1: arrayList0) {
                            ClassKind classKind0 = kotlin.reflect.jvm.internal.impl.resolve.f.getClassDescriptorForType(((KTypeImpl)object1).getType()).getKind();
                            A.checkNotNullExpressionValue(classKind0, "getClassDescriptorForType(it.type).kind");
                            if(classKind0 != ClassKind.INTERFACE && classKind0 != ClassKind.ANNOTATION_CLASS) {
                                return kotlin.reflect.jvm.internal.impl.utils.a.compact(arrayList0);
                            }
                        }
                    }
                    T t0 = DescriptorUtilsKt.getBuiltIns(KClassImpl.Data.this.getDescriptor()).getAnyType();
                    A.checkNotNullExpressionValue(t0, "descriptor.builtIns.anyType");
                    arrayList0.add(new KTypeImpl(t0, kotlin.reflect.jvm.internal.KClassImpl.Data.supertypes.2.3.INSTANCE));
                }
                return kotlin.reflect.jvm.internal.impl.utils.a.compact(arrayList0);

                @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001A\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Ljava/lang/reflect/Type;", "T", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
                final class kotlin.reflect.jvm.internal.KClassImpl.Data.supertypes.2.3 extends Lambda implements a {
                    public static final kotlin.reflect.jvm.internal.KClassImpl.Data.supertypes.2.3 INSTANCE;

                    static {
                        kotlin.reflect.jvm.internal.KClassImpl.Data.supertypes.2.3.INSTANCE = new kotlin.reflect.jvm.internal.KClassImpl.Data.supertypes.2.3();
                    }

                    public kotlin.reflect.jvm.internal.KClassImpl.Data.supertypes.2.3() {
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }

                    public final Type invoke() {
                        return Object.class;
                    }
                }

            }
        });
        this.l = Q.lazySoft(new a() {
            {
                KClassImpl.Data.this = kClassImpl$Data0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                Collection collection0 = KClassImpl.Data.this.getDescriptor().getSealedSubclasses();
                A.checkNotNullExpressionValue(collection0, "descriptor.sealedSubclasses");
                List list0 = new ArrayList();
                for(Object object0: collection0) {
                    A.checkNotNull(((f)object0), "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    Class class0 = Z.toJavaClass(((f)object0));
                    KClassImpl kClassImpl0 = class0 == null ? null : new KClassImpl(class0);
                    if(kClassImpl0 != null) {
                        list0.add(kClassImpl0);
                    }
                }
                return list0;
            }
        });
        this.m = Q.lazySoft(new a() {
            {
                KClassImpl.this = kClassImpl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Collection invoke() {
                o o0 = KClassImpl.this.getMemberScope$kotlin_reflection();
                return KClassImpl.this.b(o0, KDeclarationContainerImpl.MemberBelonginess.DECLARED);
            }
        });
        this.n = Q.lazySoft(new a() {
            {
                KClassImpl.this = kClassImpl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Collection invoke() {
                o o0 = KClassImpl.this.getStaticScope$kotlin_reflection();
                return KClassImpl.this.b(o0, KDeclarationContainerImpl.MemberBelonginess.DECLARED);
            }
        });
        this.o = Q.lazySoft(new a() {
            {
                KClassImpl.this = kClassImpl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Collection invoke() {
                o o0 = KClassImpl.this.getMemberScope$kotlin_reflection();
                return KClassImpl.this.b(o0, KDeclarationContainerImpl.MemberBelonginess.INHERITED);
            }
        });
        this.p = Q.lazySoft(new a() {
            {
                KClassImpl.this = kClassImpl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Collection invoke() {
                o o0 = KClassImpl.this.getStaticScope$kotlin_reflection();
                return KClassImpl.this.b(o0, KDeclarationContainerImpl.MemberBelonginess.INHERITED);
            }
        });
        this.q = Q.lazySoft(new a() {
            {
                KClassImpl.Data.this = kClassImpl$Data0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return s0.plus(KClassImpl.Data.this.getDeclaredNonStaticMembers(), KClassImpl.Data.access$getInheritedNonStaticMembers(KClassImpl.Data.this));
            }
        });
        this.r = Q.lazySoft(new a() {
            {
                KClassImpl.Data.this = kClassImpl$Data0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return s0.plus(KClassImpl.Data.access$getDeclaredStaticMembers(KClassImpl.Data.this), KClassImpl.Data.access$getInheritedStaticMembers(KClassImpl.Data.this));
            }
        });
        this.s = Q.lazySoft(new a() {
            {
                KClassImpl.Data.this = kClassImpl$Data0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return s0.plus(KClassImpl.Data.this.getDeclaredNonStaticMembers(), KClassImpl.Data.access$getDeclaredStaticMembers(KClassImpl.Data.this));
            }
        });
        this.t = Q.lazySoft(new a() {
            {
                KClassImpl.Data.this = kClassImpl$Data0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return s0.plus(KClassImpl.Data.this.getAllNonStaticMembers(), KClassImpl.Data.this.getAllStaticMembers());
            }
        });
    }

    public static final String access$calculateLocalClassName(KClassImpl.Data kClassImpl$Data0, Class class0) {
        kClassImpl$Data0.getClass();
        String s = class0.getSimpleName();
        Method method0 = class0.getEnclosingMethod();
        if(method0 != null) {
            StringBuilder stringBuilder0 = j0.t(s, "name");
            stringBuilder0.append(method0.getName());
            stringBuilder0.append('$');
            return kotlin.text.T.substringAfter$default(s, stringBuilder0.toString(), null, 2, null);
        }
        Constructor constructor0 = class0.getEnclosingConstructor();
        if(constructor0 != null) {
            StringBuilder stringBuilder1 = j0.t(s, "name");
            stringBuilder1.append(constructor0.getName());
            stringBuilder1.append('$');
            return kotlin.text.T.substringAfter$default(s, stringBuilder1.toString(), null, 2, null);
        }
        A.checkNotNullExpressionValue(s, "name");
        return kotlin.text.T.substringAfter$default(s, '$', null, 2, null);
    }

    public static final Collection access$getDeclaredStaticMembers(KClassImpl.Data kClassImpl$Data0) {
        kClassImpl$Data0.getClass();
        Object object0 = kClassImpl$Data0.n.getValue(kClassImpl$Data0, KClassImpl.Data.u[11]);
        A.checkNotNullExpressionValue(object0, "<get-declaredStaticMembers>(...)");
        return (Collection)object0;
    }

    public static final Collection access$getInheritedNonStaticMembers(KClassImpl.Data kClassImpl$Data0) {
        kClassImpl$Data0.getClass();
        Object object0 = kClassImpl$Data0.o.getValue(kClassImpl$Data0, KClassImpl.Data.u[12]);
        A.checkNotNullExpressionValue(object0, "<get-inheritedNonStaticMembers>(...)");
        return (Collection)object0;
    }

    public static final Collection access$getInheritedStaticMembers(KClassImpl.Data kClassImpl$Data0) {
        kClassImpl$Data0.getClass();
        Object object0 = kClassImpl$Data0.p.getValue(kClassImpl$Data0, KClassImpl.Data.u[13]);
        A.checkNotNullExpressionValue(object0, "<get-inheritedStaticMembers>(...)");
        return (Collection)object0;
    }

    public final Collection getAllMembers() {
        Object object0 = this.t.getValue(this, KClassImpl.Data.u[17]);
        A.checkNotNullExpressionValue(object0, "<get-allMembers>(...)");
        return (Collection)object0;
    }

    public final Collection getAllNonStaticMembers() {
        Object object0 = this.q.getValue(this, KClassImpl.Data.u[14]);
        A.checkNotNullExpressionValue(object0, "<get-allNonStaticMembers>(...)");
        return (Collection)object0;
    }

    public final Collection getAllStaticMembers() {
        Object object0 = this.r.getValue(this, KClassImpl.Data.u[15]);
        A.checkNotNullExpressionValue(object0, "<get-allStaticMembers>(...)");
        return (Collection)object0;
    }

    public final List getAnnotations() {
        Object object0 = this.d.getValue(this, KClassImpl.Data.u[1]);
        A.checkNotNullExpressionValue(object0, "<get-annotations>(...)");
        return (List)object0;
    }

    public final Collection getConstructors() {
        Object object0 = this.g.getValue(this, KClassImpl.Data.u[4]);
        A.checkNotNullExpressionValue(object0, "<get-constructors>(...)");
        return (Collection)object0;
    }

    public final Collection getDeclaredMembers() {
        Object object0 = this.s.getValue(this, KClassImpl.Data.u[16]);
        A.checkNotNullExpressionValue(object0, "<get-declaredMembers>(...)");
        return (Collection)object0;
    }

    public final Collection getDeclaredNonStaticMembers() {
        Object object0 = this.m.getValue(this, KClassImpl.Data.u[10]);
        A.checkNotNullExpressionValue(object0, "<get-declaredNonStaticMembers>(...)");
        return (Collection)object0;
    }

    public final f getDescriptor() {
        Object object0 = this.c.getValue(this, KClassImpl.Data.u[0]);
        A.checkNotNullExpressionValue(object0, "<get-descriptor>(...)");
        return (f)object0;
    }

    public final Collection getNestedClasses() {
        Object object0 = this.h.getValue(this, KClassImpl.Data.u[5]);
        A.checkNotNullExpressionValue(object0, "<get-nestedClasses>(...)");
        return (Collection)object0;
    }

    public final Object getObjectInstance() {
        return this.i.getValue(this, KClassImpl.Data.u[6]);
    }

    public final String getQualifiedName() {
        return (String)this.f.getValue(this, KClassImpl.Data.u[3]);
    }

    public final List getSealedSubclasses() {
        Object object0 = this.l.getValue(this, KClassImpl.Data.u[9]);
        A.checkNotNullExpressionValue(object0, "<get-sealedSubclasses>(...)");
        return (List)object0;
    }

    public final String getSimpleName() {
        return (String)this.e.getValue(this, KClassImpl.Data.u[2]);
    }

    public final List getSupertypes() {
        Object object0 = this.k.getValue(this, KClassImpl.Data.u[8]);
        A.checkNotNullExpressionValue(object0, "<get-supertypes>(...)");
        return (List)object0;
    }

    public final List getTypeParameters() {
        Object object0 = this.j.getValue(this, KClassImpl.Data.u[7]);
        A.checkNotNullExpressionValue(object0, "<get-typeParameters>(...)");
        return (List)object0;
    }
}

