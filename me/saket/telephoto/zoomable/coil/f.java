package me.saket.telephoto.zoomable.coil;

import androidx.compose.ui.graphics.A0;
import kotlin.coroutines.d;
import me.saket.telephoto.subsamplingimage.l;
import me.saket.telephoto.subsamplingimage.m;
import okio.V;

public final class f implements b {
    public final V a;

    public f(V v0) {
        super();
        this.a = v0;
    }

    @Override  // me.saket.telephoto.zoomable.coil.b
    public final Object create(A0 a00, d d0) {
        return l.file$default(m.Companion, this.a, a00, null, 4, null);
    }
}

