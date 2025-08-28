package androidx.compose.material3;

import U7.a;
import U7.p;
import androidx.compose.foundation.lazy.LazyListState;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class DatePickerKt.DatePickerContent.2.2.1 extends Lambda implements a {
    final V $coroutineScope;
    final LazyListState $monthsListState;

    public DatePickerKt.DatePickerContent.2.2.1(V v0, LazyListState lazyListState0) {
        this.$coroutineScope = v0;
        this.$monthsListState = lazyListState0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        androidx.compose.material3.DatePickerKt.DatePickerContent.2.2.1.1 datePickerKt$DatePickerContent$2$2$1$10 = new p(null) {
            final LazyListState $monthsListState;
            int label;

            {
                this.$monthsListState = lazyListState0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.material3.DatePickerKt.DatePickerContent.2.2.1.1(this.$monthsListState, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.material3.DatePickerKt.DatePickerContent.2.2.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        try {
                            int v = this.$monthsListState.getFirstVisibleItemIndex();
                            this.label = 1;
                            if(LazyListState.animateScrollToItem$default(this.$monthsListState, v - 1, 0, this, 2, null) == object1) {
                                return object1;
                            }
                        }
                        catch(IllegalArgumentException unused_ex) {
                        }
                        return L.INSTANCE;
                    }
                    case 1: {
                        try {
                            r.throwOnFailure(object0);
                        }
                        catch(IllegalArgumentException unused_ex) {
                        }
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        };
        l.launch$default(this.$coroutineScope, null, null, datePickerKt$DatePickerContent$2$2$1$10, 3, null);
    }
}

