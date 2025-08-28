package androidx.compose.foundation.gestures;

import O7.d;
import U7.p;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.ui.input.nestedscroll.e;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.V;

@d(c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2", f = "ContentInViewNode.kt", i = {}, l = {0xC4}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class ContentInViewNode.launchAnimation.2 extends SuspendLambda implements p {
    final UpdatableAnimationState $animationState;
    final g $bringIntoViewSpec;
    private Object L$0;
    int label;

    public ContentInViewNode.launchAnimation.2(l l0, UpdatableAnimationState updatableAnimationState0, g g0, kotlin.coroutines.d d0) {
        l.this = l0;
        this.$animationState = updatableAnimationState0;
        this.$bringIntoViewSpec = g0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new ContentInViewNode.launchAnimation.2(l.this, this.$animationState, this.$bringIntoViewSpec, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((ContentInViewNode.launchAnimation.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        CancellationException cancellationException0 = null;
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                N0 n00 = Q0.getJob(((V)this.L$0).getCoroutineContext());
                try {
                    try {
                        l.access$setAnimationRunning$p(l.this, true);
                        androidx.compose.foundation.gestures.ContentInViewNode.launchAnimation.2.1 contentInViewNode$launchAnimation$2$10 = new p(l.this, this.$bringIntoViewSpec, n00, null) {
                            final N0 $animationJob;
                            final UpdatableAnimationState $animationState;
                            final g $bringIntoViewSpec;
                            private Object L$0;
                            int label;

                            {
                                this.$animationState = updatableAnimationState0;
                                l.this = l0;
                                this.$bringIntoViewSpec = g0;
                                this.$animationJob = n00;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new androidx.compose.foundation.gestures.ContentInViewNode.launchAnimation.2.1(this.$animationState, l.this, this.$bringIntoViewSpec, this.$animationJob, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            public final Object invoke(G g0, kotlin.coroutines.d d0) {
                                return ((androidx.compose.foundation.gestures.ContentInViewNode.launchAnimation.2.1)this.create(g0, d0)).invokeSuspend(L.INSTANCE);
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
                                        float f = l.access$calculateScrollDelta(l.this, this.$bringIntoViewSpec);
                                        this.$animationState.setValue(f);
                                        androidx.compose.foundation.gestures.ContentInViewNode.launchAnimation.2.1.1 contentInViewNode$launchAnimation$2$1$10 = new U7.l(this.$animationState, this.$animationJob, g0) {
                                            final G $$this$scroll;
                                            final N0 $animationJob;
                                            final UpdatableAnimationState $animationState;

                                            {
                                                l.this = l0;
                                                this.$animationState = updatableAnimationState0;
                                                this.$animationJob = n00;
                                                this.$$this$scroll = g0;
                                                super(1);
                                            }

                                            @Override  // U7.l
                                            public Object invoke(Object object0) {
                                                this.invoke(((Number)object0).floatValue());
                                                return L.INSTANCE;
                                            }

                                            public final void invoke(float f) {
                                                float f1 = l.access$getReverseDirection$p(l.this) ? 1.0f : -1.0f;
                                                ScrollingLogic scrollingLogic0 = l.access$getScrollingLogic$p(l.this);
                                                long v = scrollingLogic0.reverseIfNeeded-MK-Hz9U(scrollingLogic0.toOffset-tuRUvjQ(f1 * f));
                                                int v1 = e.Companion.getUserInput-WNlRxjI();
                                                float f2 = scrollingLogic0.toFloat-k-4lQ0M(scrollingLogic0.reverseIfNeeded-MK-Hz9U(((U)this.$$this$scroll).scrollBy-OzD1aCk(v, v1))) * f1;
                                                if(Math.abs(f2) < Math.abs(f)) {
                                                    Q0.cancel$default(this.$animationJob, "Scroll animation cancelled because scroll was not consumed (" + f2 + " < " + f + ')', null, 2, null);
                                                }
                                            }
                                        };
                                        androidx.compose.foundation.gestures.ContentInViewNode.launchAnimation.2.1.2 contentInViewNode$launchAnimation$2$1$20 = new U7.a(this.$animationState, this.$bringIntoViewSpec) {
                                            final UpdatableAnimationState $animationState;
                                            final g $bringIntoViewSpec;

                                            {
                                                l.this = l0;
                                                this.$animationState = updatableAnimationState0;
                                                this.$bringIntoViewSpec = g0;
                                                super(0);
                                            }

                                            @Override  // U7.a
                                            public Object invoke() {
                                                this.invoke();
                                                return L.INSTANCE;
                                            }

                                            public final void invoke() {
                                                BringIntoViewRequestPriorityQueue bringIntoViewRequestPriorityQueue0 = l.access$getBringIntoViewRequests$p(l.this);
                                                l l0 = l.this;
                                                while(bringIntoViewRequestPriorityQueue0.a.isNotEmpty()) {
                                                    O.l l1 = (O.l)((j)bringIntoViewRequestPriorityQueue0.a.last()).getCurrentBounds().invoke();
                                                    if(!(l1 == null ? true : l0.c(l0.w, l1))) {
                                                        break;
                                                    }
                                                    ((j)bringIntoViewRequestPriorityQueue0.a.removeAt(bringIntoViewRequestPriorityQueue0.a.getSize() - 1)).getContinuation().resumeWith(L.INSTANCE);
                                                }
                                                if(l.access$getTrackingFocusedChild$p(l.this)) {
                                                    O.l l2 = l.access$getFocusedChildBounds(l.this);
                                                    if(l2 != null && l.this.c(l.this.w, l2)) {
                                                        l.access$setTrackingFocusedChild$p(l.this, false);
                                                    }
                                                }
                                                float f = l.access$calculateScrollDelta(l.this, this.$bringIntoViewSpec);
                                                this.$animationState.setValue(f);
                                            }
                                        };
                                        this.label = 1;
                                        return this.$animationState.animateToZero(contentInViewNode$launchAnimation$2$1$10, contentInViewNode$launchAnimation$2$1$20, this) == object1 ? object1 : L.INSTANCE;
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
                        };
                        this.label = 1;
                        if(l.access$getScrollingLogic$p(l.this).scroll(MutatePriority.Default, contentInViewNode$launchAnimation$2$10, this) == object1) {
                            return object1;
                        label_11:
                            r.throwOnFailure(object0);
                        }
                        l.access$getBringIntoViewRequests$p(l.this).resumeAndRemoveAll();
                        goto label_22;
                    }
                    catch(CancellationException cancellationException1) {
                        cancellationException0 = cancellationException1;
                        throw cancellationException0;
                    }
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            case 1: {
                goto label_11;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        l.access$setAnimationRunning$p(l.this, false);
        l.access$getBringIntoViewRequests$p(l.this).cancelAndRemoveAll(cancellationException0);
        l.access$setTrackingFocusedChild$p(l.this, false);
        throw throwable0;
    label_22:
        l.access$setAnimationRunning$p(l.this, false);
        l.access$getBringIntoViewRequests$p(l.this).cancelAndRemoveAll(null);
        l.access$setTrackingFocusedChild$p(l.this, false);
        return L.INSTANCE;
    }
}

