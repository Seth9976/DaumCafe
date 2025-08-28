package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import e8.o;
import i8.a;
import i8.b;
import i8.e;
import i8.m;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.d;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.j0;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.u;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.load.java.F;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.h;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.g;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.resolve.constants.j;
import kotlin.reflect.jvm.internal.impl.resolve.constants.x;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.D;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.jvm.internal.impl.storage.z;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.t;
import v8.i;

public final class LazyJavaAnnotationDescriptor implements d, h {
    public final g a;
    public final a b;
    public final z c;
    public final y d;
    public final h8.a e;
    public final y f;
    public final boolean g;
    public final boolean h;
    public static final kotlin.reflect.z[] i;

    static {
        LazyJavaAnnotationDescriptor.i = new kotlin.reflect.z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(LazyJavaAnnotationDescriptor.class), "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(LazyJavaAnnotationDescriptor.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(LazyJavaAnnotationDescriptor.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};
    }

    public LazyJavaAnnotationDescriptor(g g0, a a0, boolean z) {
        A.checkNotNullParameter(g0, "c");
        A.checkNotNullParameter(a0, "javaAnnotation");
        super();
        this.a = g0;
        this.b = a0;
        this.c = ((v)g0.getStorageManager()).createNullableLazyValue(new U7.a() {
            {
                LazyJavaAnnotationDescriptor.this = lazyJavaAnnotationDescriptor0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final kotlin.reflect.jvm.internal.impl.name.d invoke() {
                c c0 = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.g)LazyJavaAnnotationDescriptor.access$getJavaAnnotation$p(LazyJavaAnnotationDescriptor.this)).getClassId();
                return c0 == null ? null : c0.asSingleFqName();
            }
        });
        this.d = ((v)g0.getStorageManager()).createLazyValue(new U7.a() {
            {
                LazyJavaAnnotationDescriptor.this = lazyJavaAnnotationDescriptor0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final T invoke() {
                kotlin.reflect.jvm.internal.impl.name.d d0 = LazyJavaAnnotationDescriptor.this.getFqName();
                if(d0 == null) {
                    return i.createErrorType(ErrorTypeKind.NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION, new String[]{LazyJavaAnnotationDescriptor.access$getJavaAnnotation$p(LazyJavaAnnotationDescriptor.this).toString()});
                }
                n n0 = LazyJavaAnnotationDescriptor.access$getC$p(LazyJavaAnnotationDescriptor.this).getModule().getBuiltIns();
                f f0 = kotlin.reflect.jvm.internal.impl.builtins.jvm.g.mapJavaToKotlin$default(kotlin.reflect.jvm.internal.impl.builtins.jvm.g.INSTANCE, d0, n0, null, 4, null);
                if(f0 == null) {
                    i8.g g0 = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.g)LazyJavaAnnotationDescriptor.access$getJavaAnnotation$p(LazyJavaAnnotationDescriptor.this)).resolve();
                    f0 = g0 == null ? null : ((kotlin.reflect.jvm.internal.impl.load.java.lazy.i)LazyJavaAnnotationDescriptor.access$getC$p(LazyJavaAnnotationDescriptor.this).getComponents().getModuleClassResolver()).resolveClass(g0);
                    if(f0 == null) {
                        f0 = LazyJavaAnnotationDescriptor.access$createTypeForMissingDependencies(LazyJavaAnnotationDescriptor.this, d0);
                    }
                }
                return f0.getDefaultType();
            }
        });
        this.e = ((o)g0.getComponents().getSourceElementFactory()).source(a0);
        this.f = ((v)g0.getStorageManager()).createLazyValue(new U7.a() {
            {
                LazyJavaAnnotationDescriptor.this = lazyJavaAnnotationDescriptor0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Map invoke() {
                Iterable iterable0 = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.g)LazyJavaAnnotationDescriptor.access$getJavaAnnotation$p(LazyJavaAnnotationDescriptor.this)).getArguments();
                LazyJavaAnnotationDescriptor lazyJavaAnnotationDescriptor0 = LazyJavaAnnotationDescriptor.this;
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: iterable0) {
                    kotlin.reflect.jvm.internal.impl.name.i i0 = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.i)(((b)object0))).getName();
                    if(i0 == null) {
                        i0 = F.DEFAULT_ANNOTATION_MEMBER_NAME;
                    }
                    kotlin.reflect.jvm.internal.impl.resolve.constants.g g0 = LazyJavaAnnotationDescriptor.access$resolveAnnotationArgument(lazyJavaAnnotationDescriptor0, ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.i)(((b)object0))));
                    Pair pair0 = g0 == null ? null : t.to(i0, g0);
                    if(pair0 != null) {
                        arrayList0.add(pair0);
                    }
                }
                return G0.toMap(arrayList0);
            }
        });
        this.g = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.g)a0).isIdeExternalAnnotation();
        this.h = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.g)a0).isFreshlySupportedTypeUseAnnotation() || z;
    }

    public LazyJavaAnnotationDescriptor(g g0, a a0, boolean z, int v, s s0) {
        if((v & 4) != 0) {
            z = false;
        }
        this(g0, a0, z);
    }

    public final kotlin.reflect.jvm.internal.impl.resolve.constants.g a(b b0) {
        L l0;
        if(b0 instanceof i8.o) {
            Object object0 = ((u)(((i8.o)b0))).getValue();
            return kotlin.reflect.jvm.internal.impl.resolve.constants.h.createConstantValue$default(kotlin.reflect.jvm.internal.impl.resolve.constants.h.INSTANCE, object0, null, 2, null);
        }
        if(b0 instanceof m) {
            c c0 = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s)(((m)b0))).getEnumClassId();
            kotlin.reflect.jvm.internal.impl.name.i i0 = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s)(((m)b0))).getEntryName();
            if(c0 != null && i0 != null) {
                return new j(c0, i0);
            }
        }
        else {
            g g0 = this.a;
            if(b0 instanceof e) {
                kotlin.reflect.jvm.internal.impl.name.i i1 = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.i)(((e)b0))).getName();
                if(i1 == null) {
                    i1 = F.DEFAULT_ANNOTATION_MEMBER_NAME;
                }
                A.checkNotNullExpressionValue(i1, "argument.name ?: DEFAULT_ANNOTATION_MEMBER_NAME");
                List list0 = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.m)(((e)b0))).getElements();
                T t0 = this.getType();
                A.checkNotNullExpressionValue(t0, "type");
                if(!N.isError(t0)) {
                    f f0 = DescriptorUtilsKt.getAnnotationClass(this);
                    A.checkNotNull(f0);
                    z0 z00 = kotlin.reflect.jvm.internal.impl.load.java.components.c.getAnnotationParameterByName(i1, f0);
                    if(z00 == null) {
                    label_24:
                        n n0 = g0.getComponents().getModule().getBuiltIns();
                        v8.g g1 = i.createErrorType(ErrorTypeKind.UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT, new String[0]);
                        l0 = n0.getArrayType(Variance.INVARIANT, g1);
                    }
                    else {
                        l0 = ((j0)z00).getType();
                        if(l0 == null) {
                            goto label_24;
                        }
                    }
                    A.checkNotNullExpressionValue(l0, "DescriptorResolverUtils.…GUMENT)\n                )");
                    ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                    for(Object object1: list0) {
                        kotlin.reflect.jvm.internal.impl.resolve.constants.g g2 = this.a(((b)object1));
                        if(g2 == null) {
                            g2 = new kotlin.reflect.jvm.internal.impl.resolve.constants.z();
                        }
                        arrayList0.add(g2);
                    }
                    return kotlin.reflect.jvm.internal.impl.resolve.constants.h.INSTANCE.createArrayValue(arrayList0, l0);
                }
            }
            else {
                if(b0 instanceof i8.c) {
                    a a0 = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j)(((i8.c)b0))).getAnnotation();
                    return new kotlin.reflect.jvm.internal.impl.resolve.constants.a(new LazyJavaAnnotationDescriptor(this.a, a0, false, 4, null));
                }
                if(b0 instanceof i8.h) {
                    L l1 = g0.getTypeResolver().transformJavaType(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.o)(((i8.h)b0))).getReferencedType(), kotlin.reflect.jvm.internal.impl.load.java.lazy.types.b.toAttributes$default(TypeUsage.COMMON, false, false, null, 7, null));
                    return x.Companion.create(l1);
                }
            }
        }
        return null;
    }

    public static final f access$createTypeForMissingDependencies(LazyJavaAnnotationDescriptor lazyJavaAnnotationDescriptor0, kotlin.reflect.jvm.internal.impl.name.d d0) {
        U u0 = lazyJavaAnnotationDescriptor0.a.getModule();
        c c0 = c.topLevel(d0);
        A.checkNotNullExpressionValue(c0, "topLevel(fqName)");
        return FindClassInModuleKt.findNonGenericClassAcrossDependencies(u0, c0, lazyJavaAnnotationDescriptor0.a.getComponents().getDeserializedDescriptorResolver().getComponents().getNotFoundClasses());
    }

    public static final g access$getC$p(LazyJavaAnnotationDescriptor lazyJavaAnnotationDescriptor0) {
        return lazyJavaAnnotationDescriptor0.a;
    }

    public static final a access$getJavaAnnotation$p(LazyJavaAnnotationDescriptor lazyJavaAnnotationDescriptor0) {
        return lazyJavaAnnotationDescriptor0.b;
    }

    public static final kotlin.reflect.jvm.internal.impl.resolve.constants.g access$resolveAnnotationArgument(LazyJavaAnnotationDescriptor lazyJavaAnnotationDescriptor0, b b0) {
        return lazyJavaAnnotationDescriptor0.a(b0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.d, kotlin.reflect.jvm.internal.impl.load.java.descriptors.h
    public Map getAllValueArguments() {
        return (Map)D.getValue(this.f, this, LazyJavaAnnotationDescriptor.i[2]);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.d, kotlin.reflect.jvm.internal.impl.load.java.descriptors.h
    public kotlin.reflect.jvm.internal.impl.name.d getFqName() {
        return (kotlin.reflect.jvm.internal.impl.name.d)D.getValue(this.c, this, LazyJavaAnnotationDescriptor.i[0]);
    }

    public h8.a getSource() {
        return this.e;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.d, kotlin.reflect.jvm.internal.impl.load.java.descriptors.h
    public o0 getSource() {
        return this.getSource();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.d, kotlin.reflect.jvm.internal.impl.load.java.descriptors.h
    public L getType() {
        return this.getType();
    }

    public T getType() {
        return (T)D.getValue(this.d, this, LazyJavaAnnotationDescriptor.i[1]);
    }

    public final boolean isFreshlySupportedTypeUseAnnotation() {
        return this.h;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.descriptors.h
    public boolean isIdeExternalAnnotation() {
        return this.g;
    }

    @Override
    public String toString() {
        return kotlin.reflect.jvm.internal.impl.renderer.i.renderAnnotation$default(kotlin.reflect.jvm.internal.impl.renderer.i.FQ_NAMES_IN_TYPES, this, null, 2, null);
    }
}

