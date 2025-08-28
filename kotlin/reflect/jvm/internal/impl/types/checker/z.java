package kotlin.reflect.jvm.internal.impl.types.checker;

import U7.p;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.resolve.constants.r;
import kotlin.reflect.jvm.internal.impl.types.I;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.U0;
import kotlin.reflect.jvm.internal.impl.types.X;
import kotlin.reflect.jvm.internal.impl.types.m0;

public final class z {
    public static final z INSTANCE;

    static {
        z.INSTANCE = new z();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static ArrayList a(AbstractCollection abstractCollection0, p p0) {
        ArrayList arrayList0 = new ArrayList(abstractCollection0);
        Iterator iterator0 = arrayList0.iterator();
        A.checkNotNullExpressionValue(iterator0, "filteredTypes.iterator()");
    label_3:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            T t0 = (T)object0;
            if(!arrayList0.isEmpty()) {
                Iterator iterator1 = arrayList0.iterator();
                while(true) {
                    if(!iterator1.hasNext()) {
                        continue label_3;
                    }
                    Object object1 = iterator1.next();
                    T t1 = (T)object1;
                    if(t1 != t0) {
                        A.checkNotNullExpressionValue(t1, "lower");
                        A.checkNotNullExpressionValue(t0, "upper");
                        if(((Boolean)p0.invoke(t1, t0)).booleanValue()) {
                            break;
                        }
                    }
                }
                iterator0.remove();
            }
        }
        return arrayList0;
    }

    public static final boolean access$isStrictSupertype(z z0, L l0, L l1) {
        z0.getClass();
        q q0 = kotlin.reflect.jvm.internal.impl.types.checker.p.Companion.getDefault();
        return q0.isSubtypeOf(l0, l1) && !q0.isSubtypeOf(l1, l0);
    }

    public final T intersectTypes$descriptors(List list0) {
        A.checkNotNullParameter(list0, "types");
        list0.size();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            T t0 = (T)object0;
            if(t0.getConstructor() instanceof IntersectionTypeConstructor) {
                Collection collection0 = t0.getConstructor().getSupertypes();
                A.checkNotNullExpressionValue(collection0, "type.constructor.supertypes");
                ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(collection0, 10));
                for(Object object1: collection0) {
                    A.checkNotNullExpressionValue(((L)object1), "it");
                    T t1 = I.upperIfFlexible(((L)object1));
                    if(t0.isMarkedNullable()) {
                        t1 = t1.makeNullableAsSpecified(true);
                    }
                    arrayList1.add(t1);
                }
                arrayList0.addAll(arrayList1);
            }
            else {
                arrayList0.add(t0);
            }
        }
        TypeIntersector.ResultNullability typeIntersector$ResultNullability0 = TypeIntersector.ResultNullability.START;
        for(Object object2: arrayList0) {
            typeIntersector$ResultNullability0 = typeIntersector$ResultNullability0.combine(((U0)object2));
        }
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        for(Object object3: arrayList0) {
            T t2 = (T)object3;
            if(typeIntersector$ResultNullability0 == TypeIntersector.ResultNullability.NOT_NULL) {
                if(t2 instanceof m) {
                    t2 = X.withNotNullProjection(((m)t2));
                }
                t2 = X.makeSimpleTypeDefinitelyNotNullOrNotNull$default(t2, false, 1, null);
            }
            linkedHashSet0.add(t2);
        }
        ArrayList arrayList2 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object4: list0) {
            arrayList2.add(((T)object4).getAttributes());
        }
        Iterator iterator5 = arrayList2.iterator();
        if(!iterator5.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can\'t be reduced.");
        }
        Object object5;
        for(object5 = iterator5.next(); iterator5.hasNext(); object5 = ((m0)object5).intersect(((m0)object6))) {
            Object object6 = iterator5.next();
        }
        if(linkedHashSet0.size() == 1) {
            return ((T)s0.single(linkedHashSet0)).replaceAttributes(((m0)object5));
        }
        new TypeIntersector.intersectTypesWithoutIntersectionType.errorMessage.1(linkedHashSet0);
        ArrayList arrayList3 = z.a(linkedHashSet0, new TypeIntersector.intersectTypesWithoutIntersectionType.filteredEqualTypes.1(this));
        arrayList3.isEmpty();
        T t3 = r.Companion.findIntersectionType(arrayList3);
        if(t3 != null) {
            return t3.replaceAttributes(((m0)object5));
        }
        ArrayList arrayList4 = z.a(arrayList3, new TypeIntersector.intersectTypesWithoutIntersectionType.filteredSuperAndEqualTypes.1(kotlin.reflect.jvm.internal.impl.types.checker.p.Companion.getDefault()));
        arrayList4.isEmpty();
        return arrayList4.size() >= 2 ? new IntersectionTypeConstructor(linkedHashSet0).createType().replaceAttributes(((m0)object5)) : ((T)s0.single(arrayList4)).replaceAttributes(((m0)object5));
    }
}

