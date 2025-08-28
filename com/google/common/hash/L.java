package com.google.common.hash;

import com.google.common.base.j0;
import java.util.zip.Checksum;

public final class l extends a {
    public final Checksum b;
    public final ChecksumHashFunction c;

    public l(ChecksumHashFunction checksumHashFunction0, Checksum checksum0) {
        this.c = checksumHashFunction0;
        super();
        this.b = (Checksum)j0.checkNotNull(checksum0);
    }

    @Override  // com.google.common.hash.a
    public final void a(byte b) {
        this.b.update(((int)b));
    }

    @Override  // com.google.common.hash.a
    public final void e(byte[] arr_b, int v, int v1) {
        this.b.update(arr_b, v, v1);
    }

    @Override  // com.google.common.hash.a
    public s hash() {
        long v = this.b.getValue();
        return this.c.bits == 0x20 ? s.fromInt(((int)v)) : s.fromLong(v);
    }
}

