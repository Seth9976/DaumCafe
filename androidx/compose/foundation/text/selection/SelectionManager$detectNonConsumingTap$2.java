package androidx.compose.foundation.text.selection;

import O.i;
import O7.d;
import U7.l;
import U7.p;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.input.pointer.y;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.r;

@d(c = "androidx.compose.foundation.text.selection.SelectionManager$detectNonConsumingTap$2", f = "SelectionManager.kt", i = {}, l = {739}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "Lkotlin/L;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {1, 8, 0})
final class SelectionManager.detectNonConsumingTap.2 extends RestrictedSuspendLambda implements p {
    final l $onTap;
    private Object L$0;
    int label;

    public SelectionManager.detectNonConsumingTap.2(l l0, kotlin.coroutines.d d0) {
        this.$onTap = l0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new SelectionManager.detectNonConsumingTap.2(this.$onTap, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(c c0, kotlin.coroutines.d d0) {
        return ((SelectionManager.detectNonConsumingTap.2)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((c)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                this.label = 1;
                object0 = TapGestureDetectorKt.waitForUpOrCancellation$default(((c)this.L$0), null, this, 1, null);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(((y)object0) != null) {
            i i0 = i.box-impl(((y)object0).getPosition-F1C5BW0());
            this.$onTap.invoke(i0);
        }
        return L.INSTANCE;
    }
}

