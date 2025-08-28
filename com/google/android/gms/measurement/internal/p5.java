package com.google.android.gms.measurement.internal;

public abstract class p5 extends m5 {
    public boolean c;

    public p5(s5 s50) {
        super(s50);
        ++this.b.r;
    }

    public final void zzak() {
        if(!this.c) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void zzal() {
        if(this.c) {
            throw new IllegalStateException("Can\'t initialize twice");
        }
        this.zzc();
        ++this.b.s;
        this.c = true;
    }

    public abstract boolean zzc();
}

