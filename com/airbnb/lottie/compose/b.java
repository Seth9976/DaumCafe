package com.airbnb.lottie.compose;

import com.airbnb.lottie.j;
import kotlin.coroutines.d;

public interface b extends h {
    Object animate(j arg1, int arg2, int arg3, boolean arg4, float arg5, i arg6, float arg7, boolean arg8, LottieCancellationBehavior arg9, boolean arg10, boolean arg11, d arg12);

    @Override  // com.airbnb.lottie.compose.h
    i getClipSpec();

    @Override  // com.airbnb.lottie.compose.h
    j getComposition();

    @Override  // com.airbnb.lottie.compose.h
    int getIteration();

    @Override  // com.airbnb.lottie.compose.h
    int getIterations();

    @Override  // com.airbnb.lottie.compose.h
    long getLastFrameNanos();

    @Override  // com.airbnb.lottie.compose.h
    float getProgress();

    @Override  // com.airbnb.lottie.compose.h
    boolean getReverseOnRepeat();

    @Override  // com.airbnb.lottie.compose.h
    float getSpeed();

    @Override  // com.airbnb.lottie.compose.h
    boolean getUseCompositionFrameRate();

    @Override  // com.airbnb.lottie.compose.h
    Object getValue();

    @Override  // com.airbnb.lottie.compose.h
    boolean isAtEnd();

    @Override  // com.airbnb.lottie.compose.h
    boolean isPlaying();

    Object snapTo(j arg1, float arg2, int arg3, boolean arg4, d arg5);
}

