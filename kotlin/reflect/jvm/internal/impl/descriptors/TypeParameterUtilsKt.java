package kotlin.reflect.jvm.internal.impl.descriptors;

import U7.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.f;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.x0;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.sequences.t;

public abstract class TypeParameterUtilsKt {
    public static final f0 a(L l0, i i0, int v) {
        i i1 = null;
        if(i0 != null && !v8.i.isError(i0)) {
            int v1 = i0.getDeclaredTypeParameters().size() + v;
            if(!i0.isInner()) {
                if(v1 != l0.getArguments().size()) {
                    f.isLocal(i0);
                }
                return new f0(i0, l0.getArguments().subList(v, l0.getArguments().size()), null);
            }
            List list0 = l0.getArguments().subList(v, v1);
            m m0 = i0.getContainingDeclaration();
            if(m0 instanceof i) {
                i1 = (i)m0;
            }
            return new f0(i0, list0, TypeParameterUtilsKt.a(l0, i1, v1));
        }
        return null;
    }

    public static final f0 buildPossiblyInnerType(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        h h0 = l0.getConstructor().getDeclarationDescriptor();
        return h0 instanceof i ? TypeParameterUtilsKt.a(l0, ((i)h0), 0) : TypeParameterUtilsKt.a(l0, null, 0);
    }

    public static final List computeConstructorTypeParameters(i i0) {
        List list2;
        A.checkNotNullParameter(i0, "<this>");
        List list0 = i0.getDeclaredTypeParameters();
        A.checkNotNullExpressionValue(list0, "declaredTypeParameters");
        if(!i0.isInner() && !(i0.getContainingDeclaration() instanceof b)) {
            return list0;
        }
        Object object0 = null;
        List list1 = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.flatMap(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.takeWhile(DescriptorUtilsKt.getParents(i0), kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt.computeConstructorTypeParameters.parametersFromContainingFunctions.1.INSTANCE), kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt.computeConstructorTypeParameters.parametersFromContainingFunctions.2.INSTANCE), kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt.computeConstructorTypeParameters.parametersFromContainingFunctions.3.INSTANCE));
        Iterator iterator0 = DescriptorUtilsKt.getParents(i0).iterator();
        while(true) {
            list2 = null;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object1 = iterator0.next();
            if(object1 instanceof kotlin.reflect.jvm.internal.impl.descriptors.f) {
                object0 = object1;
                break;
            }
        }
        if(((kotlin.reflect.jvm.internal.impl.descriptors.f)object0) != null) {
            x0 x00 = ((kotlin.reflect.jvm.internal.impl.descriptors.f)object0).getTypeConstructor();
            if(x00 != null) {
                list2 = x00.getParameters();
            }
        }
        if(list2 == null) {
            list2 = h0.emptyList();
        }
        if(list1.isEmpty() && list2.isEmpty()) {
            List list3 = i0.getDeclaredTypeParameters();
            A.checkNotNullExpressionValue(list3, "declaredTypeParameters");
            return list3;
        }
        Iterable iterable0 = s0.plus(list1, list2);
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object2: iterable0) {
            A.checkNotNullExpressionValue(((v0)object2), "it");
            arrayList0.add(new d(((v0)object2), i0, list0.size()));
        }
        return s0.plus(list0, arrayList0);

        final class kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt.computeConstructorTypeParameters.parametersFromContainingFunctions.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt.computeConstructorTypeParameters.parametersFromContainingFunctions.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt.computeConstructorTypeParameters.parametersFromContainingFunctions.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt.computeConstructorTypeParameters.parametersFromContainingFunctions.1();
            }

            public kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt.computeConstructorTypeParameters.parametersFromContainingFunctions.1() {
                super(1);
            }

            public final Boolean invoke(m m0) {
                A.checkNotNullParameter(m0, "it");
                return Boolean.valueOf(m0 instanceof b);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((m)object0));
            }
        }


        final class kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt.computeConstructorTypeParameters.parametersFromContainingFunctions.2 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt.computeConstructorTypeParameters.parametersFromContainingFunctions.2 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt.computeConstructorTypeParameters.parametersFromContainingFunctions.2.INSTANCE = new kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt.computeConstructorTypeParameters.parametersFromContainingFunctions.2();
            }

            public kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt.computeConstructorTypeParameters.parametersFromContainingFunctions.2() {
                super(1);
            }

            public final Boolean invoke(m m0) {
                A.checkNotNullParameter(m0, "it");
                return Boolean.valueOf(!(m0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.l));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((m)object0));
            }
        }


        final class kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt.computeConstructorTypeParameters.parametersFromContainingFunctions.3 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt.computeConstructorTypeParameters.parametersFromContainingFunctions.3 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt.computeConstructorTypeParameters.parametersFromContainingFunctions.3.INSTANCE = new kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt.computeConstructorTypeParameters.parametersFromContainingFunctions.3();
            }

            public kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt.computeConstructorTypeParameters.parametersFromContainingFunctions.3() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((m)object0));
            }

            public final t invoke(m m0) {
                A.checkNotNullParameter(m0, "it");
                List list0 = ((b)m0).getTypeParameters();
                A.checkNotNullExpressionValue(list0, "it as CallableDescriptor).typeParameters");
                return s0.asSequence(list0);
            }
        }

    }
}

