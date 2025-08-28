package net.daum.android.cafe.activity;

import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class CafeEventFeature.observeEvents..inlined.filterIsInstance.1 implements h {
    public final h b;

    public CafeEventFeature.observeEvents..inlined.filterIsInstance.1(h h0) {
        this.b = h0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        A.needClassReification();
        CafeEventFeature.observeEvents..inlined.filterIsInstance.1.2 cafeEventFeature$observeEvents$$inlined$filterIsInstance$1$20 = new CafeEventFeature.observeEvents..inlined.filterIsInstance.1.2(i0);
        Object object0 = this.b.collect(cafeEventFeature$observeEvents$$inlined$filterIsInstance$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0xB0)
        public final class net.daum.android.cafe.activity.CafeEventFeature.observeEvents..inlined.filterIsInstance.1.1 extends ContinuationImpl {
            int label;
            Object result;

            public net.daum.android.cafe.activity.CafeEventFeature.observeEvents..inlined.filterIsInstance.1.1(CafeEventFeature.observeEvents..inlined.filterIsInstance.1 cafeEventFeature$observeEvents$$inlined$filterIsInstance$10, d d0) {
                CafeEventFeature.observeEvents..inlined.filterIsInstance.1.this = cafeEventFeature$observeEvents$$inlined$filterIsInstance$10;
                super(d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                this.result = object0;
                this.label |= 0x80000000;
                return CafeEventFeature.observeEvents..inlined.filterIsInstance.1.this.collect(null, this);
            }
        }

    }

    public Object collect$$forInline(i i0, d d0) {
        new net.daum.android.cafe.activity.CafeEventFeature.observeEvents..inlined.filterIsInstance.1.1(this, d0);
        A.needClassReification();
        CafeEventFeature.observeEvents..inlined.filterIsInstance.1.2 cafeEventFeature$observeEvents$$inlined$filterIsInstance$1$20 = new CafeEventFeature.observeEvents..inlined.filterIsInstance.1.2(i0);
        this.b.collect(cafeEventFeature$observeEvents$$inlined$filterIsInstance$1$20, d0);
        return L.INSTANCE;
    }
}

