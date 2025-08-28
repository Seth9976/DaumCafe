package me.saket.telephoto.zoomable.internal;

import U7.p;
import androidx.compose.foundation.MutatePriority;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;

public abstract class TransformableStateKt {
    public static final r TransformableState(U7.r r0) {
        A.checkNotNullParameter(r0, "onTransformation");
        return new DefaultTransformableState(r0);
    }

    public static final Object stopTransformation(r r0, MutatePriority mutatePriority0, d d0) {
        Object object0 = ((DefaultTransformableState)r0).transform(mutatePriority0, new p(null) {
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new me.saket.telephoto.zoomable.internal.TransformableStateKt.stopTransformation.2(d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((q)object0), ((d)object1));
            }

            public final Object invoke(q q0, d d0) {
                return ((me.saket.telephoto.zoomable.internal.TransformableStateKt.stopTransformation.2)this.create(q0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object stopTransformation$default(r r0, MutatePriority mutatePriority0, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            mutatePriority0 = MutatePriority.Default;
        }
        return TransformableStateKt.stopTransformation(r0, mutatePriority0, d0);
    }
}

