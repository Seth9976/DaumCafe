package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import U7.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.b;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.e;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.O0;

final class TypeAliasConstructorDescriptorImpl.withDispatchReceiver.2 extends Lambda implements a {
    final e $underlyingConstructorDescriptor;

    public TypeAliasConstructorDescriptorImpl.withDispatchReceiver.2(f0 f00, e e0) {
        f0.this = f00;
        this.$underlyingConstructorDescriptor = e0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final f0 invoke() {
        i i0 = ((b)this.$underlyingConstructorDescriptor).getAnnotations();
        CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0 = ((F)this.$underlyingConstructorDescriptor).getKind();
        A.checkNotNullExpressionValue(callableMemberDescriptor$Kind0, "underlyingConstructorDescriptor.kind");
        o0 o00 = ((s)f0.this.getTypeAliasDescriptor()).getSource();
        A.checkNotNullExpressionValue(o00, "typeAliasDescriptor.source");
        f0 f00 = new f0(f0.this.getStorageManager(), f0.this.getTypeAliasDescriptor(), this.$underlyingConstructorDescriptor, f0.this, i0, callableMemberDescriptor$Kind0, o00, null);
        f0 f01 = f0.this;
        e e0 = this.$underlyingConstructorDescriptor;
        O0 o01 = e0.access$getTypeSubstitutorForUnderlyingClass(f0.Companion, f01.getTypeAliasDescriptor());
        k0 k00 = null;
        if(o01 == null) {
            return null;
        }
        k0 k01 = ((F)e0).getDispatchReceiverParameter();
        if(k01 != null) {
            k00 = ((g)k01).substitute(o01);
        }
        List list0 = ((F)e0).getContextReceiverParameters();
        A.checkNotNullExpressionValue(list0, "underlyingConstructorDes…contextReceiverParameters");
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            arrayList0.add(((g)(((k0)object0))).substitute(o01));
        }
        List list1 = ((AbstractTypeAliasDescriptor)f01.getTypeAliasDescriptor()).getDeclaredTypeParameters();
        List list2 = f01.getValueParameters();
        L l0 = f01.getReturnType();
        G g0 = ((AbstractTypeAliasDescriptor)f01.getTypeAliasDescriptor()).getVisibility();
        f00.initialize(null, k00, arrayList0, list1, list2, l0, Modality.FINAL, g0);
        return f00;
    }
}

