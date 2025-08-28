package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.types.A0;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.O0;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.U0;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.x0;

public abstract class n {
    public static final T captureFromArguments(T t0, CaptureStatus captureStatus0) {
        A.checkNotNullParameter(t0, "type");
        A.checkNotNullParameter(captureStatus0, "status");
        if(t0.getArguments().size() == t0.getConstructor().getParameters().size()) {
            List list0 = t0.getArguments();
            if(!(list0 instanceof Collection) || !list0.isEmpty()) {
                for(Object object0: list0) {
                    if(((E0)object0).getProjectionKind() != Variance.INVARIANT) {
                        List list1 = t0.getConstructor().getParameters();
                        A.checkNotNullExpressionValue(list1, "type.constructor.parameters");
                        Iterable iterable0 = s0.zip(list0, list1);
                        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                        for(Object object1: iterable0) {
                            E0 e00 = (E0)((Pair)object1).component1();
                            v0 v00 = (v0)((Pair)object1).component2();
                            if(e00.getProjectionKind() != Variance.INVARIANT) {
                                U0 u00 = e00.isStarProjection() || e00.getProjectionKind() != Variance.IN_VARIANCE ? null : e00.getType().unwrap();
                                A.checkNotNullExpressionValue(v00, "parameter");
                                e00 = TypeUtilsKt.asTypeProjection(new m(captureStatus0, u00, e00, v00));
                            }
                            arrayList0.add(e00);
                        }
                        x0 x00 = t0.getConstructor();
                        O0 o00 = A0.Companion.create(x00, arrayList0).buildSubstitutor();
                        int v = list0.size();
                        for(int v1 = 0; v1 < v; ++v1) {
                            E0 e01 = (E0)list0.get(v1);
                            E0 e02 = (E0)arrayList0.get(v1);
                            if(e01.getProjectionKind() != Variance.INVARIANT) {
                                List list2 = ((v0)t0.getConstructor().getParameters().get(v1)).getUpperBounds();
                                A.checkNotNullExpressionValue(list2, "type.constructor.parameters[index].upperBounds");
                                ArrayList arrayList1 = new ArrayList();
                                for(Object object2: list2) {
                                    U0 u01 = o00.safeSubstitute(((L)object2), Variance.INVARIANT).unwrap();
                                    arrayList1.add(i.INSTANCE.prepareType(u01));
                                }
                                if(!e01.isStarProjection() && e01.getProjectionKind() == Variance.OUT_VARIANCE) {
                                    U0 u02 = e01.getType().unwrap();
                                    arrayList1.add(i.INSTANCE.prepareType(u02));
                                }
                                L l0 = e02.getType();
                                A.checkNotNull(l0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType");
                                ((m)l0).getConstructor().initializeSupertypes(arrayList1);
                            }
                        }
                        return arrayList0 == null ? null : KotlinTypeFactory.simpleType$default(t0.getAttributes(), t0.getConstructor(), arrayList0, t0.isMarkedNullable(), null, 16, null);
                    }
                    if(false) {
                        break;
                    }
                }
            }
        }
        return null;
    }
}

