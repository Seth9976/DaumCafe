package androidx.compose.ui.graphics.layer;

import android.media.ImageReader.OnImageAvailableListener;
import android.media.ImageReader;
import kotlin.Result;
import kotlinx.coroutines.s;

public final class t implements ImageReader.OnImageAvailableListener {
    public final s a;

    public t(s s0) {
        super();
        this.a = s0;
    }

    @Override  // android.media.ImageReader$OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader0) {
        Object object0 = Result.constructor-impl(imageReader0.acquireLatestImage());
        this.a.resumeWith(object0);
    }
}

