package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.B0;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.jvm.internal.impl.descriptors.i0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.V;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.T;

public abstract class h {
    static {
        A.checkNotNullExpressionValue(c.topLevel(new d("kotlin.jvm.JvmInline")), "topLevel(JVM_INLINE_ANNOTATION_FQ_NAME)");
    }

    public static final boolean isGetterOfUnderlyingPropertyOfInlineClass(b b0) {
        A.checkNotNullParameter(b0, "<this>");
        if(b0 instanceof i0) {
            h0 h00 = ((V)(((i0)b0))).getCorrespondingProperty();
            A.checkNotNullExpressionValue(h00, "correspondingProperty");
            return h.isUnderlyingPropertyOfInlineClass(h00);
        }
        return false;
    }

    public static final boolean isInlineClass(m m0) {
        A.checkNotNullParameter(m0, "<this>");
        return m0 instanceof f && ((f)m0).getValueClassRepresentation() instanceof M;
    }

    public static final boolean isInlineClassType(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        kotlin.reflect.jvm.internal.impl.descriptors.h h0 = l0.getConstructor().getDeclarationDescriptor();
        return h0 == null ? false : h.isInlineClass(h0);
    }

    public static final boolean isMultiFieldValueClass(m m0) {
        A.checkNotNullParameter(m0, "<this>");
        return m0 instanceof f && ((f)m0).getValueClassRepresentation() instanceof kotlin.reflect.jvm.internal.impl.descriptors.V;
    }

    public static final boolean isUnderlyingPropertyOfInlineClass(B0 b00) {
        A.checkNotNullParameter(b00, "<this>");
        if(b00.getExtensionReceiverParameter() == null) {
            m m0 = b00.getContainingDeclaration();
            Object object0 = null;
            f f0 = m0 instanceof f ? ((f)m0) : null;
            if(f0 != null) {
                M m1 = DescriptorUtilsKt.getInlineClassRepresentation(f0);
                if(m1 != null) {
                    object0 = m1.getUnderlyingPropertyName();
                }
            }
            return A.areEqual(object0, b00.getName());
        }
        return false;
    }

    public static final boolean isValueClass(m m0) {
        A.checkNotNullParameter(m0, "<this>");
        return h.isInlineClass(m0) || h.isMultiFieldValueClass(m0);
    }

    public static final L unsubstitutedUnderlyingType(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        kotlin.reflect.jvm.internal.impl.descriptors.h h0 = l0.getConstructor().getDeclarationDescriptor();
        f f0 = h0 instanceof f ? ((f)h0) : null;
        if(f0 != null) {
            M m0 = DescriptorUtilsKt.getInlineClassRepresentation(f0);
            if(m0 != null) {
                return (T)m0.getUnderlyingType();
            }
        }
        return null;
    }
}

