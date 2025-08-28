package androidx.compose.material.ripple;

import java.util.LinkedHashMap;

public final class i {
    public final LinkedHashMap a;
    public final LinkedHashMap b;

    public i() {
        super();
        this.a = new LinkedHashMap();
        this.b = new LinkedHashMap();
    }

    public final h get(k k0) {
        return (h)this.b.get(k0);
    }

    public final k get(h h0) {
        return (k)this.a.get(h0);
    }

    public final void remove(h h0) {
        LinkedHashMap linkedHashMap0 = this.a;
        k k0 = (k)linkedHashMap0.get(h0);
        if(k0 != null) {
            h h1 = (h)this.b.remove(k0);
        }
        linkedHashMap0.remove(h0);
    }

    public final void set(h h0, k k0) {
        this.a.put(h0, k0);
        this.b.put(k0, h0);
    }
}

