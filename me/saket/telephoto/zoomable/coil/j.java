package me.saket.telephoto.zoomable.coil;

import androidx.compose.ui.graphics.A0;
import coil.disk.c;
import coil.disk.n;
import kotlin.coroutines.d;
import me.saket.telephoto.subsamplingimage.m;
import okio.V;

public final class j implements b {
    public final c a;

    public j(c c0) {
        super();
        this.a = c0;
    }

    @Override  // me.saket.telephoto.zoomable.coil.b
    public final Object create(A0 a00, d d0) {
        V v0 = ((n)this.a).getData();
        i i0 = new i(this.a, 0);
        return m.Companion.file(v0, a00, i0);
    }
}

