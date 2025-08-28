package me.saket.telephoto.zoomable.coil;

import androidx.compose.ui.graphics.A0;
import kotlin.coroutines.d;
import me.saket.telephoto.subsamplingimage.m;

public final class e implements b {
    public final String a;

    public e(String s) {
        super();
        this.a = s;
    }

    @Override  // me.saket.telephoto.zoomable.coil.b
    public final Object create(A0 a00, d d0) {
        return m.Companion.asset(this.a, a00);
    }
}

