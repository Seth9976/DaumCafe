package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import U7.a;
import Z7.q;
import i8.x;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.A0;
import kotlin.collections.f0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.builtins.s;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.Y;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.p;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.F;
import kotlin.reflect.jvm.internal.impl.load.java.j;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.u;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.jvm.internal.impl.types.G0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.b;
import kotlin.reflect.jvm.internal.impl.types.m0;

public final class LazyJavaClassDescriptor.LazyJavaClassTypeConstructor extends b {
    public final y c;
    public final LazyJavaClassDescriptor d;

    public LazyJavaClassDescriptor.LazyJavaClassTypeConstructor(LazyJavaClassDescriptor lazyJavaClassDescriptor0) {
        this.d = lazyJavaClassDescriptor0;
        super(LazyJavaClassDescriptor.access$getC$p(lazyJavaClassDescriptor0).getStorageManager());
        this.c = ((v)LazyJavaClassDescriptor.access$getC$p(lazyJavaClassDescriptor0).getStorageManager()).createLazyValue(new a() {
            {
                LazyJavaClassDescriptor.this = lazyJavaClassDescriptor0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return TypeParameterUtilsKt.computeConstructorTypeParameters(LazyJavaClassDescriptor.this);
            }
        });
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
    public final Collection b() {
        Object object1;
        d d3;
        d d1;
        LazyJavaClassDescriptor lazyJavaClassDescriptor0 = this.d;
        Collection collection0 = ((ReflectJavaClass)lazyJavaClassDescriptor0.getJClass()).getSupertypes();
        ArrayList arrayList0 = new ArrayList(collection0.size());
        ArrayList arrayList1 = new ArrayList(0);
        A.checkNotNullExpressionValue(F.PURELY_IMPLEMENTS_ANNOTATION, "PURELY_IMPLEMENTS_ANNOTATION");
        kotlin.reflect.jvm.internal.impl.descriptors.annotations.d d0 = lazyJavaClassDescriptor0.getAnnotations().findAnnotation(F.PURELY_IMPLEMENTS_ANNOTATION);
        L l0 = null;
        if(d0 == null) {
            d1 = null;
        }
        else {
            Object object0 = s0.singleOrNull(d0.getAllValueArguments().values());
            C c0 = object0 instanceof C ? ((C)object0) : null;
            if(c0 == null) {
                d1 = null;
            }
            else {
                String s = (String)c0.getValue();
                d1 = s == null || !h.isValidJavaFqName(s) ? null : new d(s);
            }
        }
        if(d1 == null || d1.isRoot() || !d1.startsWith(s.BUILT_INS_PACKAGE_NAME)) {
            d1 = null;
        }
        if(d1 == null) {
            d d2 = DescriptorUtilsKt.getFqNameSafe(lazyJavaClassDescriptor0);
            d3 = j.INSTANCE.getPurelyImplementedInterface(d2);
            if(d3 == null) {
                object1 = null;
            }
            else {
                goto label_29;
            }
        }
        else {
            d3 = d1;
        label_29:
            f f0 = DescriptorUtilsKt.resolveTopLevelClass(LazyJavaClassDescriptor.access$getC$p(lazyJavaClassDescriptor0).getModule(), d3, NoLookupLocation.FROM_JAVA_LOADER);
            if(f0 == null) {
                object1 = null;
            }
            else {
                int v = f0.getTypeConstructor().getParameters().size();
                List list0 = lazyJavaClassDescriptor0.getTypeConstructor().getParameters();
                A.checkNotNullExpressionValue(list0, "getTypeConstructor().parameters");
                int v1 = list0.size();
                if(v1 == v) {
                    ArrayList arrayList2 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                    for(Object object2: list0) {
                        T t0 = ((v0)object2).getDefaultType();
                        arrayList2.add(new G0(Variance.INVARIANT, t0));
                    }
                    object1 = KotlinTypeFactory.simpleNotNullType(m0.Companion.getEmpty(), f0, arrayList2);
                }
                else if(v1 != 1 || v <= 1 || d1 != null) {
                    object1 = null;
                }
                else {
                    T t1 = ((v0)s0.single(list0)).getDefaultType();
                    G0 g00 = new G0(Variance.INVARIANT, t1);
                    q q0 = new q(1, v);
                    ArrayList arrayList3 = new ArrayList(i0.collectionSizeOrDefault(q0, 10));
                    Iterator iterator1 = q0.iterator();
                    while(iterator1.hasNext()) {
                        ((A0)iterator1).nextInt();
                        arrayList3.add(g00);
                    }
                    object1 = KotlinTypeFactory.simpleNotNullType(m0.Companion.getEmpty(), f0, arrayList3);
                }
            }
        }
        for(Object object3: collection0) {
            i8.j j0 = (i8.j)object3;
            L l1 = LazyJavaClassDescriptor.access$getC$p(lazyJavaClassDescriptor0).getComponents().getSignatureEnhancement().enhanceSuperType(LazyJavaClassDescriptor.access$getC$p(lazyJavaClassDescriptor0).getTypeResolver().transformJavaType(j0, kotlin.reflect.jvm.internal.impl.load.java.lazy.types.b.toAttributes$default(TypeUsage.SUPERTYPE, false, false, null, 7, null)), LazyJavaClassDescriptor.access$getC$p(lazyJavaClassDescriptor0));
            if(l1.getConstructor().getDeclarationDescriptor() instanceof Y) {
                arrayList1.add(j0);
            }
            if(!A.areEqual(l1.getConstructor(), (object1 == null ? null : ((L)object1).getConstructor())) && !n.isAnyOrNullableAny(l1)) {
                arrayList0.add(l1);
            }
        }
        f f1 = LazyJavaClassDescriptor.access$getAdditionalSupertypeClassDescriptor$p(lazyJavaClassDescriptor0);
        if(f1 != null) {
            l0 = kotlin.reflect.jvm.internal.impl.builtins.jvm.s.createMappedTypeParametersSubstitution(f1, lazyJavaClassDescriptor0).buildSubstitutor().substitute(f1.getDefaultType(), Variance.INVARIANT);
        }
        kotlin.reflect.jvm.internal.impl.utils.a.addIfNotNull(arrayList0, l0);
        kotlin.reflect.jvm.internal.impl.utils.a.addIfNotNull(arrayList0, object1);
        if(!arrayList1.isEmpty()) {
            u u0 = LazyJavaClassDescriptor.access$getC$p(lazyJavaClassDescriptor0).getComponents().getErrorReporter();
            f f2 = this.getDeclarationDescriptor();
            ArrayList arrayList4 = new ArrayList(i0.collectionSizeOrDefault(arrayList1, 10));
            for(Object object4: arrayList1) {
                A.checkNotNull(((x)object4), "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType");
                arrayList4.add(((p)(((i8.j)(((x)object4))))).getPresentableText());
            }
            u0.reportIncompleteHierarchy(f2, arrayList4);
        }
        return arrayList0.isEmpty() ? f0.listOf(LazyJavaClassDescriptor.access$getC$p(lazyJavaClassDescriptor0).getModule().getBuiltIns().getAnyType()) : s0.toList(arrayList0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
    public final t0 e() {
        return LazyJavaClassDescriptor.access$getC$p(this.d).getComponents().getSupertypeLoopChecker();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.b
    public f getDeclarationDescriptor() {
        return this.d;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.b
    public kotlin.reflect.jvm.internal.impl.descriptors.h getDeclarationDescriptor() {
        return this.getDeclarationDescriptor();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.b
    public List getParameters() {
        return (List)this.c.invoke();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.b
    public boolean isDenotable() {
        return true;
    }

    @Override
    public String toString() {
        String s = this.d.getName().asString();
        A.checkNotNullExpressionValue(s, "name.asString()");
        return s;
    }
}

