package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;

public final class t2 extends ContentObserver {
    public final r2 a;

    public t2(r2 r20) {
        this.a = r20;
        super(null);
    }

    @Override  // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.a.a.set(true);
    }
}

