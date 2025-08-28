package androidx.compose.material3;

import O7.d;
import U7.p;
import androidx.compose.foundation.lazy.LazyListState;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$1", f = "DatePicker.kt", i = {}, l = {1506}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class DatePickerKt.DatePickerContent.1.1 extends SuspendLambda implements p {
    final int $monthIndex;
    final LazyListState $monthsListState;
    int label;

    public DatePickerKt.DatePickerContent.1.1(LazyListState lazyListState0, int v, kotlin.coroutines.d d0) {
        this.$monthsListState = lazyListState0;
        this.$monthIndex = v;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new DatePickerKt.DatePickerContent.1.1(this.$monthsListState, this.$monthIndex, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((DatePickerKt.DatePickerContent.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(!this.$monthsListState.isScrollInProgress()) {
                    int v = this.$monthsListState.getFirstVisibleItemIndex();
                    int v1 = this.$monthIndex;
                    if(v != v1) {
                        this.label = 1;
                        if(LazyListState.scrollToItem$default(this.$monthsListState, v1, 0, this, 2, null) == object1) {
                            return object1;
                        }
                    }
                }
                return L.INSTANCE;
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

