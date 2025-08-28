package kotlin.reflect.jvm.internal.impl.load.java;

import U7.l;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.r;
import kotlin.reflect.jvm.internal.impl.load.kotlin.Z;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

public final class BuiltinMethodsWithSpecialGenericSignature extends N {
    public static final BuiltinMethodsWithSpecialGenericSignature INSTANCE;

    static {
        BuiltinMethodsWithSpecialGenericSignature.INSTANCE = new BuiltinMethodsWithSpecialGenericSignature();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/load/java/N;-><init>()V
    }

    public static final boolean access$getHasErasedValueParametersInJava(BuiltinMethodsWithSpecialGenericSignature builtinMethodsWithSpecialGenericSignature0, c c0) {
        builtinMethodsWithSpecialGenericSignature0.getClass();
        return s0.contains(N.Companion.getERASED_VALUE_PARAMETERS_SIGNATURES(), Z.computeJvmSignature(c0));
    }

    public static final L getOverriddenBuiltinFunctionWithErasedValueParametersInJava(L l0) {
        A.checkNotNullParameter(l0, "functionDescriptor");
        i i0 = ((r)l0).getName();
        A.checkNotNullExpressionValue(i0, "functionDescriptor.name");
        return BuiltinMethodsWithSpecialGenericSignature.INSTANCE.getSameAsBuiltinMethodWithErasedValueParameters(i0) ? ((L)DescriptorUtilsKt.firstOverridden$default(l0, false, kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava.1.INSTANCE, 1, null)) : null;

        final class kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava.1();
            }

            public kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava.1() {
                super(1);
            }

            public final Boolean invoke(c c0) {
                A.checkNotNullParameter(c0, "it");
                return Boolean.valueOf(BuiltinMethodsWithSpecialGenericSignature.access$getHasErasedValueParametersInJava(BuiltinMethodsWithSpecialGenericSignature.INSTANCE, c0));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((c)object0));
            }
        }

    }

    public final boolean getSameAsBuiltinMethodWithErasedValueParameters(i i0) {
        A.checkNotNullParameter(i0, "<this>");
        return N.Companion.getERASED_VALUE_PARAMETERS_SHORT_NAMES().contains(i0);
    }

    public static final SpecialGenericSignatures.SpecialSignatureInfo getSpecialSignatureInfo(c c0) {
        A.checkNotNullParameter(c0, "<this>");
        M m0 = N.Companion;
        if(!m0.getERASED_VALUE_PARAMETERS_SHORT_NAMES().contains(c0.getName())) {
            return null;
        }
        c c1 = DescriptorUtilsKt.firstOverridden$default(c0, false, kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature.getSpecialSignatureInfo.builtinSignature.1.INSTANCE, 1, null);
        if(c1 != null) {
            String s = Z.computeJvmSignature(c1);
            return s == null ? null : m0.getSpecialSignatureInfo(s);
        }
        return null;

        final class kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature.getSpecialSignatureInfo.builtinSignature.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature.getSpecialSignatureInfo.builtinSignature.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature.getSpecialSignatureInfo.builtinSignature.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature.getSpecialSignatureInfo.builtinSignature.1();
            }

            public kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature.getSpecialSignatureInfo.builtinSignature.1() {
                super(1);
            }

            public final Boolean invoke(c c0) {
                A.checkNotNullParameter(c0, "it");
                return !(c0 instanceof L) || !BuiltinMethodsWithSpecialGenericSignature.access$getHasErasedValueParametersInJava(BuiltinMethodsWithSpecialGenericSignature.INSTANCE, c0) ? false : true;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((c)object0));
            }
        }

    }
}

