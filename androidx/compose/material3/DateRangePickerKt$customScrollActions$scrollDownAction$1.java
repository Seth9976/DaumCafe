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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class DateRangePickerKt.customScrollActions.scrollDownAction.1 extends Lambda implements a {
    final V $coroutineScope;
    final LazyListState $state;

    public DateRangePickerKt.customScrollActions.scrollDownAction.1(LazyListState lazyListState0, V v0) {
        this.$state = lazyListState0;
        this.$coroutineScope = v0;
        super(0);
    }

    public final Boolean invoke() {
        if(!this.$state.getCanScrollForward()) {
            return false;
        }
        androidx.compose.material3.DateRangePickerKt.customScrollActions.scrollDownAction.1.1 dateRangePickerKt$customScrollActions$scrollDownAction$1$10 = new p(null) {
            final LazyListState $state;
            int label;

            {
                this.$state = lazyListState0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.material3.DateRangePickerKt.customScrollActions.scrollDownAction.1.1(this.$state, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.material3.DateRangePickerKt.customScrollActions.scrollDownAction.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        int v = this.$state.getFirstVisibleItemIndex();
                        this.label = 1;
                        return LazyListState.scrollToItem$default(this.$state, v + 1, 0, this, 2, null) == object1 ? object1 : L.INSTANCE;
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
        l.launch$default(this.$coroutineScope, null, null, dateRangePickerKt$customScrollActions$scrollDownAction$1$10, 3, null);
        return true;
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

