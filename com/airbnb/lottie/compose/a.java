package com.airbnb.lottie.compose;

import com.airbnb.lottie.j;
import kotlin.coroutines.d;

public abstract class a {
    public static Object animate$default(b b0, j j0, int v, int v1, boolean z, float f, i i0, float f1, boolean z1, LottieCancellationBehavior lottieCancellationBehavior0, boolean z2, boolean z3, d d0, int v2, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animate");
        }
        int v3 = (v2 & 2) == 0 ? v : ((LottieAnimatableImpl)b0).getIteration();
        int v4 = (v2 & 4) == 0 ? v1 : ((LottieAnimatableImpl)b0).getIterations();
        boolean z4 = (v2 & 8) == 0 ? z : ((LottieAnimatableImpl)b0).getReverseOnRepeat();
        float f2 = (v2 & 16) == 0 ? f : ((LottieAnimatableImpl)b0).getSpeed();
        i i1 = (v2 & 0x20) == 0 ? i0 : ((LottieAnimatableImpl)b0).getClipSpec();
        float f3 = (v2 & 0x40) == 0 ? f1 : e.access$defaultProgress(j0, i1, f2);
        boolean z5 = (v2 & 0x80) == 0 ? z1 : false;
        LottieCancellationBehavior lottieCancellationBehavior1 = (v2 & 0x100) == 0 ? lottieCancellationBehavior0 : LottieCancellationBehavior.Immediately;
        boolean z6 = (v2 & 0x200) == 0 ? z2 : false;
        return (v2 & 0x400) == 0 ? ((LottieAnimatableImpl)b0).animate(j0, v3, v4, z4, f2, i1, f3, z5, lottieCancellationBehavior1, z6, z3, d0) : ((LottieAnimatableImpl)b0).animate(j0, v3, v4, z4, f2, i1, f3, z5, lottieCancellationBehavior1, z6, false, d0);
    }

    public static long getLastFrameNanos(b b0) {
        return 0x8000000000000000L;
    }

    public static Object snapTo$default(b b0, j j0, float f, int v, boolean z, d d0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: snapTo");
        }
        if((v1 & 1) != 0) {
            j0 = ((LottieAnimatableImpl)b0).getComposition();
        }
        if((v1 & 2) != 0) {
            f = ((LottieAnimatableImpl)b0).getProgress();
        }
        if((v1 & 4) != 0) {
            v = ((LottieAnimatableImpl)b0).getIteration();
        }
        if((v1 & 8) != 0) {
            z = (Float.compare(f, ((LottieAnimatableImpl)b0).getProgress()) == 0 ? 1 : 0) ^ 1;
        }
        return ((LottieAnimatableImpl)b0).snapTo(j0, f, v, z, d0);
    }
}

