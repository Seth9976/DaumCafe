package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.builtins.d;
import kotlin.reflect.jvm.internal.impl.builtins.e;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.b;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.resolve.f;

public abstract class h {
    public static void a(int v) {
        Object[] arr_object = new Object[3];
        switch(v) {
            case 1: 
            case 2: {
                arr_object[0] = "companionObject";
                break;
            }
            case 3: {
                arr_object[0] = "memberDescriptor";
                break;
            }
            default: {
                arr_object[0] = "propertyDescriptor";
            }
        }
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/load/java/DescriptorsJvmAbiUtil";
        switch(v) {
            case 1: {
                arr_object[2] = "isClassCompanionObjectWithBackingFieldsInOuter";
                break;
            }
            case 2: {
                arr_object[2] = "isMappedIntrinsicCompanionObject";
                break;
            }
            case 3: {
                arr_object[2] = "hasJvmFieldAnnotation";
                break;
            }
            default: {
                arr_object[2] = "isPropertyWithBackingFieldInOuterClass";
            }
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }

    public static boolean hasJvmFieldAnnotation(c c0) {
        if(c0 != null) {
            if(c0 instanceof h0) {
                J j0 = ((h0)c0).getBackingField();
                return j0 == null || !((b)j0).getAnnotations().hasAnnotation(E.JVM_FIELD_ANNOTATION_FQ_NAME) ? c0.getAnnotations().hasAnnotation(E.JVM_FIELD_ANNOTATION_FQ_NAME) : true;
            }
            return c0.getAnnotations().hasAnnotation(E.JVM_FIELD_ANNOTATION_FQ_NAME);
        }
        h.a(3);
        throw null;
    }

    public static boolean isClassCompanionObjectWithBackingFieldsInOuter(m m0) {
        if(m0 != null) {
            return f.isCompanionObject(m0) && f.isClassOrEnumClass(m0.getContainingDeclaration()) && !h.isMappedIntrinsicCompanionObject(((kotlin.reflect.jvm.internal.impl.descriptors.f)m0));
        }
        h.a(1);
        throw null;
    }

    public static boolean isMappedIntrinsicCompanionObject(kotlin.reflect.jvm.internal.impl.descriptors.f f0) {
        if(f0 != null) {
            return e.isMappedIntrinsicCompanionObject(d.INSTANCE, f0);
        }
        h.a(2);
        throw null;
    }

    public static boolean isPropertyWithBackingFieldInOuterClass(h0 h00) {
        if(h00 != null) {
            if(h00.getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
                return false;
            }
            return h.isClassCompanionObjectWithBackingFieldsInOuter(h00.getContainingDeclaration()) ? true : f.isCompanionObject(h00.getContainingDeclaration()) && h.hasJvmFieldAnnotation(h00);
        }
        h.a(0);
        throw null;
    }
}

