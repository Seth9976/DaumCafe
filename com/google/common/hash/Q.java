package com.google.common.hash;

import androidx.compose.ui.contentcapture.a;
import com.google.common.base.j0;
import java.io.OutputStream;

public final class q extends OutputStream {
    public final U b;

    public q(U u0) {
        super();
        this.b = (U)j0.checkNotNull(u0);
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.b);
        return a.i(s.length() + 24, "Funnels.asOutputStream(", s, ")");
    }

    @Override
    public void write(int v) {
        this.b.putByte(((byte)v));
    }

    @Override
    public void write(byte[] arr_b) {
        this.b.putBytes(arr_b);
    }

    @Override
    public void write(byte[] arr_b, int v, int v1) {
        this.b.putBytes(arr_b, v, v1);
    }
}

