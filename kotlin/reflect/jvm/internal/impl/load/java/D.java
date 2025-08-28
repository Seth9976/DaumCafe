package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.n0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import kotlin.reflect.jvm.internal.impl.resolve.constants.j;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

public final class d extends b {
    public d(C c0) {
        A.checkNotNullParameter(c0, "javaTypeEnhancementState");
        super(c0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.b
    public Iterable enumArguments(Object object0, boolean z) {
        A.checkNotNullParameter(((kotlin.reflect.jvm.internal.impl.descriptors.annotations.d)object0), "<this>");
        Map map0 = ((kotlin.reflect.jvm.internal.impl.descriptors.annotations.d)object0).getAllValueArguments();
        Iterable iterable0 = new ArrayList();
        for(Object object1: map0.entrySet()) {
            i i0 = (i)((Map.Entry)object1).getKey();
            g g0 = (g)((Map.Entry)object1).getValue();
            n0.addAll(((Collection)iterable0), (!z || A.areEqual(i0, F.DEFAULT_ANNOTATION_MEMBER_NAME) ? d.f(g0) : h0.emptyList()));
        }
        return iterable0;
    }

    public static List f(g g0) {
        if(g0 instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.b) {
            Iterable iterable0 = (Iterable)((kotlin.reflect.jvm.internal.impl.resolve.constants.b)g0).getValue();
            List list0 = new ArrayList();
            for(Object object0: iterable0) {
                n0.addAll(list0, d.f(((g)object0)));
            }
            return list0;
        }
        return g0 instanceof j ? f0.listOf(((j)g0).getEnumEntryName().getIdentifier()) : h0.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.b
    public kotlin.reflect.jvm.internal.impl.name.d getFqName(Object object0) {
        A.checkNotNullParameter(((kotlin.reflect.jvm.internal.impl.descriptors.annotations.d)object0), "<this>");
        return ((kotlin.reflect.jvm.internal.impl.descriptors.annotations.d)object0).getFqName();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.b
    public Object getKey(Object object0) {
        A.checkNotNullParameter(((kotlin.reflect.jvm.internal.impl.descriptors.annotations.d)object0), "<this>");
        Object object1 = DescriptorUtilsKt.getAnnotationClass(((kotlin.reflect.jvm.internal.impl.descriptors.annotations.d)object0));
        A.checkNotNull(object1);
        return object1;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.b
    public Iterable getMetaAnnotations(Object object0) {
        A.checkNotNullParameter(((kotlin.reflect.jvm.internal.impl.descriptors.annotations.d)object0), "<this>");
        f f0 = DescriptorUtilsKt.getAnnotationClass(((kotlin.reflect.jvm.internal.impl.descriptors.annotations.d)object0));
        if(f0 != null) {
            Iterable iterable0 = f0.getAnnotations();
            if(iterable0 != null) {
                return iterable0;
            }
        }
        return h0.emptyList();
    }
}

