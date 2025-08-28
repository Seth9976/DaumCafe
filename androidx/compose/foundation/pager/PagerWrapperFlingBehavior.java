package androidx.compose.foundation.pager;

import U7.l;
import androidx.compose.foundation.gestures.E;
import androidx.compose.foundation.gestures.J;
import androidx.compose.foundation.gestures.V;
import androidx.compose.foundation.gestures.snapping.SnapFlingBehavior;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;

public final class PagerWrapperFlingBehavior implements E {
    public final V a;
    public final PagerState b;

    public PagerWrapperFlingBehavior(V v0, PagerState pagerState0) {
        super();
        this.a = v0;
        this.b = pagerState0;
    }

    public final V getOriginalFlingBehavior() {
        return this.a;
    }

    public final PagerState getPagerState() {
        return this.b;
    }

    @Override  // androidx.compose.foundation.gestures.E
    public Object performFling(J j0, float f, d d0) {
        androidx.compose.foundation.pager.PagerWrapperFlingBehavior.performFling.1 pagerWrapperFlingBehavior$performFling$10;
        if(d0 instanceof androidx.compose.foundation.pager.PagerWrapperFlingBehavior.performFling.1) {
            pagerWrapperFlingBehavior$performFling$10 = (androidx.compose.foundation.pager.PagerWrapperFlingBehavior.performFling.1)d0;
            int v = pagerWrapperFlingBehavior$performFling$10.label;
            if((v & 0x80000000) == 0) {
                pagerWrapperFlingBehavior$performFling$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        PagerWrapperFlingBehavior.this = pagerWrapperFlingBehavior0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return PagerWrapperFlingBehavior.this.performFling(null, 0.0f, this);
                    }
                };
            }
            else {
                pagerWrapperFlingBehavior$performFling$10.label = v ^ 0x80000000;
            }
        }
        else {
            pagerWrapperFlingBehavior$performFling$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    PagerWrapperFlingBehavior.this = pagerWrapperFlingBehavior0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return PagerWrapperFlingBehavior.this.performFling(null, 0.0f, this);
                }
            };
        }
        Object object0 = pagerWrapperFlingBehavior$performFling$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(pagerWrapperFlingBehavior$performFling$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                androidx.compose.foundation.pager.PagerWrapperFlingBehavior.performFling.2.1 pagerWrapperFlingBehavior$performFling$2$10 = new l(j0) {
                    final J $scope;

                    {
                        PagerWrapperFlingBehavior.this = pagerWrapperFlingBehavior0;
                        this.$scope = j0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Number)object0).floatValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(float f) {
                        int v = W7.d.roundToInt((PagerWrapperFlingBehavior.this.getPagerState().getPageSizeWithSpacing$foundation_release() == 0 ? 0.0f : f / ((float)PagerWrapperFlingBehavior.this.getPagerState().getPageSizeWithSpacing$foundation_release())));
                        int v1 = PagerWrapperFlingBehavior.this.getPagerState().getCurrentPage();
                        PagerWrapperFlingBehavior.this.getPagerState().updateTargetPage(this.$scope, v1 + v);
                    }
                };
                pagerWrapperFlingBehavior$performFling$10.label = 1;
                object0 = ((SnapFlingBehavior)this.a).performFling(j0, f, pagerWrapperFlingBehavior$performFling$2$10, pagerWrapperFlingBehavior$performFling$10);
                return object0 == object1 ? object1 : O7.a.boxFloat(((Number)object0).floatValue());
            }
            case 1: {
                r.throwOnFailure(object0);
                return O7.a.boxFloat(((Number)object0).floatValue());
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

