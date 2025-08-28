package androidx.compose.material3;

import O7.d;
import U7.l;
import U7.p;
import Z7.q;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.internal.n;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$2$1", f = "DateRangePicker.kt", i = {}, l = {855}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class DateRangePickerKt.VerticalMonthsList.2.1 extends SuspendLambda implements p {
    final n $calendarModel;
    final LazyListState $lazyListState;
    final l $onDisplayedMonthChange;
    final q $yearRange;
    int label;

    public DateRangePickerKt.VerticalMonthsList.2.1(LazyListState lazyListState0, l l0, n n0, q q0, kotlin.coroutines.d d0) {
        this.$lazyListState = lazyListState0;
        this.$onDisplayedMonthChange = l0;
        this.$calendarModel = n0;
        this.$yearRange = q0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new DateRangePickerKt.VerticalMonthsList.2.1(this.$lazyListState, this.$onDisplayedMonthChange, this.$calendarModel, this.$yearRange, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((DateRangePickerKt.VerticalMonthsList.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                this.label = 1;
                return DatePickerKt.updateDisplayedMonth(this.$lazyListState, this.$onDisplayedMonthChange, this.$calendarModel, this.$yearRange, this) == object1 ? object1 : L.INSTANCE;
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

