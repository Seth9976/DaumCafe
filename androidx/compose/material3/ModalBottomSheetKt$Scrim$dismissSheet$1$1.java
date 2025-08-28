package androidx.compose.material3;

import O.i;
import O7.d;
import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.H;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "androidx.compose.material3.ModalBottomSheetKt$Scrim$dismissSheet$1$1", f = "ModalBottomSheet.kt", i = {}, l = {0x19F}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/H;", "Lkotlin/L;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/H;)V"}, k = 3, mv = {1, 8, 0})
final class ModalBottomSheetKt.Scrim.dismissSheet.1.1 extends SuspendLambda implements p {
    final a $onDismissRequest;
    private Object L$0;
    int label;

    public ModalBottomSheetKt.Scrim.dismissSheet.1.1(a a0, kotlin.coroutines.d d0) {
        this.$onDismissRequest = a0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new ModalBottomSheetKt.Scrim.dismissSheet.1.1(this.$onDismissRequest, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(H h0, kotlin.coroutines.d d0) {
        return ((ModalBottomSheetKt.Scrim.dismissSheet.1.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((H)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                H h0 = (H)this.L$0;
                androidx.compose.material3.ModalBottomSheetKt.Scrim.dismissSheet.1.1.1 modalBottomSheetKt$Scrim$dismissSheet$1$1$10 = new l() {
                    final a $onDismissRequest;

                    {
                        this.$onDismissRequest = a0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                        return L.INSTANCE;
                    }

                    public final void invoke-k-4lQ0M(long v) {
                        this.$onDismissRequest.invoke();
                    }
                };
                this.label = 1;
                return TapGestureDetectorKt.detectTapGestures$default(h0, null, null, null, modalBottomSheetKt$Scrim$dismissSheet$1$1$10, this, 7, null) == object1 ? object1 : L.INSTANCE;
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

