package com.google.android.gms.measurement.internal;

public abstract class b3 extends c3 {
    public boolean b;

    public b3(D2 d20) {
        super(d20);
        ++this.a.E;
    }

    public final void a() {
        if(!this.b) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public abstract boolean b();

    public void zzaa() {
    }

    public final void zzad() {
        if(this.b) {
            throw new IllegalStateException("Can\'t initialize twice");
        }
        if(!this.b()) {
            this.a.G.incrementAndGet();
            this.b = true;
        }
    }

    public final void zzae() {
        if(this.b) {
            throw new IllegalStateException("Can\'t initialize twice");
        }
        this.zzaa();
        this.a.G.incrementAndGet();
        this.b = true;
    }
}

