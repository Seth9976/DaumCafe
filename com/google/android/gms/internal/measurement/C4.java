package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

public final class c4 extends f3 implements b4, RandomAccess {
    public final List c;

    static {
        new c4(null);
    }

    public c4() {
        this(10);
    }

    public c4(int v) {
        this(new ArrayList(v));
    }

    public c4(Object object0) {
        super(false);
        this.c = Collections.emptyList();
    }

    public c4(ArrayList arrayList0) {
        super(true);
        this.c = arrayList0;
    }

    @Override  // com.google.android.gms.internal.measurement.f3
    public final void add(int v, Object object0) {
        this.a();
        this.c.add(v, ((String)object0));
        ++this.modCount;
    }

    @Override  // com.google.android.gms.internal.measurement.f3
    public final boolean add(Object object0) {
        return super.add(object0);
    }

    @Override  // com.google.android.gms.internal.measurement.f3
    public final boolean addAll(int v, Collection collection0) {
        this.a();
        if(collection0 instanceof b4) {
            collection0 = ((b4)collection0).zzb();
        }
        boolean z = this.c.addAll(v, collection0);
        ++this.modCount;
        return z;
    }

    @Override  // com.google.android.gms.internal.measurement.f3
    public final boolean addAll(Collection collection0) {
        return this.addAll(this.size(), collection0);
    }

    @Override  // com.google.android.gms.internal.measurement.f3
    public final void clear() {
        this.a();
        this.c.clear();
        ++this.modCount;
    }

    @Override  // com.google.android.gms.internal.measurement.f3
    public final boolean equals(Object object0) {
        return super.equals(object0);
    }

    @Override
    public final Object get(int v) {
        List list0 = this.c;
        Object object0 = list0.get(v);
        if(object0 instanceof String) {
            return (String)object0;
        }
        if(object0 instanceof zzhu) {
            Object object1 = ((zzhu)object0).zzc();
            if(((zzhu)object0).zzd()) {
                list0.set(v, object1);
            }
            return object1;
        }
        Object object2 = S3.zzb(((byte[])object0));
        if(S3.zzc(((byte[])object0))) {
            list0.set(v, object2);
        }
        return object2;
    }

    @Override  // com.google.android.gms.internal.measurement.b4
    public final b4 h_() {
        return this.zzc() ? new a5(this) : this;
    }

    @Override  // com.google.android.gms.internal.measurement.f3
    public final int hashCode() {
        return super.hashCode();
    }

    @Override  // com.google.android.gms.internal.measurement.f3
    public final Object remove(int v) {
        this.a();
        Object object0 = this.c.remove(v);
        ++this.modCount;
        if(object0 instanceof String) {
            return (String)object0;
        }
        return object0 instanceof zzhu ? ((zzhu)object0).zzc() : S3.zzb(((byte[])object0));
    }

    @Override  // com.google.android.gms.internal.measurement.f3
    public final boolean remove(Object object0) {
        return super.remove(object0);
    }

    @Override  // com.google.android.gms.internal.measurement.f3
    public final boolean removeAll(Collection collection0) {
        return super.removeAll(collection0);
    }

    @Override  // com.google.android.gms.internal.measurement.f3
    public final boolean retainAll(Collection collection0) {
        return super.retainAll(collection0);
    }

    @Override  // com.google.android.gms.internal.measurement.f3
    public final Object set(int v, Object object0) {
        this.a();
        Object object1 = this.c.set(v, ((String)object0));
        if(object1 instanceof String) {
            return (String)object1;
        }
        return object1 instanceof zzhu ? ((zzhu)object1).zzc() : S3.zzb(((byte[])object1));
    }

    @Override
    public final int size() {
        return this.c.size();
    }

    @Override  // com.google.android.gms.internal.measurement.f3
    public final Y3 zza(int v) {
        if(v < this.size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList0 = new ArrayList(v);
        arrayList0.addAll(this.c);
        return new c4(arrayList0);
    }

    @Override  // com.google.android.gms.internal.measurement.b4
    public final void zza(zzhu zzhu0) {
        this.a();
        this.c.add(zzhu0);
        ++this.modCount;
    }

    @Override  // com.google.android.gms.internal.measurement.b4
    public final Object zzb(int v) {
        return this.c.get(v);
    }

    @Override  // com.google.android.gms.internal.measurement.b4
    public final List zzb() {
        return Collections.unmodifiableList(this.c);
    }

    @Override  // com.google.android.gms.internal.measurement.f3
    public final boolean zzc() {
        return super.zzc();
    }
}

