package com.airbnb.lottie.compose;

import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import com.airbnb.lottie.j;
import kotlin.L;
import kotlin.coroutines.d;

public abstract class e {
    public static final b LottieAnimatable() {
        return new LottieAnimatableImpl();
    }

    public static final float access$defaultProgress(j j0, i i0, float f) {
        int v = Float.compare(f, 0.0f);
        if(v < 0 && j0 == null) {
            return 1.0f;
        }
        if(j0 != null) {
            if(v < 0) {
                return i0 == null ? 1.0f : i0.getMaxProgress$lottie_compose_release(j0);
            }
            return i0 == null ? 0.0f : i0.getMinProgress$lottie_compose_release(j0);
        }
        return 0.0f;
    }

    public static final b rememberLottieAnimatable(o o0, int v) {
        ((s)o0).startReplaceableGroup(0x78AB5FDA);
        ((s)o0).startReplaceableGroup(-610207850);
        Object object0 = ((s)o0).rememberedValue();
        if(object0 == o.Companion.getEmpty()) {
            object0 = e.LottieAnimatable();
            ((s)o0).updateRememberedValue(object0);
        }
        ((s)o0).endReplaceableGroup();
        ((s)o0).endReplaceableGroup();
        return (b)object0;
    }

    public static final Object resetToBeginning(b b0, d d0) {
        float f;
        j j0 = ((LottieAnimatableImpl)b0).getComposition();
        i i0 = ((LottieAnimatableImpl)b0).getClipSpec();
        int v = Float.compare(((LottieAnimatableImpl)b0).getSpeed(), 0.0f);
        if(v < 0 && j0 == null) {
            f = 1.0f;
        }
        else if(j0 == null) {
            f = 0.0f;
        }
        else if(v >= 0) {
            f = i0 == null ? 0.0f : i0.getMinProgress$lottie_compose_release(j0);
        }
        else if(i0 != null) {
            f = i0.getMaxProgress$lottie_compose_release(j0);
        }
        else {
            f = 1.0f;
        }
        Object object0 = a.snapTo$default(((LottieAnimatableImpl)b0), null, f, 1, false, d0, 9, null);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

