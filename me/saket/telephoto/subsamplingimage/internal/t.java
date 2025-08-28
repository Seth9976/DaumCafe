package me.saket.telephoto.subsamplingimage.internal;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.Z0;

public abstract class t {
    public static final Z0 a;

    static {
        t.a = CompositionLocalKt.staticCompositionLocalOf(ImageRegionDecoderKt.LocalImageRegionDecoderFactory.1.INSTANCE);
    }

    public static final Z0 getLocalImageRegionDecoderFactory() {
        return t.a;
    }
}

