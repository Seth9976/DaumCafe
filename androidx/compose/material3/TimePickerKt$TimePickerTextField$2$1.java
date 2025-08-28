package androidx.compose.material3;

import O7.d;
import U7.p;
import androidx.compose.ui.focus.FocusRequester;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "androidx.compose.material3.TimePickerKt$TimePickerTextField$2$1", f = "TimePicker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class TimePickerKt.TimePickerTextField.2.1 extends SuspendLambda implements p {
    final FocusRequester $focusRequester;
    final int $selection;
    final L2 $state;
    int label;

    public TimePickerKt.TimePickerTextField.2.1(L2 l20, int v, FocusRequester focusRequester0, kotlin.coroutines.d d0) {
        this.$state = l20;
        this.$selection = v;
        this.$focusRequester = focusRequester0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new TimePickerKt.TimePickerTextField.2.1(this.$state, this.$selection, this.$focusRequester, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((TimePickerKt.TimePickerTextField.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(K2.equals-impl0(this.$state.getSelection-yecRtBI(), this.$selection)) {
            this.$focusRequester.requestFocus();
        }
        return L.INSTANCE;
    }
}

