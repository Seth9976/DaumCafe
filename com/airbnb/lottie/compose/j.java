package com.airbnb.lottie.compose;

import androidx.compose.runtime.a2;
import kotlin.coroutines.d;

public interface j extends a2 {
    Object await(d arg1);

    Throwable getError();

    com.airbnb.lottie.j getValue();

    @Override  // androidx.compose.runtime.a2
    Object getValue();

    boolean isComplete();

    boolean isFailure();

    boolean isLoading();

    boolean isSuccess();
}

