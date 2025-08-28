package androidx.compose.foundation.pager;

import O7.d;
import U7.p;
import Z7.B;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.animation.core.e;
import androidx.compose.foundation.gestures.J;
import androidx.compose.foundation.lazy.layout.j;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref.FloatRef;
import kotlin.r;

@d(c = "androidx.compose.foundation.pager.PagerStateKt$animateScrollToPage$2", f = "PagerState.kt", i = {}, l = {953}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/J;", "Lkotlin/L;", "<anonymous>", "(Landroidx/compose/foundation/gestures/J;)V"}, k = 3, mv = {1, 8, 0})
final class PagerStateKt.animateScrollToPage.2 extends SuspendLambda implements p {
    final e $animationSpec;
    final int $targetPage;
    final float $targetPageOffsetToSnappedPosition;
    final j $this_animateScrollToPage;
    final p $updateTargetPage;
    private Object L$0;
    int label;

    public PagerStateKt.animateScrollToPage.2(p p0, int v, j j0, float f, e e0, kotlin.coroutines.d d0) {
        this.$updateTargetPage = p0;
        this.$targetPage = v;
        this.$this_animateScrollToPage = j0;
        this.$targetPageOffsetToSnappedPosition = f;
        this.$animationSpec = e0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new PagerStateKt.animateScrollToPage.2(this.$updateTargetPage, this.$targetPage, this.$this_animateScrollToPage, this.$targetPageOffsetToSnappedPosition, this.$animationSpec, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(J j0, kotlin.coroutines.d d0) {
        return ((PagerStateKt.animateScrollToPage.2)this.create(j0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((J)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        int v6;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                J j0 = (J)this.L$0;
                this.$updateTargetPage.invoke(j0, O7.a.boxInt(this.$targetPage));
                int v = this.$this_animateScrollToPage.getFirstVisibleItemIndex();
                boolean z = this.$targetPage > v;
                int v1 = this.$this_animateScrollToPage.getLastVisibleItemIndex() - this.$this_animateScrollToPage.getFirstVisibleItemIndex() + 1;
                if(z) {
                    int v2 = this.$this_animateScrollToPage.getLastVisibleItemIndex();
                    if(this.$targetPage <= v2) {
                        goto label_12;
                    }
                    else {
                        goto label_15;
                    }
                }
                else {
                label_12:
                    if(!z) {
                        int v3 = this.$this_animateScrollToPage.getFirstVisibleItemIndex();
                        if(this.$targetPage < v3) {
                        label_15:
                            int v4 = this.$this_animateScrollToPage.getFirstVisibleItemIndex();
                            if(Math.abs(this.$targetPage - v4) >= 3) {
                                if(z) {
                                    int v5 = this.$this_animateScrollToPage.getFirstVisibleItemIndex();
                                    v6 = B.coerceAtLeast(this.$targetPage - v1, v5);
                                }
                                else {
                                    int v7 = this.$this_animateScrollToPage.getFirstVisibleItemIndex();
                                    v6 = B.coerceAtMost(this.$targetPage + v1, v7);
                                }
                                this.$this_animateScrollToPage.snapToItem(j0, v6, 0);
                            }
                        }
                    }
                }
                float f = this.$this_animateScrollToPage.calculateDistanceTo(this.$targetPage);
                androidx.compose.foundation.pager.PagerStateKt.animateScrollToPage.2.3 pagerStateKt$animateScrollToPage$2$30 = new p(j0) {
                    final J $$this$scroll;
                    final Ref.FloatRef $previousValue;

                    {
                        this.$previousValue = ref$FloatRef0;
                        this.$$this$scroll = j0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((Number)object0).floatValue(), ((Number)object1).floatValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(float f, float f1) {
                        float f2 = this.$$this$scroll.scrollBy(f - this.$previousValue.element);
                        this.$previousValue.element += f2;
                    }
                };
                this.label = 1;
                return SuspendAnimationKt.animate$default(0.0f, f + this.$targetPageOffsetToSnappedPosition, 0.0f, this.$animationSpec, pagerStateKt$animateScrollToPage$2$30, this, 4, null) == object1 ? object1 : L.INSTANCE;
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

