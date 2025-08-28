package com.airbnb.lottie.compose;

import androidx.compose.ui.w;
import kotlin.jvm.internal.A;

public abstract class f {
    public static final w lottieSize(w w0, int v, int v1) {
        A.checkNotNullParameter(w0, "<this>");
        return w0.then(new LottieAnimationSizeElement(v, v1));
    }
}

