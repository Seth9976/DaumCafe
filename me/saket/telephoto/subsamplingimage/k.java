package me.saket.telephoto.subsamplingimage;

import java.io.IOException;
import kotlin.jvm.internal.A;

public interface k {
    public static final j Companion;

    static {
        k.Companion = j.a;
    }

    default void onImageLoadingFailed(IOException iOException0, m m0) {
        A.checkNotNullParameter(iOException0, "e");
        A.checkNotNullParameter(m0, "imageSource");
    }
}

