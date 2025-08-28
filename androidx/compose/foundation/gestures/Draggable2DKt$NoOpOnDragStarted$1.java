package androidx.compose.foundation.gestures;

import O.i;
import O7.d;
import U7.q;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "androidx.compose.foundation.gestures.Draggable2DKt$NoOpOnDragStarted$1", f = "Draggable2D.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\u008A@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/V;", "LO/i;", "it", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;LO/i;)V"}, k = 3, mv = {1, 8, 0})
final class Draggable2DKt.NoOpOnDragStarted.1 extends SuspendLambda implements q {
    int label;

    public Draggable2DKt.NoOpOnDragStarted.1(kotlin.coroutines.d d0) {
        super(3, d0);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke-d-4ec7I(((V)object0), ((i)object1).unbox-impl(), ((kotlin.coroutines.d)object2));
    }

    public final Object invoke-d-4ec7I(V v0, long v1, kotlin.coroutines.d d0) {
        return new Draggable2DKt.NoOpOnDragStarted.1(d0).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        return L.INSTANCE;
    }
}

