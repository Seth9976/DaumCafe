package androidx.compose.foundation.text.selection;

import O.i;
import O.j;
import O7.d;
import U7.p;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.input.pointer.n;
import androidx.compose.ui.input.pointer.y;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.internal.Ref.LongRef;
import kotlin.r;

@d(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1", f = "SelectionGestures.kt", i = {0}, l = {277}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull"}, s = {"L$0"})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "Landroidx/compose/foundation/text/selection/DownResolution;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)Landroidx/compose/foundation/text/selection/DownResolution;"}, k = 3, mv = {1, 8, 0})
final class SelectionGesturesKt.touchSelectionSubsequentPress.downResolution.1 extends RestrictedSuspendLambda implements p {
    final Ref.LongRef $overSlop;
    final long $pointerId;
    private Object L$0;
    int label;

    public SelectionGesturesKt.touchSelectionSubsequentPress.downResolution.1(long v, Ref.LongRef ref$LongRef0, kotlin.coroutines.d d0) {
        this.$pointerId = v;
        this.$overSlop = ref$LongRef0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new SelectionGesturesKt.touchSelectionSubsequentPress.downResolution.1(this.$pointerId, this.$overSlop, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(c c0, kotlin.coroutines.d d0) {
        return ((SelectionGesturesKt.touchSelectionSubsequentPress.downResolution.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((c)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        c c1;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                c c0 = (c)this.L$0;
                androidx.compose.foundation.text.selection.SelectionGesturesKt.touchSelectionSubsequentPress.downResolution.1.firstDragPastSlop.1 selectionGesturesKt$touchSelectionSubsequentPress$downResolution$1$firstDragPastSlop$10 = new p() {
                    final Ref.LongRef $overSlop;

                    {
                        this.$overSlop = ref$LongRef0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke-Uv8p0NA(((y)object0), ((i)object1).unbox-impl());
                        return L.INSTANCE;
                    }

                    public final void invoke-Uv8p0NA(y y0, long v) {
                        y0.consume();
                        this.$overSlop.element = v;
                    }
                };
                this.L$0 = c0;
                this.label = 1;
                Object object2 = DragGestureDetectorKt.awaitTouchSlopOrCancellation-jO51t88(c0, this.$pointerId, selectionGesturesKt$touchSelectionSubsequentPress$downResolution$1$firstDragPastSlop$10, this);
                if(object2 == object1) {
                    return object1;
                }
                c1 = c0;
                object0 = object2;
                break;
            }
            case 1: {
                c1 = (c)this.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(((y)object0) != null && j.isSpecified-k-4lQ0M(this.$overSlop.element)) {
            return DownResolution.Drag;
        }
        y y0 = (y)s0.first(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1).getCurrentEvent().getChanges());
        if(n.changedToUpIgnoreConsumed(y0)) {
            y0.consume();
            return DownResolution.Up;
        }
        return DownResolution.Cancel;
    }
}

