package com.google.firebase.crashlytics.internal.common;

import N4.c;
import N4.j;
import N4.k;

public final class d0 implements c {
    public final int b;
    public final k c;

    public d0(int v, k k0) {
        this.b = v;
        this.c = k0;
        super();
    }

    @Override  // N4.c
    public final Object then(j j0) {
        switch(this.b) {
            case 0: {
                boolean z1 = j0.isSuccessful();
                k k1 = this.c;
                if(z1) {
                    k1.trySetResult(j0.getResult());
                    return null;
                }
                if(j0.getException() != null) {
                    k1.trySetException(j0.getException());
                }
                return null;
            }
            case 1: {
                boolean z2 = j0.isSuccessful();
                k k2 = this.c;
                if(z2) {
                    k2.trySetResult(j0.getResult());
                    return null;
                }
                if(j0.getException() != null) {
                    k2.trySetException(j0.getException());
                }
                return null;
            }
            default: {
                boolean z = j0.isSuccessful();
                k k0 = this.c;
                if(z) {
                    k0.setResult(j0.getResult());
                    return null;
                }
                if(j0.getException() != null) {
                    k0.setException(j0.getException());
                }
                return null;
            }
        }
    }
}

