package me.saket.telephoto.subsamplingimage;

import java.io.IOException;
import kotlin.jvm.internal.A;

public final class i implements k {
    @Override  // me.saket.telephoto.subsamplingimage.k
    public void onImageLoadingFailed(IOException iOException0, m m0) {
        A.checkNotNullParameter(iOException0, "e");
        A.checkNotNullParameter(m0, "imageSource");
    }
}

