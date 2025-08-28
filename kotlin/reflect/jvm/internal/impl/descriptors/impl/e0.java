package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.e;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.m;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.types.I;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.O0;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.X;
import t8.h;

public final class e0 {
    public e0(s s0) {
        super();
    }

    public static final O0 access$getTypeSubstitutorForUnderlyingClass(e0 e00, u0 u00) {
        e00.getClass();
        return ((m)u00).getClassDescriptor() == null ? null : O0.create(((m)u00).getExpandedType());
    }

    public final d0 createIfAvailable(E e0, u0 u00, e e1) {
        List list2;
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(u00, "typeAliasDescriptor");
        A.checkNotNullParameter(e1, "constructor");
        k0 k00 = null;
        O0 o00 = ((m)u00).getClassDescriptor() == null ? null : O0.create(((m)u00).getExpandedType());
        if(o00 == null) {
            return null;
        }
        e e2 = ((n)e1).substitute(o00);
        if(e2 == null) {
            return null;
        }
        i i0 = ((n)e1).getAnnotations();
        CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0 = ((n)e1).getKind();
        A.checkNotNullExpressionValue(callableMemberDescriptor$Kind0, "constructor.kind");
        o0 o01 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.s)u00).getSource();
        A.checkNotNullExpressionValue(o01, "typeAliasDescriptor.source");
        d0 d00 = new f0(e0, u00, e2, null, i0, callableMemberDescriptor$Kind0, o01, null);
        List list0 = F.getSubstitutedValueParameters(d00, ((n)e1).getValueParameters(), o00);
        if(list0 == null) {
            return null;
        }
        T t0 = I.lowerIfFlexible(((F)e2).getReturnType().unwrap());
        T t1 = ((m)u00).getDefaultType();
        A.checkNotNullExpressionValue(t1, "typeAliasDescriptor.defaultType");
        T t2 = X.withAbbreviation(t0, t1);
        k0 k01 = ((n)e1).getDispatchReceiverParameter();
        if(k01 != null) {
            k00 = kotlin.reflect.jvm.internal.impl.resolve.e.createExtensionReceiverParameterForCallable(d00, o00.safeSubstitute(((g)k01).getType(), Variance.INVARIANT), i.Companion.getEMPTY());
        }
        f f0 = ((m)u00).getClassDescriptor();
        if(f0 == null) {
            list2 = h0.emptyList();
        }
        else {
            List list1 = ((n)e1).getContextReceiverParameters();
            A.checkNotNullExpressionValue(list1, "constructor.contextReceiverParameters");
            list2 = new ArrayList(i0.collectionSizeOrDefault(list1, 10));
            int v = 0;
            for(Object object0: list1) {
                if(v < 0) {
                    h0.throwIndexOverflow();
                }
                L l0 = o00.safeSubstitute(((g)(((k0)object0))).getType(), Variance.INVARIANT);
                h h0 = ((g)(((k0)object0))).getValue();
                A.checkNotNull(h0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver");
                ((ArrayList)list2).add(kotlin.reflect.jvm.internal.impl.resolve.e.createContextReceiverParameterForClass(f0, l0, ((t8.f)h0).getCustomLabelName(), i.Companion.getEMPTY(), v));
                ++v;
            }
        }
        List list3 = ((AbstractTypeAliasDescriptor)u00).getDeclaredTypeParameters();
        G g0 = ((AbstractTypeAliasDescriptor)u00).getVisibility();
        ((F)d00).initialize(k00, null, list2, list3, list0, t2, Modality.FINAL, g0);
        return d00;
    }
}

