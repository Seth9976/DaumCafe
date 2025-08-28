package kotlin.reflect.full;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.G0;
import kotlin.collections.f0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.d;
import kotlin.reflect.f;
import kotlin.reflect.g;
import kotlin.reflect.h;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.KClassImpl.Data;
import kotlin.reflect.jvm.internal.KClassImpl;
import kotlin.reflect.jvm.internal.KParameterImpl;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.l;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.utils.i;
import kotlin.reflect.q;
import kotlin.reflect.u;
import kotlin.reflect.w;
import kotlin.reflect.y;

public abstract class KClasses {
    public static final boolean a(KCallableImpl kCallableImpl0) {
        return kCallableImpl0.getDescriptor().getExtensionReceiverParameter() != null;
    }

    public static final Object cast(d d0, Object object0) {
        A.checkNotNullParameter(d0, "<this>");
        if(!d0.isInstance(object0)) {
            throw new TypeCastException("Value cannot be cast to " + d0.getQualifiedName());
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type T of kotlin.reflect.full.KClasses.cast");
        return object0;
    }

    public static final Object createInstance(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        Object object0 = null;
        boolean z = false;
        Object object1 = null;
        Iterator iterator0 = d0.getConstructors().iterator();
    alab1:
        while(true) {
            if(!iterator0.hasNext()) {
                goto label_18;
            }
            Object object2 = iterator0.next();
            Iterable iterable0 = ((h)object2).getParameters();
            if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
                for(Object object3: iterable0) {
                    if(!((KParameterImpl)(((q)object3))).isOptional()) {
                        continue alab1;
                    }
                    if(false) {
                        break;
                    }
                }
            }
            if(!z) {
                z = true;
                object1 = object2;
                continue;
            label_18:
                if(z) {
                    object0 = object1;
                }
            }
            break;
        }
        if(((h)object0) == null) {
            throw new IllegalArgumentException("Class should have a single no-arg constructor: " + d0);
        }
        return ((h)object0).callBy(G0.emptyMap());
    }

    public static final Collection getAllSuperclasses(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        Iterable iterable0 = KClasses.getAllSupertypes(d0);
        Collection collection0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            kotlin.reflect.A a0 = (kotlin.reflect.A)object0;
            f f0 = a0.getClassifier();
            d d1 = f0 instanceof d ? ((d)f0) : null;
            if(d1 == null) {
                throw new KotlinReflectionInternalError("Supertype not a class: " + a0);
            }
            collection0.add(d1);
        }
        return collection0;
    }

    public static void getAllSuperclasses$annotations(d d0) {
    }

    public static final Collection getAllSupertypes(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        Collection collection0 = d0.getSupertypes();
        kotlin.reflect.jvm.internal.impl.utils.h h0 = new kotlin.reflect.jvm.internal.impl.utils.h();
        c c0 = new c(new LinkedList());  // 初始化器: Lkotlin/reflect/jvm/internal/impl/utils/d;-><init>(Ljava/util/LinkedList;)V
        Object object0 = i.dfs(collection0, a.INSTANCE, h0, c0);
        A.checkNotNullExpressionValue(object0, "dfs(\n        supertypes,…        }\n        }\n    )");
        return (Collection)object0;
    }

    public static void getAllSupertypes$annotations(d d0) {
    }

    public static final d getCompanionObject(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        for(Object object0: d0.getNestedClasses()) {
            A.checkNotNull(((d)object0), "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
            if(((KClassImpl)(((d)object0))).getDescriptor().isCompanionObject()) {
                return (d)object0;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public static void getCompanionObject$annotations(d d0) {
    }

    public static final Object getCompanionObjectInstance(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        d d1 = KClasses.getCompanionObject(d0);
        return d1 == null ? null : d1.getObjectInstance();
    }

    public static void getCompanionObjectInstance$annotations(d d0) {
    }

    public static final Collection getDeclaredFunctions(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        Iterable iterable0 = ((KClassImpl.Data)((KClassImpl)d0).getData().invoke()).getDeclaredMembers();
        Collection collection0 = new ArrayList();
        for(Object object0: iterable0) {
            if(object0 instanceof h) {
                collection0.add(object0);
            }
        }
        return collection0;
    }

    public static void getDeclaredFunctions$annotations(d d0) {
    }

    public static final Collection getDeclaredMemberExtensionFunctions(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        Iterable iterable0 = ((KClassImpl.Data)((KClassImpl)d0).getData().invoke()).getDeclaredNonStaticMembers();
        Collection collection0 = new ArrayList();
        for(Object object0: iterable0) {
            if(KClasses.a(((KCallableImpl)object0)) && ((KCallableImpl)object0) instanceof h) {
                collection0.add(object0);
            }
        }
        return collection0;
    }

    public static void getDeclaredMemberExtensionFunctions$annotations(d d0) {
    }

    public static final Collection getDeclaredMemberExtensionProperties(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        Iterable iterable0 = ((KClassImpl.Data)((KClassImpl)d0).getData().invoke()).getDeclaredNonStaticMembers();
        Collection collection0 = new ArrayList();
        for(Object object0: iterable0) {
            if(KClasses.a(((KCallableImpl)object0)) && ((KCallableImpl)object0) instanceof y) {
                collection0.add(object0);
            }
        }
        return collection0;
    }

    public static void getDeclaredMemberExtensionProperties$annotations(d d0) {
    }

    public static final Collection getDeclaredMemberFunctions(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        Iterable iterable0 = ((KClassImpl.Data)((KClassImpl)d0).getData().invoke()).getDeclaredNonStaticMembers();
        Collection collection0 = new ArrayList();
        for(Object object0: iterable0) {
            if(!KClasses.a(((KCallableImpl)object0)) && ((KCallableImpl)object0) instanceof h) {
                ((ArrayList)collection0).add(object0);
            }
        }
        return collection0;
    }

    public static void getDeclaredMemberFunctions$annotations(d d0) {
    }

    public static final Collection getDeclaredMemberProperties(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        Iterable iterable0 = ((KClassImpl.Data)((KClassImpl)d0).getData().invoke()).getDeclaredNonStaticMembers();
        Collection collection0 = new ArrayList();
        for(Object object0: iterable0) {
            if(!KClasses.a(((KCallableImpl)object0)) && ((KCallableImpl)object0) instanceof w) {
                ((ArrayList)collection0).add(object0);
            }
        }
        return collection0;
    }

    public static void getDeclaredMemberProperties$annotations(d d0) {
    }

    public static final Collection getDeclaredMembers(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        return ((KClassImpl.Data)((KClassImpl)d0).getData().invoke()).getDeclaredMembers();
    }

    public static void getDeclaredMembers$annotations(d d0) {
    }

    public static final kotlin.reflect.A getDefaultType(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        T t0 = ((KClassImpl)d0).getDescriptor().getDefaultType();
        A.checkNotNullExpressionValue(t0, "this as KClassImpl<*>).descriptor.defaultType");
        return new KTypeImpl(t0, new U7.a(d0) {
            final d $this_defaultType;

            {
                this.$this_defaultType = d0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Type invoke() {
                return ((KClassImpl)this.$this_defaultType).getJClass();
            }
        });
    }

    @kotlin.f
    public static void getDefaultType$annotations(d d0) {
    }

    public static final Collection getFunctions(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        Iterable iterable0 = d0.getMembers();
        Collection collection0 = new ArrayList();
        for(Object object0: iterable0) {
            if(object0 instanceof h) {
                collection0.add(object0);
            }
        }
        return collection0;
    }

    public static void getFunctions$annotations(d d0) {
    }

    public static final Collection getMemberExtensionFunctions(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        Iterable iterable0 = ((KClassImpl.Data)((KClassImpl)d0).getData().invoke()).getAllNonStaticMembers();
        Collection collection0 = new ArrayList();
        for(Object object0: iterable0) {
            if(KClasses.a(((KCallableImpl)object0)) && ((KCallableImpl)object0) instanceof h) {
                collection0.add(object0);
            }
        }
        return collection0;
    }

    public static void getMemberExtensionFunctions$annotations(d d0) {
    }

    public static final Collection getMemberExtensionProperties(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        Iterable iterable0 = ((KClassImpl.Data)((KClassImpl)d0).getData().invoke()).getAllNonStaticMembers();
        Collection collection0 = new ArrayList();
        for(Object object0: iterable0) {
            if(KClasses.a(((KCallableImpl)object0)) && ((KCallableImpl)object0) instanceof y) {
                collection0.add(object0);
            }
        }
        return collection0;
    }

    public static void getMemberExtensionProperties$annotations(d d0) {
    }

    public static final Collection getMemberFunctions(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        Iterable iterable0 = ((KClassImpl.Data)((KClassImpl)d0).getData().invoke()).getAllNonStaticMembers();
        Collection collection0 = new ArrayList();
        for(Object object0: iterable0) {
            if(!KClasses.a(((KCallableImpl)object0)) && ((KCallableImpl)object0) instanceof h) {
                ((ArrayList)collection0).add(object0);
            }
        }
        return collection0;
    }

    public static void getMemberFunctions$annotations(d d0) {
    }

    public static final Collection getMemberProperties(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        Iterable iterable0 = ((KClassImpl.Data)((KClassImpl)d0).getData().invoke()).getAllNonStaticMembers();
        Collection collection0 = new ArrayList();
        for(Object object0: iterable0) {
            if(!KClasses.a(((KCallableImpl)object0)) && ((KCallableImpl)object0) instanceof w) {
                ((ArrayList)collection0).add(object0);
            }
        }
        return collection0;
    }

    public static void getMemberProperties$annotations(d d0) {
    }

    public static final h getPrimaryConstructor(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        for(Object object0: ((KClassImpl)d0).getConstructors()) {
            A.checkNotNull(((h)object0), "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KFunctionImpl");
            L l0 = ((kotlin.reflect.jvm.internal.y)(((h)object0))).getDescriptor();
            A.checkNotNull(l0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ConstructorDescriptor");
            if(((l)l0).isPrimary()) {
                return (h)object0;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public static void getPrimaryConstructor$annotations(d d0) {
    }

    public static final Collection getStaticFunctions(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        Iterable iterable0 = ((KClassImpl.Data)((KClassImpl)d0).getData().invoke()).getAllStaticMembers();
        Collection collection0 = new ArrayList();
        for(Object object0: iterable0) {
            if(object0 instanceof h) {
                collection0.add(object0);
            }
        }
        return collection0;
    }

    public static void getStaticFunctions$annotations(d d0) {
    }

    public static final Collection getStaticProperties(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        Iterable iterable0 = ((KClassImpl.Data)((KClassImpl)d0).getData().invoke()).getAllStaticMembers();
        Collection collection0 = new ArrayList();
        for(Object object0: iterable0) {
            if(!KClasses.a(((KCallableImpl)object0)) && ((KCallableImpl)object0) instanceof u) {
                ((ArrayList)collection0).add(object0);
            }
        }
        return collection0;
    }

    public static void getStaticProperties$annotations(d d0) {
    }

    public static final List getSuperclasses(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        Iterable iterable0 = d0.getSupertypes();
        List list0 = new ArrayList();
        for(Object object0: iterable0) {
            f f0 = ((kotlin.reflect.A)object0).getClassifier();
            d d1 = f0 instanceof d ? ((d)f0) : null;
            if(d1 != null) {
                list0.add(d1);
            }
        }
        return list0;
    }

    public static void getSuperclasses$annotations(d d0) {
    }

    public static final boolean isSubclassOf(d d0, d d1) {
        A.checkNotNullParameter(d0, "<this>");
        A.checkNotNullParameter(d1, "base");
        if(!A.areEqual(d0, d1)) {
            Boolean boolean0 = i.ifAny(f0.listOf(d0), new b(kotlin.reflect.full.KClasses.isSubclassOf.1.INSTANCE), new U7.l(d1) {
                final d $base;

                {
                    this.$base = d0;
                    super(1);
                }

                public final Boolean invoke(d d0) {
                    return Boolean.valueOf(A.areEqual(d0, this.$base));
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((d)object0));
                }
            });
            A.checkNotNullExpressionValue(boolean0, "base: KClass<*>): Boolea…erclasses) { it == base }");
            return boolean0.booleanValue();
        }
        return true;

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class kotlin.reflect.full.KClasses.isSubclassOf.1 extends PropertyReference1 {
            public static final kotlin.reflect.full.KClasses.isSubclassOf.1 INSTANCE;

            static {
                kotlin.reflect.full.KClasses.isSubclassOf.1.INSTANCE = new kotlin.reflect.full.KClasses.isSubclassOf.1();
            }

            public kotlin.reflect.full.KClasses.isSubclassOf.1() {
                super();
            }

            @Override  // kotlin.jvm.internal.PropertyReference1
            public Object get(Object object0) {
                return KClasses.getSuperclasses(((d)object0));
            }

            @Override  // kotlin.reflect.w, kotlin.jvm.internal.CallableReference, kotlin.reflect.z
            public String getName() {
                return "superclasses";
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public g getOwner() {
                return G.getOrCreateKotlinPackage(KClasses.class, "kotlin-reflection");
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public String getSignature() {
                return "getSuperclasses(Lkotlin/reflect/KClass;)Ljava/util/List;";
            }
        }

    }

    public static final boolean isSuperclassOf(d d0, d d1) {
        A.checkNotNullParameter(d0, "<this>");
        A.checkNotNullParameter(d1, "derived");
        return KClasses.isSubclassOf(d1, d0);
    }

    public static final Object safeCast(d d0, Object object0) {
        A.checkNotNullParameter(d0, "<this>");
        if(d0.isInstance(object0)) {
            A.checkNotNull(object0, "null cannot be cast to non-null type T of kotlin.reflect.full.KClasses.safeCast");
            return object0;
        }
        return null;
    }
}

