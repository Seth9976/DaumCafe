package com.google.android.gms.internal.measurement;

import java.io.IOException;

public final class zzio.zzb extends IOException {
    public zzio.zzb() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }

    public zzio.zzb(String s, Throwable throwable0) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + s, throwable0);
    }

    public zzio.zzb(Throwable throwable0) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", throwable0);
    }
}

