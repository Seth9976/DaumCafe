package androidx.compose.foundation.gestures;

import O7.d;
import U7.a;
import U7.p;
import androidx.compose.runtime.N1;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;

@d(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2", f = "AnchoredDraggable.kt", i = {}, l = {0x45A}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001A\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008A@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"I", "Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class AnchoredDraggableKt.restartable.2 extends SuspendLambda implements p {
    final p $block;
    final a $inputs;
    private Object L$0;
    int label;

    public AnchoredDraggableKt.restartable.2(a a0, p p0, kotlin.coroutines.d d0) {
        this.$inputs = a0;
        this.$block = p0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new AnchoredDraggableKt.restartable.2(this.$inputs, this.$block, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((AnchoredDraggableKt.restartable.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                V v0 = (V)this.L$0;
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                h h0 = N1.snapshotFlow(this.$inputs);
                AnchoredDraggableKt.restartable.2.1 anchoredDraggableKt$restartable$2$10 = new AnchoredDraggableKt.restartable.2.1(ref$ObjectRef0, v0, this.$block);
                this.label = 1;
                return h0.collect(anchoredDraggableKt$restartable$2$10, this) == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

