package com.google.android.gms.internal.common;

public final class d extends n {
    public final zzag d;

    public d(zzag zzag0, int v) {
        super(zzag0.size(), v);
        this.d = zzag0;
    }

    @Override  // com.google.android.gms.internal.common.n
    public final Object a(int v) {
        return this.d.get(v);
    }
}

