package me.saket.telephoto.subsamplingimage;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;

public final class u implements h {
    public final h b;

    public u(h h0) {
        this.b = h0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, d d0) {
        SubSamplingImageStateKt.rememberSubSamplingImageState.5.1.invokeSuspend..inlined.filter.1.2 subSamplingImageStateKt$rememberSubSamplingImageState$5$1$invokeSuspend$$inlined$filter$1$20 = new SubSamplingImageStateKt.rememberSubSamplingImageState.5.1.invokeSuspend..inlined.filter.1.2(i0);
        Object object0 = this.b.collect(subSamplingImageStateKt$rememberSubSamplingImageState$5$1$invokeSuspend$$inlined$filter$1$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

