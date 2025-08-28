package me.saket.telephoto.zoomable.internal;

import O7.d;
import U7.p;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.input.pointer.y;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.r;

@d(c = "me.saket.telephoto.zoomable.internal.TappableAndQuickZoomableKt$awaitSecondDown$2", f = "tappableAndQuickZoomable.kt", i = {0, 0}, l = {210}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull", "minUptime"}, s = {"L$0", "J$0"})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "Landroidx/compose/ui/input/pointer/y;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)Landroidx/compose/ui/input/pointer/y;"}, k = 3, mv = {1, 9, 0})
final class TappableAndQuickZoomableKt.awaitSecondDown.2 extends RestrictedSuspendLambda implements p {
    final y $firstUp;
    long J$0;
    private Object L$0;
    int label;

    public TappableAndQuickZoomableKt.awaitSecondDown.2(y y0, kotlin.coroutines.d d0) {
        this.$firstUp = y0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new TappableAndQuickZoomableKt.awaitSecondDown.2(this.$firstUp, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(c c0, kotlin.coroutines.d d0) {
        return ((TappableAndQuickZoomableKt.awaitSecondDown.2)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((c)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        long v1;
        c c1;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                c c0 = (c)this.L$0;
                long v = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getViewConfiguration().getDoubleTapMinTimeMillis();
                c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                v1 = v + this.$firstUp.getUptimeMillis();
                goto label_14;
            }
            case 1: {
                v1 = this.J$0;
                c1 = (c)this.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        do {
            if(((y)object0).getUptimeMillis() >= v1) {
                return (y)object0;
            }
        label_14:
            this.L$0 = c1;
            this.J$0 = v1;
            this.label = 1;
            object0 = TapGestureDetectorKt.awaitFirstDown(c1, true, PointerEventPass.Main, this);
        }
        while(object0 != object1);
        return object1;
    }
}

