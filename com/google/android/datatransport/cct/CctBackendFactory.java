package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import d3.d;
import g3.e;
import g3.j;
import g3.o;

@Keep
public class CctBackendFactory implements e {
    public CctBackendFactory() {
        super();
    }

    @Override  // g3.e
    public o create(j j0) {
        return new d(j0.getApplicationContext(), j0.getWallClock(), j0.getMonotonicClock());
    }
}

