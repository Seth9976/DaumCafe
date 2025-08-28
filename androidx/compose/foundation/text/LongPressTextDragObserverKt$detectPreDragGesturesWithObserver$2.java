package androidx.compose.foundation.text;

import O7.d;
import U7.p;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.input.pointer.m;
import androidx.compose.ui.input.pointer.x;
import androidx.compose.ui.input.pointer.y;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.r;

@d(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2", f = "LongPressTextDragObserver.kt", i = {0, 1, 1}, l = {99, 103}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down"}, s = {"L$0", "L$0", "L$1"})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "Lkotlin/L;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {1, 8, 0})
final class LongPressTextDragObserverKt.detectPreDragGesturesWithObserver.2 extends RestrictedSuspendLambda implements p {
    final P $observer;
    private Object L$0;
    Object L$1;
    int label;

    public LongPressTextDragObserverKt.detectPreDragGesturesWithObserver.2(P p0, kotlin.coroutines.d d0) {
        this.$observer = p0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new LongPressTextDragObserverKt.detectPreDragGesturesWithObserver.2(this.$observer, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(c c0, kotlin.coroutines.d d0) {
        return ((LongPressTextDragObserverKt.detectPreDragGesturesWithObserver.2)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((c)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        y y0;
        c c1;
        c c0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                c0 = (c)this.L$0;
                this.L$0 = c0;
                this.label = 1;
                object0 = TapGestureDetectorKt.awaitFirstDown$default(c0, false, null, this, 2, null);
                if(object0 == object1) {
                    return object1;
                }
                this.$observer.onDown-k-4lQ0M(((y)object0).getPosition-F1C5BW0());
                c1 = c0;
                y0 = (y)object0;
                goto label_27;
            }
            case 1: {
                c0 = (c)this.L$0;
                r.throwOnFailure(object0);
                this.$observer.onDown-k-4lQ0M(((y)object0).getPosition-F1C5BW0());
                c1 = c0;
                y0 = (y)object0;
                goto label_27;
            }
            case 2: {
                y0 = (y)this.L$1;
                c1 = (c)this.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    alab1:
        while(true) {
            List list0 = ((m)object0).getChanges();
            int v = list0.size();
            int v1 = 0;
            while(true) {
                if(v1 >= v) {
                    break alab1;
                }
                y y1 = (y)list0.get(v1);
                if(!x.equals-impl0(y1.getId-J3iCeTQ(), y0.getId-J3iCeTQ()) || !y1.getPressed()) {
                    ++v1;
                    continue;
                }
            label_27:
                this.L$0 = c1;
                this.L$1 = y0;
                this.label = 2;
                object0 = c.awaitPointerEvent$default(c1, null, this, 1, null);
                if(object0 != object1) {
                    break;
                }
                return object1;
            }
        }
        this.$observer.onUp();
        return L.INSTANCE;
    }
}

