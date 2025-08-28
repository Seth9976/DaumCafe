package com.airbnb.lottie.compose;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "frameNanos", "", "invoke", "(J)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
final class LottieAnimatableImpl.doFrame.3 extends Lambda implements l {
    final int $iterations;

    public LottieAnimatableImpl.doFrame.3(LottieAnimatableImpl lottieAnimatableImpl0, int v) {
        LottieAnimatableImpl.this = lottieAnimatableImpl0;
        this.$iterations = v;
        super(1);
    }

    public final Boolean invoke(long v) {
        return Boolean.valueOf(LottieAnimatableImpl.access$onFrame(LottieAnimatableImpl.this, this.$iterations, v));
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((Number)object0).longValue());
    }
}

