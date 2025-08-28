package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.b0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.G0;
import kotlin.reflect.jvm.internal.impl.types.J;
import kotlin.reflect.jvm.internal.impl.types.K0;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public abstract class e {
    public static final E0 a(E0 e00, v0 v00) {
        if(v00 != null && e00.getProjectionKind() != Variance.INVARIANT) {
            if(v00.getVariance() == e00.getProjectionKind()) {
                if(e00.isStarProjection()) {
                    A.checkNotNullExpressionValue(v.NO_LOCKS, "NO_LOCKS");
                    CapturedTypeConstructorKt.createCapturedIfNeeded.1 capturedTypeConstructorKt$createCapturedIfNeeded$10 = new CapturedTypeConstructorKt.createCapturedIfNeeded.1(e00);
                    return new G0(new LazyWrappedType(v.NO_LOCKS, capturedTypeConstructorKt$createCapturedIfNeeded$10));
                }
                return new G0(e00.getType());
            }
            return new G0(e.createCapturedType(e00));
        }
        return e00;
    }

    public static final E0 access$createCapturedIfNeeded(E0 e00, v0 v00) {
        return e.a(e00, v00);
    }

    public static final L createCapturedType(E0 e00) {
        A.checkNotNullParameter(e00, "typeProjection");
        return new a(e00, null, false, null, 14, null);
    }

    public static final boolean isCaptured(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        return l0.getConstructor() instanceof b;
    }

    public static final K0 wrapWithCapturingSubstitution(K0 k00, boolean z) {
        A.checkNotNullParameter(k00, "<this>");
        if(k00 instanceof J) {
            v0[] arr_v0 = ((J)k00).getParameters();
            Iterable iterable0 = b0.zip(((J)k00).getArguments(), ((J)k00).getParameters());
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(e.a(((E0)((Pair)object0).getFirst()), ((v0)((Pair)object0).getSecond())));
            }
            return new J(arr_v0, ((E0[])arrayList0.toArray(new E0[0])), z);
        }
        return new d(k00, z);
    }

    public static K0 wrapWithCapturingSubstitution$default(K0 k00, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = true;
        }
        return e.wrapWithCapturingSubstitution(k00, z);
    }
}

