package com.airbnb.lottie.compose;

import androidx.compose.runtime.a2;
import com.airbnb.lottie.j;

public interface h extends a2 {
    i getClipSpec();

    j getComposition();

    int getIteration();

    int getIterations();

    long getLastFrameNanos();

    float getProgress();

    boolean getReverseOnRepeat();

    float getSpeed();

    boolean getUseCompositionFrameRate();

    @Override  // androidx.compose.runtime.a2
    Object getValue();

    boolean isAtEnd();

    boolean isPlaying();
}

