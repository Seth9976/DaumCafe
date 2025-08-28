package com.google.common.collect;

import com.google.common.base.P;
import com.google.common.base.b0;
import com.google.common.base.c0;
import com.google.common.base.c;
import com.google.common.base.j0;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public final class s3 {
    public boolean a;
    public int b;
    public int c;
    public Strength d;
    public Strength e;
    public P f;

    public s3() {
        super();
        this.b = -1;
        this.c = -1;
    }

    public final Strength a() {
        return (Strength)c0.firstNonNull(this.d, Strength.STRONG);
    }

    public final Strength b() {
        return (Strength)c0.firstNonNull(this.e, Strength.STRONG);
    }

    public s3 concurrencyLevel(int v) {
        boolean z = false;
        j0.checkState(this.c == -1, "concurrency level was already set to %s", this.c);
        if(v > 0) {
            z = true;
        }
        j0.checkArgument(z);
        this.c = v;
        return this;
    }

    public s3 initialCapacity(int v) {
        boolean z = false;
        j0.checkState(this.b == -1, "initial capacity was already set to %s", this.b);
        if(v >= 0) {
            z = true;
        }
        j0.checkArgument(z);
        this.b = v;
        return this;
    }

    public ConcurrentMap makeMap() {
        return !this.a ? new ConcurrentHashMap((this.b == -1 ? 16 : this.b), 0.75f, (this.c == -1 ? 4 : this.c)) : MapMakerInternalMap.create(this);
    }

    @Override
    public String toString() {
        b0 b00 = c0.toStringHelper(this);
        int v = this.b;
        if(v != -1) {
            b00.add("initialCapacity", v);
        }
        int v1 = this.c;
        if(v1 != -1) {
            b00.add("concurrencyLevel", v1);
        }
        Strength mapMakerInternalMap$Strength0 = this.d;
        if(mapMakerInternalMap$Strength0 != null) {
            b00.add("keyStrength", c.toLowerCase(mapMakerInternalMap$Strength0.toString()));
        }
        Strength mapMakerInternalMap$Strength1 = this.e;
        if(mapMakerInternalMap$Strength1 != null) {
            b00.add("valueStrength", c.toLowerCase(mapMakerInternalMap$Strength1.toString()));
        }
        if(this.f != null) {
            b00.addValue("keyEquivalence");
        }
        return b00.toString();
    }

    public s3 weakKeys() {
        j0.checkState(this.d == null, "Key strength was already set to %s", this.d);
        this.d = (Strength)j0.checkNotNull(Strength.WEAK);
        if(Strength.WEAK != Strength.STRONG) {
            this.a = true;
        }
        return this;
    }

    public s3 weakValues() {
        j0.checkState(this.e == null, "Value strength was already set to %s", this.e);
        this.e = (Strength)j0.checkNotNull(Strength.WEAK);
        if(Strength.WEAK != Strength.STRONG) {
            this.a = true;
        }
        return this;
    }
}

