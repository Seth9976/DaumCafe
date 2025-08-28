package com.google.android.gms.common;

import com.google.android.gms.common.annotation.KeepName;
import s4.d;

@KeepName
public class GooglePlayServicesManifestException extends IllegalStateException {
    private final int zza;

    public GooglePlayServicesManifestException(int v, String s) {
        super(s);
        this.zza = v;
    }

    public int getActualVersion() {
        return this.zza;
    }

    public int getExpectedVersion() {
        return d.GOOGLE_PLAY_SERVICES_VERSION_CODE;
    }
}

