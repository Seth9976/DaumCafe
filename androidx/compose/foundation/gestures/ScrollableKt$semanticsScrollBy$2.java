package androidx.compose.foundation.gestures;

import O7.d;
import U7.p;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.ui.input.nestedscroll.e;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref.FloatRef;
import kotlin.r;

@d(c = "androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2", f = "Scrollable.kt", i = {}, l = {967}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/G;", "Lkotlin/L;", "<anonymous>", "(Landroidx/compose/foundation/gestures/G;)V"}, k = 3, mv = {1, 8, 0})
final class ScrollableKt.semanticsScrollBy.2 extends SuspendLambda implements p {
    final long $offset;
    final Ref.FloatRef $previousValue;
    final ScrollingLogic $this_semanticsScrollBy;
    private Object L$0;
    int label;

    public ScrollableKt.semanticsScrollBy.2(ScrollingLogic scrollingLogic0, long v, Ref.FloatRef ref$FloatRef0, kotlin.coroutines.d d0) {
        this.$this_semanticsScrollBy = scrollingLogic0;
        this.$offset = v;
        this.$previousValue = ref$FloatRef0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new ScrollableKt.semanticsScrollBy.2(this.$this_semanticsScrollBy, this.$offset, this.$previousValue, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(G g0, kotlin.coroutines.d d0) {
        return ((ScrollableKt.semanticsScrollBy.2)this.create(g0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((G)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                G g0 = (G)this.L$0;
                float f = this.$this_semanticsScrollBy.toFloat-k-4lQ0M(this.$offset);
                androidx.compose.foundation.gestures.ScrollableKt.semanticsScrollBy.2.1 scrollableKt$semanticsScrollBy$2$10 = new p(this.$this_semanticsScrollBy, g0) {
                    final G $$this$scroll;
                    final Ref.FloatRef $previousValue;
                    final ScrollingLogic $this_semanticsScrollBy;

                    {
                        this.$previousValue = ref$FloatRef0;
                        this.$this_semanticsScrollBy = scrollingLogic0;
                        this.$$this$scroll = g0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((Number)object0).floatValue(), ((Number)object1).floatValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(float f, float f1) {
                        float f2 = this.$this_semanticsScrollBy.reverseIfNeeded(f - this.$previousValue.element);
                        long v = this.$this_semanticsScrollBy.toOffset-tuRUvjQ(f2);
                        int v1 = e.Companion.getUserInput-WNlRxjI();
                        long v2 = ((U)this.$$this$scroll).scrollBy-OzD1aCk(v, v1);
                        float f3 = this.$this_semanticsScrollBy.toFloat-k-4lQ0M(v2);
                        float f4 = this.$this_semanticsScrollBy.reverseIfNeeded(f3);
                        this.$previousValue.element += f4;
                    }
                };
                this.label = 1;
                return SuspendAnimationKt.animate$default(0.0f, f, 0.0f, null, scrollableKt$semanticsScrollBy$2$10, this, 12, null) == object1 ? object1 : L.INSTANCE;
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

