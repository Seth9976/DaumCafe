package kotlin.reflect.jvm.internal.impl.load.java;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.g0;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.checker.x;

public abstract class SpecialBuiltinMembers {
    public static final boolean doesOverrideBuiltinWithDifferentJvmName(c c0) {
        A.checkNotNullParameter(c0, "<this>");
        return SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName(c0) != null;
    }

    public static final String getJvmMethodNameIfSpecial(c c0) {
        A.checkNotNullParameter(c0, "callableMemberDescriptor");
        c c1 = n.isBuiltIn(c0) ? SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName(c0) : null;
        if(c1 != null) {
            c c2 = DescriptorUtilsKt.getPropertyIfAccessor(c1);
            if(c2 != null) {
                if(c2 instanceof h0) {
                    return ClassicBuiltinSpecialProperties.INSTANCE.getBuiltinSpecialPropertyGetterName(c2);
                }
                if(c2 instanceof m0) {
                    i i0 = BuiltinMethodsWithDifferentJvmName.INSTANCE.getJvmName(((m0)c2));
                    return i0 == null ? null : i0.asString();
                }
            }
        }
        return null;
    }

    public static final c getOverriddenBuiltinWithDifferentJvmName(c c0) {
        A.checkNotNullParameter(c0, "<this>");
        i i0 = c0.getName();
        if(!N.Companion.getORIGINAL_SHORT_NAMES().contains(i0)) {
            i i1 = DescriptorUtilsKt.getPropertyIfAccessor(c0).getName();
            if(!e.INSTANCE.getSPECIAL_SHORT_NAMES().contains(i1)) {
                return null;
            }
        }
        if((c0 instanceof h0 ? true : c0 instanceof g0)) {
            return DescriptorUtilsKt.firstOverridden$default(c0, false, kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName.1.INSTANCE, 1, null);
        }
        return c0 instanceof m0 ? DescriptorUtilsKt.firstOverridden$default(c0, false, kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName.2.INSTANCE, 1, null) : null;

        final class kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName.1();
            }

            public kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName.1() {
                super(1);
            }

            public final Boolean invoke(c c0) {
                A.checkNotNullParameter(c0, "it");
                c c1 = DescriptorUtilsKt.getPropertyIfAccessor(c0);
                return Boolean.valueOf(ClassicBuiltinSpecialProperties.INSTANCE.hasBuiltinSpecialPropertyFqName(c1));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((c)object0));
            }
        }


        final class kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName.2 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName.2 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName.2.INSTANCE = new kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName.2();
            }

            public kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName.2() {
                super(1);
            }

            public final Boolean invoke(c c0) {
                A.checkNotNullParameter(c0, "it");
                return Boolean.valueOf(BuiltinMethodsWithDifferentJvmName.INSTANCE.isBuiltinFunctionWithDifferentNameInJvm(((m0)c0)));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((c)object0));
            }
        }

    }

    public static final c getOverriddenSpecialBuiltin(c c0) {
        A.checkNotNullParameter(c0, "<this>");
        c c1 = SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName(c0);
        if(c1 != null) {
            return c1;
        }
        i i0 = c0.getName();
        A.checkNotNullExpressionValue(i0, "name");
        return BuiltinMethodsWithSpecialGenericSignature.INSTANCE.getSameAsBuiltinMethodWithErasedValueParameters(i0) ? DescriptorUtilsKt.firstOverridden$default(c0, false, kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers.getOverriddenSpecialBuiltin.2.INSTANCE, 1, null) : null;

        final class kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers.getOverriddenSpecialBuiltin.2 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers.getOverriddenSpecialBuiltin.2 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers.getOverriddenSpecialBuiltin.2.INSTANCE = new kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers.getOverriddenSpecialBuiltin.2();
            }

            public kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers.getOverriddenSpecialBuiltin.2() {
                super(1);
            }

            public final Boolean invoke(c c0) {
                A.checkNotNullParameter(c0, "it");
                return !n.isBuiltIn(c0) || BuiltinMethodsWithSpecialGenericSignature.getSpecialSignatureInfo(c0) == null ? false : true;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((c)object0));
            }
        }

    }

    public static final boolean hasRealKotlinSuperClassWithOverrideOf(f f0, b b0) {
        A.checkNotNullParameter(f0, "<this>");
        A.checkNotNullParameter(b0, "specialCallableDescriptor");
        m m0 = b0.getContainingDeclaration();
        A.checkNotNull(m0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        T t0 = ((f)m0).getDefaultType();
        A.checkNotNullExpressionValue(t0, "specialCallableDescripto…ssDescriptor).defaultType");
        for(f f1 = kotlin.reflect.jvm.internal.impl.resolve.f.getSuperClassDescriptor(f0); f1 != null; f1 = kotlin.reflect.jvm.internal.impl.resolve.f.getSuperClassDescriptor(f1)) {
            if(!(f1 instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.c) && x.findCorrespondingSupertype(f1.getDefaultType(), t0) != null) {
                return !n.isBuiltIn(f1);
            }
        }
        return false;
    }

    public static final boolean isFromJava(c c0) {
        A.checkNotNullParameter(c0, "<this>");
        return DescriptorUtilsKt.getPropertyIfAccessor(c0).getContainingDeclaration() instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.c;
    }

    public static final boolean isFromJavaOrBuiltins(c c0) {
        A.checkNotNullParameter(c0, "<this>");
        return SpecialBuiltinMembers.isFromJava(c0) || n.isBuiltIn(c0);
    }
}

