package kotlin.reflect.full;

import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.reflect.A;
import kotlin.reflect.E;
import kotlin.reflect.KVariance;
import kotlin.reflect.f;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.types.G0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.m0;
import kotlin.reflect.jvm.internal.impl.types.x0;
import kotlin.reflect.jvm.internal.u;

public abstract class e {
    public static final A createType(f f0, List list0, boolean z, List list1) {
        StarProjectionImpl starProjectionImpl0;
        kotlin.jvm.internal.A.checkNotNullParameter(f0, "<this>");
        kotlin.jvm.internal.A.checkNotNullParameter(list0, "arguments");
        kotlin.jvm.internal.A.checkNotNullParameter(list1, "annotations");
        u u0 = f0 instanceof u ? ((u)f0) : null;
        if(u0 != null) {
            h h0 = u0.getDescriptor();
            if(h0 != null) {
                x0 x00 = h0.getTypeConstructor();
                kotlin.jvm.internal.A.checkNotNullExpressionValue(x00, "descriptor.typeConstructor");
                List list2 = x00.getParameters();
                kotlin.jvm.internal.A.checkNotNullExpressionValue(list2, "typeConstructor.parameters");
                if(list2.size() != list0.size()) {
                    throw new IllegalArgumentException("Class declares " + list2.size() + " type parameters, but " + list0.size() + " were provided.");
                }
                m0 m00 = list1.isEmpty() ? m0.Companion.getEmpty() : m0.Companion.getEmpty();
                List list3 = x00.getParameters();
                kotlin.jvm.internal.A.checkNotNullExpressionValue(list3, "typeConstructor.parameters");
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                int v = 0;
                for(Object object0: list0) {
                    if(v < 0) {
                        h0.throwIndexOverflow();
                    }
                    KTypeImpl kTypeImpl0 = (KTypeImpl)((E)object0).getType();
                    L l0 = kTypeImpl0 == null ? null : kTypeImpl0.getType();
                    KVariance kVariance0 = ((E)object0).getVariance();
                    int v1 = kVariance0 == null ? -1 : d.$EnumSwitchMapping$0[kVariance0.ordinal()];
                    if(v1 == -1) {
                        Object object1 = list3.get(v);
                        kotlin.jvm.internal.A.checkNotNullExpressionValue(object1, "parameters[index]");
                        starProjectionImpl0 = new StarProjectionImpl(((v0)object1));
                    }
                    else {
                        switch(v1) {
                            case 1: {
                                kotlin.jvm.internal.A.checkNotNull(l0);
                                starProjectionImpl0 = new G0(Variance.INVARIANT, l0);
                                break;
                            }
                            case 2: {
                                kotlin.jvm.internal.A.checkNotNull(l0);
                                starProjectionImpl0 = new G0(Variance.IN_VARIANCE, l0);
                                break;
                            }
                            default: {
                                if(v1 != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                kotlin.jvm.internal.A.checkNotNull(l0);
                                starProjectionImpl0 = new G0(Variance.OUT_VARIANCE, l0);
                                break;
                            }
                        }
                    }
                    arrayList0.add(starProjectionImpl0);
                    ++v;
                }
                return new KTypeImpl(KotlinTypeFactory.simpleType$default(m00, x00, arrayList0, z, null, 16, null), null, 2, null);
            }
        }
        throw new KotlinReflectionInternalError("Cannot create type for an unsupported classifier: " + f0 + " (" + f0.getClass() + ')');
    }

    public static A createType$default(f f0, List list0, boolean z, List list1, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = h0.emptyList();
        }
        if((v & 2) != 0) {
            z = false;
        }
        if((v & 4) != 0) {
            list1 = h0.emptyList();
        }
        return e.createType(f0, list0, z, list1);
    }

    public static final A getStarProjectedType(f f0) {
        kotlin.jvm.internal.A.checkNotNullParameter(f0, "<this>");
        u u0 = f0 instanceof u ? ((u)f0) : null;
        if(u0 != null) {
            h h0 = u0.getDescriptor();
            if(h0 != null) {
                List list0 = h0.getTypeConstructor().getParameters();
                kotlin.jvm.internal.A.checkNotNullExpressionValue(list0, "descriptor.typeConstructor.parameters");
                if(list0.isEmpty()) {
                    return e.createType$default(f0, null, false, null, 7, null);
                }
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                for(Object object0: list0) {
                    v0 v00 = (v0)object0;
                    arrayList0.add(E.Companion.getSTAR());
                }
                return e.createType$default(f0, arrayList0, false, null, 6, null);
            }
        }
        return e.createType$default(f0, null, false, null, 7, null);
    }

    public static void getStarProjectedType$annotations(f f0) {
    }
}

