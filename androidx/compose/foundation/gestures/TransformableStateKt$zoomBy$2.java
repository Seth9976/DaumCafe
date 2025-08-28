package androidx.compose.foundation.gestures;

import O.i;
import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "androidx.compose.foundation.gestures.TransformableStateKt$zoomBy$2", f = "TransformableState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/c0;", "Lkotlin/L;", "<anonymous>", "(Landroidx/compose/foundation/gestures/c0;)V"}, k = 3, mv = {1, 8, 0})
final class TransformableStateKt.zoomBy.2 extends SuspendLambda implements p {
    final float $zoomFactor;
    private Object L$0;
    int label;

    public TransformableStateKt.zoomBy.2(float f, kotlin.coroutines.d d0) {
        this.$zoomFactor = f;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new TransformableStateKt.zoomBy.2(this.$zoomFactor, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(c0 c00, kotlin.coroutines.d d0) {
        return ((TransformableStateKt.zoomBy.2)this.create(c00, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((c0)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        ((androidx.compose.foundation.gestures.p)(((c0)this.L$0))).transformBy-d-4ec7I(this.$zoomFactor, i.Companion.getZero-F1C5BW0(), 0.0f);
        return L.INSTANCE;
    }
}

