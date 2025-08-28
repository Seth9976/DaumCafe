package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import java.util.LinkedHashSet;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.Z;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.i;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.r;

public final class b extends y {
    public static final b INSTANCE;

    static {
        b.INSTANCE = new b();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/resolve/y;-><init>()V
    }

    public static final void a(f f0, LinkedHashSet linkedHashSet0, o o0, boolean z) {
        for(Object object0: r.getContributedDescriptors$default(o0, i.CLASSIFIERS, null, 2, null)) {
            m m0 = (m)object0;
            if(m0 instanceof f) {
                f f1 = (f)m0;
                if(f1.isExpect()) {
                    kotlin.reflect.jvm.internal.impl.name.i i0 = f1.getName();
                    A.checkNotNullExpressionValue(i0, "descriptor.name");
                    h h0 = o0.getContributedClassifier(i0, NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
                    if(h0 instanceof f) {
                        f1 = (f)h0;
                    }
                    else {
                        f1 = h0 instanceof u0 ? ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.m)(((u0)h0))).getClassDescriptor() : null;
                    }
                }
                if(f1 != null) {
                    if(kotlin.reflect.jvm.internal.impl.resolve.f.isDirectSubclass(f1, f0)) {
                        linkedHashSet0.add(f1);
                    }
                    if(z) {
                        o o1 = f1.getUnsubstitutedInnerClassesScope();
                        A.checkNotNullExpressionValue(o1, "refinedDescriptor.unsubstitutedInnerClassesScope");
                        b.a(f0, linkedHashSet0, o1, true);
                    }
                }
            }
        }
    }

    public Collection computeSealedSubclasses(f f0, boolean z) {
        m m0;
        A.checkNotNullParameter(f0, "sealedClass");
        if(f0.getModality() != Modality.SEALED) {
            return h0.emptyList();
        }
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        if(z) {
            Object object0 = null;
            for(Object object1: DescriptorUtilsKt.getParents(f0)) {
                if(((m)object1) instanceof Z) {
                    object0 = object1;
                    break;
                }
            }
            m0 = (m)object0;
        }
        else {
            m0 = f0.getContainingDeclaration();
        }
        if(m0 instanceof Z) {
            b.a(f0, linkedHashSet0, ((Z)m0).getMemberScope(), z);
        }
        o o0 = f0.getUnsubstitutedInnerClassesScope();
        A.checkNotNullExpressionValue(o0, "sealedClass.unsubstitutedInnerClassesScope");
        b.a(f0, linkedHashSet0, o0, true);
        return s0.sortedWith(linkedHashSet0, new a());
    }
}

