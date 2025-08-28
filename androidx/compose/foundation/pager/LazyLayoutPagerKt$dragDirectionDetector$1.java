package androidx.compose.foundation.pager;

import O.i;
import O7.d;
import U7.p;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.input.pointer.m;
import androidx.compose.ui.input.pointer.n;
import androidx.compose.ui.input.pointer.y;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;

@d(c = "androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1", f = "LazyLayoutPager.kt", i = {}, l = {284}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/H;", "Lkotlin/L;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/H;)V"}, k = 3, mv = {1, 8, 0})
final class LazyLayoutPagerKt.dragDirectionDetector.1 extends SuspendLambda implements p {
    final PagerState $state;
    private Object L$0;
    int label;

    public LazyLayoutPagerKt.dragDirectionDetector.1(PagerState pagerState0, kotlin.coroutines.d d0) {
        this.$state = pagerState0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new LazyLayoutPagerKt.dragDirectionDetector.1(this.$state, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(H h0, kotlin.coroutines.d d0) {
        return ((LazyLayoutPagerKt.dragDirectionDetector.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((H)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                androidx.compose.foundation.pager.LazyLayoutPagerKt.dragDirectionDetector.1.1 lazyLayoutPagerKt$dragDirectionDetector$1$10 = new p(this.$state, null) {
                    final H $$this$pointerInput;
                    final PagerState $state;
                    int label;

                    {
                        this.$$this$pointerInput = h0;
                        this.$state = pagerState0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        return new androidx.compose.foundation.pager.LazyLayoutPagerKt.dragDirectionDetector.1.1(this.$$this$pointerInput, this.$state, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                        return ((androidx.compose.foundation.pager.LazyLayoutPagerKt.dragDirectionDetector.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                androidx.compose.foundation.pager.LazyLayoutPagerKt.dragDirectionDetector.1.1.1 lazyLayoutPagerKt$dragDirectionDetector$1$1$10 = new p(null) {
                                    final PagerState $state;
                                    private Object L$0;
                                    Object L$1;
                                    Object L$2;
                                    int label;

                                    {
                                        this.$state = pagerState0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                        kotlin.coroutines.d d1 = new androidx.compose.foundation.pager.LazyLayoutPagerKt.dragDirectionDetector.1.1.1(this.$state, d0);
                                        d1.L$0 = object0;
                                        return d1;
                                    }

                                    public final Object invoke(c c0, kotlin.coroutines.d d0) {
                                        return ((androidx.compose.foundation.pager.LazyLayoutPagerKt.dragDirectionDetector.1.1.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((c)object0), ((kotlin.coroutines.d)object1));
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        c c2;
                                        y y1;
                                        c c1;
                                        y y0;
                                        c c0;
                                        Object object1 = a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                c0 = (c)this.L$0;
                                                this.L$0 = c0;
                                                this.label = 1;
                                                object0 = TapGestureDetectorKt.awaitFirstDown(c0, false, PointerEventPass.Initial, this);
                                                if(object0 == object1) {
                                                    return object1;
                                                }
                                                goto label_12;
                                            }
                                            case 1: {
                                                c0 = (c)this.L$0;
                                                r.throwOnFailure(object0);
                                            label_12:
                                                this.$state.setUpDownDifference-k-4lQ0M$foundation_release(i.Companion.getZero-F1C5BW0());
                                                y0 = (y)object0;
                                                c1 = c0;
                                                y1 = null;
                                                goto label_31;
                                            }
                                            case 2: {
                                                y1 = (y)this.L$2;
                                                y0 = (y)this.L$1;
                                                c2 = (c)this.L$0;
                                                r.throwOnFailure(object0);
                                                break;
                                            }
                                            default: {
                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                            }
                                        }
                                        while(true) {
                                            List list0 = ((m)object0).getChanges();
                                            int v = list0.size();
                                            int v1 = 0;
                                            while(true) {
                                                if(v1 < v) {
                                                    if(n.changedToUp(((y)list0.get(v1)))) {
                                                        ++v1;
                                                        continue;
                                                    }
                                                    else {
                                                        break;
                                                    }
                                                }
                                                y1 = (y)((m)object0).getChanges().get(0);
                                                break;
                                            }
                                            c1 = c2;
                                        label_31:
                                            if(y1 != null) {
                                                break;
                                            }
                                            this.L$0 = c1;
                                            this.L$1 = y0;
                                            this.L$2 = null;
                                            this.label = 2;
                                            Object object2 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1).awaitPointerEvent(PointerEventPass.Initial, this);
                                            if(object2 == object1) {
                                                return object1;
                                            }
                                            c2 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1;
                                            object0 = object2;
                                        }
                                        this.$state.setUpDownDifference-k-4lQ0M$foundation_release(i.minus-MK-Hz9U(y1.getPosition-F1C5BW0(), y0.getPosition-F1C5BW0()));
                                        return L.INSTANCE;
                                    }
                                };
                                this.label = 1;
                                return ForEachGestureKt.awaitEachGesture(this.$$this$pointerInput, lazyLayoutPagerKt$dragDirectionDetector$1$1$10, this) == object1 ? object1 : L.INSTANCE;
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
                return W.coroutineScope(lazyLayoutPagerKt$dragDirectionDetector$1$10, this) == object1 ? object1 : L.INSTANCE;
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

