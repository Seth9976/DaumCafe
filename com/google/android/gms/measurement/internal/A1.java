package com.google.android.gms.measurement.internal;

public abstract class a1 extends B1 {
    public boolean b;

    public a1(D2 d20) {
        super(d20);
        ++this.a.E;
    }

    public void a() {
    }

    public final void zzu() {
        if(!this.b) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void zzv() {
        if(this.b) {
            throw new IllegalStateException("Can\'t initialize twice");
        }
        if(!this.zzz()) {
            this.a.G.incrementAndGet();
            this.b = true;
        }
    }

    public final void zzw() {
        if(this.b) {
            throw new IllegalStateException("Can\'t initialize twice");
        }
        this.a();
        this.a.G.incrementAndGet();
        this.b = true;
    }

    public abstract boolean zzz();
}

