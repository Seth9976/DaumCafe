package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.A;
import x8.e;
import x8.g;
import x8.i;
import x8.k;
import x8.o;

public final class d {
    public static final d INSTANCE;

    static {
        d.INSTANCE = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static boolean a(o o0, i i0, i i1) {
        if(o0.argumentsCount(i0) == o0.argumentsCount(i1) && o0.isMarkedNullable(i0) == o0.isMarkedNullable(i1) && ((o0.asDefinitelyNotNullType(i0) == null ? 1 : 0) == (o0.asDefinitelyNotNullType(i1) == null ? 1 : 0) && o0.areEqualTypeConstructors(o0.typeConstructor(i0), o0.typeConstructor(i1)))) {
            if(o0.identicalArguments(i0, i1)) {
                return true;
            }
            int v = o0.argumentsCount(i0);
            for(int v1 = 0; v1 < v; ++v1) {
                k k0 = o0.getArgument(i0, v1);
                k k1 = o0.getArgument(i1, v1);
                if(o0.isStarProjection(k0) != o0.isStarProjection(k1)) {
                    return false;
                }
                if(!o0.isStarProjection(k0)) {
                    if(o0.getVariance(k0) != o0.getVariance(k1)) {
                        return false;
                    }
                    if(!d.b(o0, o0.getType(k0), o0.getType(k1))) {
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean b(o o0, g g0, g g1) {
        if(g0 == g1) {
            return true;
        }
        i i0 = o0.asSimpleType(g0);
        i i1 = o0.asSimpleType(g1);
        if(i0 != null && i1 != null) {
            return d.a(o0, i0, i1);
        }
        e e0 = o0.asFlexibleType(g0);
        e e1 = o0.asFlexibleType(g1);
        return e0 != null && e1 != null && (d.a(o0, o0.lowerBound(e0), o0.lowerBound(e1)) && d.a(o0, o0.upperBound(e0), o0.upperBound(e1)));
    }

    public final boolean strictEqualTypes(o o0, g g0, g g1) {
        A.checkNotNullParameter(o0, "context");
        A.checkNotNullParameter(g0, "a");
        A.checkNotNullParameter(g1, "b");
        return d.b(o0, g0, g1);
    }
}

