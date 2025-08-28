package me.saket.telephoto.zoomable.coil;

import android.net.Uri;
import androidx.compose.ui.graphics.A0;
import kotlin.coroutines.d;
import me.saket.telephoto.subsamplingimage.m;

public final class g implements b {
    public final Uri a;

    public g(Uri uri0) {
        super();
        this.a = uri0;
    }

    @Override  // me.saket.telephoto.zoomable.coil.b
    public final Object create(A0 a00, d d0) {
        return m.Companion.contentUri(this.a, a00);
    }
}

