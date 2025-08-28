package com.google.android.gms.internal.measurement;

import java.net.URL;
import java.net.URLConnection;

public final class g0 extends e0 {
    @Override  // com.google.android.gms.internal.measurement.e0
    public final URLConnection zza(URL uRL0, String s) {
        return uRL0.openConnection();
    }
}

