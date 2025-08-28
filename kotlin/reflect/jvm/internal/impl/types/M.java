package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.d;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.util.x;
import kotlin.reflect.z;

public abstract class m {
    public static final z[] a;
    public static final x b;

    static {
        m.a = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinPackage(m.class, "descriptors"), "annotationsAttribute", "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;"))};
        d d0 = G.getOrCreateKotlinClass(l.class);
        x x0 = m0.Companion.generateNullableAccessor(d0);
        A.checkNotNull(x0, "null cannot be cast to non-null type kotlin.properties.ReadOnlyProperty<org.jetbrains.kotlin.types.TypeAttributes, T of org.jetbrains.kotlin.types.TypeAttributes.Companion.attributeAccessor?>");
        m.b = x0;
    }

    public static final i getAnnotations(m0 m00) {
        A.checkNotNullParameter(m00, "<this>");
        l l0 = m.getAnnotationsAttribute(m00);
        if(l0 != null) {
            i i0 = l0.getAnnotations();
            return i0 == null ? i.Companion.getEMPTY() : i0;
        }
        return i.Companion.getEMPTY();
    }

    public static final l getAnnotationsAttribute(m0 m00) {
        A.checkNotNullParameter(m00, "<this>");
        return (l)m.b.getValue(m00, m.a[0]);
    }
}

