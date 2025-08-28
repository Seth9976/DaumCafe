package androidx.compose.foundation.gestures;

import O7.d;
import U7.p;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.ui.input.nestedscroll.e;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "androidx.compose.foundation.gestures.ScrollableNode$processMouseWheelEvent$2$1", f = "Scrollable.kt", i = {}, l = {549}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class ScrollableNode.processMouseWheelEvent.2.1 extends SuspendLambda implements p {
    final long $scrollAmount;
    int label;

    public ScrollableNode.processMouseWheelEvent.2.1(ScrollableNode scrollableNode0, long v, kotlin.coroutines.d d0) {
        ScrollableNode.this = scrollableNode0;
        this.$scrollAmount = v;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new ScrollableNode.processMouseWheelEvent.2.1(ScrollableNode.this, this.$scrollAmount, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((ScrollableNode.processMouseWheelEvent.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                androidx.compose.foundation.gestures.ScrollableNode.processMouseWheelEvent.2.1.1 scrollableNode$processMouseWheelEvent$2$1$10 = new p(null) {
                    final long $scrollAmount;
                    private Object L$0;
                    int label;

                    {
                        this.$scrollAmount = v;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new androidx.compose.foundation.gestures.ScrollableNode.processMouseWheelEvent.2.1.1(this.$scrollAmount, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(G g0, kotlin.coroutines.d d0) {
                        return ((androidx.compose.foundation.gestures.ScrollableNode.processMouseWheelEvent.2.1.1)this.create(g0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((G)object0), ((kotlin.coroutines.d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        G g0 = (G)this.L$0;
                        int v = e.Companion.getUserInput-WNlRxjI();
                        ((U)g0).scrollBy-OzD1aCk(this.$scrollAmount, v);
                        return L.INSTANCE;
                    }
                };
                this.label = 1;
                return ScrollableNode.access$getScrollingLogic$p(ScrollableNode.this).scroll(MutatePriority.UserInput, scrollableNode$processMouseWheelEvent$2$1$10, this) == object1 ? object1 : L.INSTANCE;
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

