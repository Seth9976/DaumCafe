package b8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.builtins.h;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.E;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.F;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.b0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.j0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.r;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.O0;
import kotlin.reflect.jvm.internal.impl.util.B;

public final class k extends b0 {
    public static final j Factory;

    static {
        k.Factory = new j(null);
    }

    public k(m m0, k k0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, boolean z) {
        super(m0, k0, i.Companion.getEMPTY(), B.INVOKE, callableMemberDescriptor$Kind0, o0.NO_SOURCE);
        this.setOperator(true);
        this.setSuspend(z);
        this.setHasStableParameterNames(false);
    }

    public k(m m0, k k0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, boolean z, s s0) {
        this(m0, k0, callableMemberDescriptor$Kind0, z);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F
    public final F b(E e0) {
        A.checkNotNullParameter(e0, "configuration");
        F f0 = (k)super.b(e0);
        if(f0 == null) {
            return null;
        }
        List list0 = f0.getValueParameters();
        A.checkNotNullExpressionValue(list0, "substituted.valueParameters");
        if(!(list0 instanceof Collection) || !list0.isEmpty()) {
        alab1:
            for(Object object0: list0) {
                L l0 = ((j0)(((z0)object0))).getType();
                A.checkNotNullExpressionValue(l0, "it.type");
                if(h.extractParameterNameFromFunctionTypeArgument(l0) != null) {
                    List list1 = f0.getValueParameters();
                    A.checkNotNullExpressionValue(list1, "substituted.valueParameters");
                    ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list1, 10));
                    for(Object object1: list1) {
                        L l1 = ((j0)(((z0)object1))).getType();
                        A.checkNotNullExpressionValue(l1, "it.type");
                        arrayList0.add(h.extractParameterNameFromFunctionTypeArgument(l1));
                    }
                    int v = f0.getValueParameters().size() - arrayList0.size();
                    boolean z = true;
                    if(v == 0) {
                        List list2 = f0.getValueParameters();
                        A.checkNotNullExpressionValue(list2, "valueParameters");
                        Iterable iterable0 = s0.zip(arrayList0, list2);
                        if(iterable0 instanceof Collection && ((Collection)iterable0).isEmpty()) {
                            break;
                        }
                        Iterator iterator2 = iterable0.iterator();
                        while(true) {
                            if(!iterator2.hasNext()) {
                                break alab1;
                            }
                            Object object2 = iterator2.next();
                            if(!A.areEqual(((kotlin.reflect.jvm.internal.impl.name.i)((Pair)object2).component1()), ((r)(((z0)((Pair)object2).component2()))).getName())) {
                                break;
                            }
                        }
                    }
                    List list3 = f0.getValueParameters();
                    A.checkNotNullExpressionValue(list3, "valueParameters");
                    ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(list3, 10));
                    for(Object object3: list3) {
                        kotlin.reflect.jvm.internal.impl.name.i i0 = ((r)(((z0)object3))).getName();
                        A.checkNotNullExpressionValue(i0, "it.name");
                        int v1 = ((kotlin.reflect.jvm.internal.impl.descriptors.impl.i0)(((z0)object3))).getIndex();
                        int v2 = v1 - v;
                        if(v2 >= 0) {
                            kotlin.reflect.jvm.internal.impl.name.i i1 = (kotlin.reflect.jvm.internal.impl.name.i)arrayList0.get(v2);
                            if(i1 != null) {
                                i0 = i1;
                            }
                        }
                        arrayList1.add(((z0)object3).copy(f0, i0, v1));
                    }
                    E e1 = f0.c(O0.EMPTY);
                    if(!arrayList0.isEmpty()) {
                        for(Object object4: arrayList0) {
                            if(((kotlin.reflect.jvm.internal.impl.name.i)object4) != null) {
                                continue;
                            }
                            goto label_58;
                        }
                    }
                    z = false;
                label_58:
                    E e2 = e1.setHasSynthesizedParameterNames(z).setValueParameters(arrayList1).setOriginal(((b0)f0).getOriginal());
                    A.checkNotNullExpressionValue(e2, "newCopyBuilder(TypeSubst…   .setOriginal(original)");
                    f0 = f0.super.b(e2);
                    A.checkNotNull(f0);
                    return f0;
                }
                if(false) {
                    break;
                }
            }
        }
        return f0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.b0
    public final F createSubstitutedCopy(m m0, kotlin.reflect.jvm.internal.impl.descriptors.L l0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, kotlin.reflect.jvm.internal.impl.name.i i0, i i1, o0 o00) {
        A.checkNotNullParameter(m0, "newOwner");
        A.checkNotNullParameter(callableMemberDescriptor$Kind0, "kind");
        A.checkNotNullParameter(i1, "annotations");
        A.checkNotNullParameter(o00, "source");
        return new k(m0, ((k)l0), callableMemberDescriptor$Kind0, this.isSuspend());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.m0
    public boolean isExternal() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.m0
    public boolean isInline() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.m0
    public boolean isTailrec() {
        return false;
    }
}

