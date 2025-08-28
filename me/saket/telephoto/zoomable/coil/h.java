package me.saket.telephoto.zoomable.coil;

import androidx.compose.ui.graphics.A0;
import kotlin.coroutines.d;
import me.saket.telephoto.subsamplingimage.m;

public final class h implements b {
    public final int a;

    public h(int v) {
        super();
        this.a = v;
    }

    @Override  // me.saket.telephoto.zoomable.coil.b
    public final Object create(A0 a00, d d0) {
        return m.Companion.resource(this.a, a00);
    }
}

