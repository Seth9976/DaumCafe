package androidx.compose.foundation.text.selection;

import O.i;
import O7.d;
import U7.p;
import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;

@d(c = "androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1", f = "SelectionMagnifier.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class SelectionMagnifierKt.rememberAnimatedMagnifierPosition.1.1 extends SuspendLambda implements p {
    final Animatable $animatable;
    final a2 $targetValue$delegate;
    private Object L$0;
    int label;

    public SelectionMagnifierKt.rememberAnimatedMagnifierPosition.1.1(a2 a20, Animatable animatable0, kotlin.coroutines.d d0) {
        this.$targetValue$delegate = a20;
        this.$animatable = animatable0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new SelectionMagnifierKt.rememberAnimatedMagnifierPosition.1.1(this.$targetValue$delegate, this.$animatable, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((SelectionMagnifierKt.rememberAnimatedMagnifierPosition.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                V v0 = (V)this.L$0;
                h h0 = N1.snapshotFlow(new U7.a() {
                    final a2 $targetValue$delegate;

                    {
                        this.$targetValue$delegate = a20;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return i.box-impl(this.invoke-F1C5BW0());
                    }

                    public final long invoke-F1C5BW0() {
                        return SelectionMagnifierKt.access$rememberAnimatedMagnifierPosition$lambda$1(this.$targetValue$delegate);
                    }
                });
                SelectionMagnifierKt.rememberAnimatedMagnifierPosition.1.1.2 selectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1$20 = new SelectionMagnifierKt.rememberAnimatedMagnifierPosition.1.1.2(this.$animatable, v0);
                this.label = 1;
                return h0.collect(selectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1$20, this) == object1 ? object1 : L.INSTANCE;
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

