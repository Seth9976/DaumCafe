package t4;

import com.google.android.gms.common.Feature;

public final class s {
    public u a;
    public u b;
    public Runnable c;
    public n d;
    public Feature[] e;
    public boolean f;
    public int g;

    public t build() {
        boolean z = false;
        u4.s.checkArgument(this.a != null, "Must set register function");
        u4.s.checkArgument(this.b != null, "Must set unregister function");
        if(this.d != null) {
            z = true;
        }
        u4.s.checkArgument(z, "Must set holder");
        l l0 = (l)u4.s.checkNotNull(this.d.getListenerKey(), "Key must not be null");
        return new t(new J0(this, this.d, this.e, this.f, this.g), new K0(this, l0), this.c);
    }

    public s onConnectionSuspended(Runnable runnable0) {
        this.c = runnable0;
        return this;
    }

    public s register(u u0) {
        this.a = u0;
        return this;
    }

    public s setAutoResolveMissingFeatures(boolean z) {
        this.f = z;
        return this;
    }

    public s setFeatures(Feature[] arr_feature) {
        this.e = arr_feature;
        return this;
    }

    public s setMethodKey(int v) {
        this.g = v;
        return this;
    }

    public s unregister(u u0) {
        this.b = u0;
        return this;
    }

    public s withHolder(n n0) {
        this.d = n0;
        return this;
    }
}

