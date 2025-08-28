package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

public final class a5 extends AbstractList implements b4, RandomAccess {
    public final b4 b;

    public a5(b4 b40) {
        super();
        this.b = b40;
    }

    @Override
    public final Object get(int v) {
        return (String)this.b.get(v);
    }

    @Override  // com.google.android.gms.internal.measurement.b4
    public final b4 h_() {
        return this;
    }

    @Override
    public final Iterator iterator() {
        return new c5(this);
    }

    @Override
    public final ListIterator listIterator(int v) {
        return new d5(this, v);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override  // com.google.android.gms.internal.measurement.b4
    public final void zza(zzhu zzhu0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.android.gms.internal.measurement.b4
    public final Object zzb(int v) {
        return this.b.zzb(v);
    }

    @Override  // com.google.android.gms.internal.measurement.b4
    public final List zzb() {
        return this.b.zzb();
    }
}

