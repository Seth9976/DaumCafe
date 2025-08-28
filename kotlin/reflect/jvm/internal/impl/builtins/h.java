package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.F0;
import kotlin.collections.G0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.BuiltInAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.d;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C;
import kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import kotlin.reflect.jvm.internal.impl.resolve.constants.o;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.n0;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.a;
import kotlin.t;

public abstract class h {
    public static final int contextFunctionTypeParamsCount(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        d d0 = l0.getAnnotations().findAnnotation(r.contextFunctionTypeParams);
        if(d0 == null) {
            return 0;
        }
        g g0 = (g)G0.getValue(d0.getAllValueArguments(), s.CONTEXT_FUNCTION_TYPE_PARAMETER_COUNT_NAME);
        A.checkNotNull(g0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue");
        return ((Number)((o)g0).getValue()).intValue();
    }

    public static final T createFunctionType(n n0, i i0, L l0, List list0, List list1, List list2, L l1, boolean z) {
        A.checkNotNullParameter(n0, "builtIns");
        A.checkNotNullParameter(i0, "annotations");
        A.checkNotNullParameter(list0, "contextReceiverTypes");
        A.checkNotNullParameter(list1, "parameterTypes");
        A.checkNotNullParameter(l1, "returnType");
        List list3 = h.getFunctionTypeArgumentProjections(l0, list0, list1, list2, l1, n0);
        f f0 = h.getFunctionDescriptor(n0, list0.size() + list1.size() + (l0 == null ? 0 : 1), z);
        if(l0 != null) {
            i0 = h.withExtensionFunctionAnnotation(i0, n0);
        }
        if(!list0.isEmpty()) {
            i0 = h.withContextReceiversFunctionAnnotation(i0, n0, list0.size());
        }
        return KotlinTypeFactory.simpleNotNullType(n0.toDefaultAttributes(i0), f0, list3);
    }

    public static T createFunctionType$default(n n0, i i0, L l0, List list0, List list1, List list2, L l1, boolean z, int v, Object object0) {
        return (v & 0x80) == 0 ? h.createFunctionType(n0, i0, l0, list0, list1, list2, l1, z) : h.createFunctionType(n0, i0, l0, list0, list1, list2, l1, false);
    }

    public static final kotlin.reflect.jvm.internal.impl.name.i extractParameterNameFromFunctionTypeArgument(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        d d0 = l0.getAnnotations().findAnnotation(r.parameterName);
        if(d0 == null) {
            return null;
        }
        Object object0 = s0.singleOrNull(d0.getAllValueArguments().values());
        C c0 = object0 instanceof C ? ((C)object0) : null;
        if(c0 != null) {
            String s = (String)c0.getValue();
            if(s != null) {
                if(!kotlin.reflect.jvm.internal.impl.name.i.isValidIdentifier(s)) {
                    s = null;
                }
                return s == null ? null : kotlin.reflect.jvm.internal.impl.name.i.identifier(s);
            }
        }
        return null;
    }

    public static final List getContextReceiverTypesFromFunctionType(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        h.isBuiltinFunctionalType(l0);
        int v = h.contextFunctionTypeParamsCount(l0);
        if(v == 0) {
            return h0.emptyList();
        }
        Iterable iterable0 = l0.getArguments().subList(0, v);
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            L l1 = ((E0)object0).getType();
            A.checkNotNullExpressionValue(l1, "it.type");
            arrayList0.add(l1);
        }
        return arrayList0;
    }

    public static final f getFunctionDescriptor(n n0, int v, boolean z) {
        A.checkNotNullParameter(n0, "builtIns");
        f f0 = z ? n0.getSuspendFunction(v) : n0.getFunction(v);
        A.checkNotNullExpressionValue(f0, "if (isSuspendFunction) b…tFunction(parameterCount)");
        return f0;
    }

    public static final List getFunctionTypeArgumentProjections(L l0, List list0, List list1, List list2, L l1, n n0) {
        kotlin.reflect.jvm.internal.impl.name.i i1;
        A.checkNotNullParameter(list0, "contextReceiverTypes");
        A.checkNotNullParameter(list1, "parameterTypes");
        A.checkNotNullParameter(l1, "returnType");
        A.checkNotNullParameter(n0, "builtIns");
        int v = 0;
        List list3 = new ArrayList(list0.size() + list1.size() + (l0 == null ? 0 : 1) + 1);
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            arrayList0.add(TypeUtilsKt.asTypeProjection(((L)object0)));
        }
        ((ArrayList)list3).addAll(arrayList0);
        a.addIfNotNull(list3, (l0 == null ? null : TypeUtilsKt.asTypeProjection(l0)));
        for(Object object1: list1) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            L l2 = (L)object1;
            if(list2 == null) {
                i1 = null;
            }
            else {
                kotlin.reflect.jvm.internal.impl.name.i i0 = (kotlin.reflect.jvm.internal.impl.name.i)list2.get(v);
                if(i0 != null && !i0.isSpecial()) {
                    i1 = i0;
                }
            }
            if(i1 != null) {
                kotlin.reflect.jvm.internal.impl.name.i i2 = kotlin.reflect.jvm.internal.impl.name.i.identifier("name");
                String s = i1.asString();
                A.checkNotNullExpressionValue(s, "name.asString()");
                Map map0 = F0.mapOf(t.to(i2, new C(s)));
                BuiltInAnnotationDescriptor builtInAnnotationDescriptor0 = new BuiltInAnnotationDescriptor(n0, r.parameterName, map0);
                List list4 = s0.plus(l2.getAnnotations(), builtInAnnotationDescriptor0);
                l2 = TypeUtilsKt.replaceAnnotations(l2, i.Companion.create(list4));
            }
            list3.add(TypeUtilsKt.asTypeProjection(l2));
            ++v;
        }
        ((ArrayList)list3).add(TypeUtilsKt.asTypeProjection(l1));
        return list3;
    }

    public static final FunctionClassKind getFunctionalClassKind(m m0) {
        A.checkNotNullParameter(m0, "<this>");
        if(!(m0 instanceof f)) {
            return null;
        }
        if(!n.isUnderKotlinPackage(m0)) {
            return null;
        }
        kotlin.reflect.jvm.internal.impl.name.f f0 = DescriptorUtilsKt.getFqNameUnsafe(m0);
        if(f0.isSafe() && !f0.isRoot()) {
            String s = f0.shortName().asString();
            A.checkNotNullExpressionValue(s, "shortName().asString()");
            kotlin.reflect.jvm.internal.impl.name.d d0 = f0.toSafe().parent();
            A.checkNotNullExpressionValue(d0, "toSafe().parent()");
            return FunctionClassKind.Companion.getFunctionalClassKind(s, d0);
        }
        return null;
    }

    public static final L getReceiverTypeFromFunctionType(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        h.isBuiltinFunctionalType(l0);
        if(l0.getAnnotations().findAnnotation(r.extensionFunctionType) != null) {
            int v = h.contextFunctionTypeParamsCount(l0);
            return ((E0)l0.getArguments().get(v)).getType();
        }
        return null;
    }

    public static final L getReturnTypeFromFunctionType(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        h.isBuiltinFunctionalType(l0);
        L l1 = ((E0)s0.last(l0.getArguments())).getType();
        A.checkNotNullExpressionValue(l1, "arguments.last().type");
        return l1;
    }

    public static final List getValueParameterTypesFromFunctionType(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        h.isBuiltinFunctionalType(l0);
        List list0 = l0.getArguments();
        int v = h.contextFunctionTypeParamsCount(l0);
        return list0.subList(h.isBuiltinExtensionFunctionalType(l0) + v, list0.size() - 1);
    }

    public static final boolean isBuiltinExtensionFunctionalType(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        return h.isBuiltinFunctionalType(l0) && l0.getAnnotations().findAnnotation(r.extensionFunctionType) != null;
    }

    public static final boolean isBuiltinFunctionalClassDescriptor(m m0) {
        A.checkNotNullParameter(m0, "<this>");
        FunctionClassKind functionClassKind0 = h.getFunctionalClassKind(m0);
        return functionClassKind0 == FunctionClassKind.Function || functionClassKind0 == FunctionClassKind.SuspendFunction;
    }

    public static final boolean isBuiltinFunctionalType(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        kotlin.reflect.jvm.internal.impl.descriptors.h h0 = l0.getConstructor().getDeclarationDescriptor();
        return h0 != null && h.isBuiltinFunctionalClassDescriptor(h0);
    }

    public static final boolean isFunctionType(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        kotlin.reflect.jvm.internal.impl.descriptors.h h0 = l0.getConstructor().getDeclarationDescriptor();
        return (h0 == null ? null : h.getFunctionalClassKind(h0)) == FunctionClassKind.Function;
    }

    public static final boolean isSuspendFunctionType(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        kotlin.reflect.jvm.internal.impl.descriptors.h h0 = l0.getConstructor().getDeclarationDescriptor();
        return (h0 == null ? null : h.getFunctionalClassKind(h0)) == FunctionClassKind.SuspendFunction;
    }

    public static final i withContextReceiversFunctionAnnotation(i i0, n n0, int v) {
        A.checkNotNullParameter(i0, "<this>");
        A.checkNotNullParameter(n0, "builtIns");
        kotlin.reflect.jvm.internal.impl.name.d d0 = r.contextFunctionTypeParams;
        if(!i0.hasAnnotation(d0)) {
            o o0 = new o(v);
            List list0 = s0.plus(i0, new BuiltInAnnotationDescriptor(n0, d0, F0.mapOf(t.to(s.CONTEXT_FUNCTION_TYPE_PARAMETER_COUNT_NAME, o0))));
            return i.Companion.create(list0);
        }
        return i0;
    }

    public static final i withExtensionFunctionAnnotation(i i0, n n0) {
        A.checkNotNullParameter(i0, "<this>");
        A.checkNotNullParameter(n0, "builtIns");
        kotlin.reflect.jvm.internal.impl.name.d d0 = r.extensionFunctionType;
        if(!i0.hasAnnotation(d0)) {
            List list0 = s0.plus(i0, new BuiltInAnnotationDescriptor(n0, d0, G0.emptyMap()));
            return i.Companion.create(list0);
        }
        return i0;
    }
}

