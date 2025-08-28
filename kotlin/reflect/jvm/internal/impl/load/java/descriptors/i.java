package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.p;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.types.L;

public abstract class i {
    public static final List copyValueParameters(Collection collection0, Collection collection1, b b0) {
        A.checkNotNullParameter(collection0, "newValueParameterTypes");
        A.checkNotNullParameter(collection1, "oldValueParameters");
        A.checkNotNullParameter(b0, "newOwner");
        collection0.size();
        collection1.size();
        Iterable iterable0 = s0.zip(collection0, collection1);
        List list0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            L l0 = (L)((Pair)object0).component1();
            kotlin.reflect.jvm.internal.impl.descriptors.impl.i0 i00 = (kotlin.reflect.jvm.internal.impl.descriptors.impl.i0)(((z0)((Pair)object0).component2()));
            kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i0 = i00.getAnnotations();
            kotlin.reflect.jvm.internal.impl.name.i i1 = i00.getName();
            A.checkNotNullExpressionValue(i1, "oldParameter.name");
            boolean z = i00.declaresDefaultValue();
            L l1 = i00.getVarargElementType() == null ? null : DescriptorUtilsKt.getModule(b0).getBuiltIns().getArrayElementType(l0);
            o0 o00 = i00.getSource();
            A.checkNotNullExpressionValue(o00, "oldParameter.source");
            list0.add(new kotlin.reflect.jvm.internal.impl.descriptors.impl.i0(b0, null, i00.getIndex(), i0, i1, l0, z, i00.isCrossinline(), i00.isNoinline(), l1, o00));
        }
        return list0;
    }

    public static final p getParentJavaStaticClassScope(f f0) {
        A.checkNotNullParameter(f0, "<this>");
        f f1 = DescriptorUtilsKt.getSuperClassNotAny(f0);
        p p0 = null;
        if(f1 == null) {
            return null;
        }
        o o0 = f1.getStaticScope();
        if(o0 instanceof p) {
            p0 = (p)o0;
        }
        return p0 == null ? i.getParentJavaStaticClassScope(f1) : p0;
    }
}

