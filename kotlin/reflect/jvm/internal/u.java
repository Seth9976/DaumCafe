package kotlin.reflect.jvm.internal;

import h8.a;
import java.lang.reflect.Method;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.f;
import kotlin.reflect.jvm.internal.impl.builtins.s;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.jvm.internal.impl.descriptors.i0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.X;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.r;
import kotlin.reflect.jvm.internal.impl.descriptors.j0;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.t;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.w;
import kotlin.reflect.jvm.internal.impl.load.java.E;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.b;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.g;
import kotlin.reflect.jvm.internal.impl.load.kotlin.Z;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Constructor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Property;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmPropertySignature;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.h;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.k;
import m8.j;
import n8.n;
import o8.e;

public final class U {
    public static final U INSTANCE;
    public static final c a;

    static {
        U.INSTANCE = new U();  // 初始化器: Ljava/lang/Object;-><init>()V
        c c0 = c.topLevel(new d("java.lang.Void"));
        A.checkNotNullExpressionValue(c0, "topLevel(FqName(\"java.lang.Void\"))");
        U.a = c0;
    }

    public static l a(L l0) {
        String s = SpecialBuiltinMembers.getJvmMethodNameIfSpecial(l0);
        if(s == null) {
            if(l0 instanceof i0) {
                String s1 = DescriptorUtilsKt.getPropertyIfAccessor(l0).getName().asString();
                A.checkNotNullExpressionValue(s1, "descriptor.propertyIfAccessor.name.asString()");
                return new l(new e(E.getterName(s1), Z.computeJvmDescriptor$default(l0, false, false, 1, null)));
            }
            if(l0 instanceof j0) {
                String s2 = DescriptorUtilsKt.getPropertyIfAccessor(l0).getName().asString();
                A.checkNotNullExpressionValue(s2, "descriptor.propertyIfAccessor.name.asString()");
                return new l(new e(E.setterName(s2), Z.computeJvmDescriptor$default(l0, false, false, 1, null)));
            }
            s = ((r)l0).getName().asString();
            A.checkNotNullExpressionValue(s, "descriptor.name.asString()");
        }
        return new l(new e(s, Z.computeJvmDescriptor$default(l0, false, false, 1, null)));
    }

    public final c mapJvmClassToKotlinClassId(Class class0) {
        A.checkNotNullParameter(class0, "klass");
        PrimitiveType primitiveType0 = null;
        if(class0.isArray()) {
            Class class1 = class0.getComponentType();
            A.checkNotNullExpressionValue(class1, "klass.componentType");
            if(class1.isPrimitive()) {
                primitiveType0 = JvmPrimitiveType.get(class1.getSimpleName()).getPrimitiveType();
            }
            if(primitiveType0 != null) {
                return new c(s.BUILT_INS_PACKAGE_FQ_NAME, primitiveType0.getArrayTypeName());
            }
            c c0 = c.topLevel(kotlin.reflect.jvm.internal.impl.builtins.r.array.toSafe());
            A.checkNotNullExpressionValue(c0, "topLevel(StandardNames.FqNames.array.toSafe())");
            return c0;
        }
        if(A.areEqual(class0, Void.TYPE)) {
            return U.a;
        }
        if(class0.isPrimitive()) {
            primitiveType0 = JvmPrimitiveType.get(class0.getSimpleName()).getPrimitiveType();
        }
        if(primitiveType0 != null) {
            return new c(s.BUILT_INS_PACKAGE_FQ_NAME, primitiveType0.getTypeName());
        }
        c c1 = ReflectClassUtilKt.getClassId(class0);
        if(!c1.isLocal()) {
            d d0 = c1.asSingleFqName();
            A.checkNotNullExpressionValue(d0, "classId.asSingleFqName()");
            c c2 = f.INSTANCE.mapJavaToKotlin(d0);
            return c2 == null ? c1 : c2;
        }
        return c1;
    }

    public final kotlin.reflect.jvm.internal.r mapPropertySignature(h0 h00) {
        A.checkNotNullParameter(h00, "possiblyOverriddenProperty");
        h0 h01 = ((h0)kotlin.reflect.jvm.internal.impl.resolve.f.unwrapFakeOverride(h00)).getOriginal();
        A.checkNotNullExpressionValue(h01, "unwrapFakeOverride(possi…rriddenProperty).original");
        l l0 = null;
        if(h01 instanceof k) {
            ProtoBuf.Property protoBuf$Property0 = ((k)h01).getProto();
            A.checkNotNullExpressionValue(n.propertySignature, "propertySignature");
            JvmProtoBuf.JvmPropertySignature jvmProtoBuf$JvmPropertySignature0 = (JvmProtoBuf.JvmPropertySignature)j.getExtensionOrNull(protoBuf$Property0, n.propertySignature);
            if(jvmProtoBuf$JvmPropertySignature0 != null) {
                return new p(h01, protoBuf$Property0, jvmProtoBuf$JvmPropertySignature0, ((k)h01).getNameResolver(), ((k)h01).getTypeTable());
            }
        }
        else if(h01 instanceof g) {
            o0 o00 = ((g)h01).getSource();
            a a0 = o00 instanceof a ? ((a)o00) : null;
            i8.l l1 = a0 == null ? null : ((e8.n)a0).getJavaElement();
            if(l1 instanceof t) {
                return new kotlin.reflect.jvm.internal.n(((t)l1).getMember());
            }
            if(!(l1 instanceof w)) {
                throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java field " + h01 + " (source = " + l1 + ')');
            }
            Method method0 = ((w)l1).getMember();
            j0 j00 = ((X)h01).getSetter();
            o0 o01 = j00 == null ? null : ((kotlin.reflect.jvm.internal.impl.descriptors.impl.s)j00).getSource();
            a a1 = o01 instanceof a ? ((a)o01) : null;
            i8.l l2 = a1 == null ? null : ((e8.n)a1).getJavaElement();
            w w0 = l2 instanceof w ? ((w)l2) : null;
            if(w0 != null) {
                l0 = w0.getMember();
            }
            return new o(method0, ((Method)l0));
        }
        i0 i00 = h01.getGetter();
        A.checkNotNull(i00);
        l l3 = U.a(i00);
        j0 j01 = h01.getSetter();
        if(j01 != null) {
            l0 = U.a(j01);
        }
        return new q(l3, l0);
    }

    public final m mapSignature(L l0) {
        i8.l l1 = null;
        A.checkNotNullParameter(l0, "possiblySubstitutedFunction");
        L l2 = ((L)kotlin.reflect.jvm.internal.impl.resolve.f.unwrapFakeOverride(l0)).getOriginal();
        A.checkNotNullExpressionValue(l2, "unwrapFakeOverride(possi…titutedFunction).original");
        if(l2 instanceof kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c) {
            kotlin.reflect.jvm.internal.impl.protobuf.E e0 = ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c)l2).getProto();
            if(e0 instanceof ProtoBuf.Function) {
                m8.g g0 = ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c)l2).getNameResolver();
                m8.l l3 = ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c)l2).getTypeTable();
                e e1 = o8.n.INSTANCE.getJvmMethodSignature(((ProtoBuf.Function)e0), g0, l3);
                if(e1 != null) {
                    return new l(e1);
                }
            }
            if(e0 instanceof ProtoBuf.Constructor) {
                m8.g g1 = ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c)l2).getNameResolver();
                m8.l l4 = ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c)l2).getTypeTable();
                e e2 = o8.n.INSTANCE.getJvmConstructorSignature(((ProtoBuf.Constructor)e0), g1, l4);
                if(e2 != null) {
                    kotlin.reflect.jvm.internal.impl.descriptors.m m0 = l0.getContainingDeclaration();
                    A.checkNotNullExpressionValue(m0, "possiblySubstitutedFunction.containingDeclaration");
                    return h.isInlineClass(m0) ? new l(e2) : new kotlin.reflect.jvm.internal.k(e2);
                }
            }
            return U.a(l2);
        }
        if(l2 instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.f) {
            o0 o00 = ((kotlin.reflect.jvm.internal.impl.load.java.descriptors.f)l2).getSource();
            a a0 = o00 instanceof a ? ((a)o00) : null;
            i8.l l5 = a0 == null ? null : ((e8.n)a0).getJavaElement();
            if(l5 instanceof w) {
                l1 = (w)l5;
            }
            if(l1 != null) {
                Method method0 = ((w)l1).getMember();
                if(method0 != null) {
                    return new kotlin.reflect.jvm.internal.j(method0);
                }
            }
            throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java method " + l2);
        }
        if(l2 instanceof b) {
            o0 o01 = ((b)l2).getSource();
            a a1 = o01 instanceof a ? ((a)o01) : null;
            if(a1 != null) {
                l1 = ((e8.n)a1).getJavaElement();
            }
            if(l1 instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.q) {
                return new JvmFunctionSignature.JavaConstructor(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.q)l1).getMember());
            }
            if(!(l1 instanceof ReflectJavaClass) || !((ReflectJavaClass)l1).isAnnotationType()) {
                throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java constructor " + l2 + " (" + l1 + ')');
            }
            return new JvmFunctionSignature.FakeJavaAnnotationConstructor(((ReflectJavaClass)l1).getElement());
        }
        if(!kotlin.reflect.jvm.internal.impl.resolve.e.isEnumValueOfMethod(l2) && !kotlin.reflect.jvm.internal.impl.resolve.e.isEnumValuesMethod(l2) && (!A.areEqual(((r)l2).getName(), kotlin.reflect.jvm.internal.impl.builtins.jvm.b.Companion.getCLONE_NAME()) || !l2.getValueParameters().isEmpty())) {
            throw new KotlinReflectionInternalError("Unknown origin of " + l2 + " (" + l2.getClass() + ')');
        }
        return U.a(l2);
    }
}

