package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

public final class i4 extends f3 implements D4, Z3, RandomAccess {
    public long[] c;
    public int d;
    public static final i4 e;

    static {
        i4.e = new i4(new long[0], 0, false);
    }

    public i4(long[] arr_v, int v, boolean z) {
        super(z);
        this.c = arr_v;
        this.d = v;
    }

    @Override  // com.google.android.gms.internal.measurement.f3
    public final void add(int v, Object object0) {
        long v1 = (long)(((Long)object0));
        this.a();
        if(v >= 0) {
            int v2 = this.d;
            if(v <= v2) {
                long[] arr_v = this.c;
                if(v2 < arr_v.length) {
                    System.arraycopy(arr_v, v, arr_v, v + 1, v2 - v);
                }
                else {
                    long[] arr_v1 = new long[v2 * 3 / 2 + 1];
                    System.arraycopy(arr_v, 0, arr_v1, 0, v);
                    System.arraycopy(this.c, v, arr_v1, v + 1, this.d - v);
                    this.c = arr_v1;
                }
                this.c[v] = v1;
                ++this.d;
                ++this.modCount;
                return;
            }
        }
        throw new IndexOutOfBoundsException("Index:" + v + ", Size:" + this.d);
    }

    @Override  // com.google.android.gms.internal.measurement.f3
    public final boolean add(Object object0) {
        this.zza(((long)(((Long)object0))));
        return true;
    }

    @Override  // com.google.android.gms.internal.measurement.f3
    public final boolean addAll(Collection collection0) {
        this.a();
        collection0.getClass();
        if(!(collection0 instanceof i4)) {
            return super.addAll(collection0);
        }
        int v = ((i4)collection0).d;
        if(v == 0) {
            return false;
        }
        int v1 = this.d;
        if(0x7FFFFFFF - v1 < v) {
            throw new OutOfMemoryError();
        }
        int v2 = v1 + v;
        long[] arr_v = this.c;
        if(v2 > arr_v.length) {
            this.c = Arrays.copyOf(arr_v, v2);
        }
        System.arraycopy(((i4)collection0).c, 0, this.c, this.d, ((i4)collection0).d);
        this.d = v2;
        ++this.modCount;
        return true;
    }

    public final void b(int v) {
        if(v < 0 || v >= this.d) {
            throw new IndexOutOfBoundsException("Index:" + v + ", Size:" + this.d);
        }
    }

    @Override
    public final boolean contains(Object object0) {
        return this.indexOf(object0) != -1;
    }

    @Override  // com.google.android.gms.internal.measurement.f3
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof i4)) {
            return super.equals(object0);
        }
        if(this.d != ((i4)object0).d) {
            return false;
        }
        long[] arr_v = ((i4)object0).c;
        for(int v = 0; v < this.d; ++v) {
            if(this.c[v] != arr_v[v]) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final Object get(int v) {
        return this.zzb(v);
    }

    @Override  // com.google.android.gms.internal.measurement.f3
    public final int hashCode() {
        int v = 1;
        for(int v1 = 0; v1 < this.d; ++v1) {
            v = v * 0x1F + S3.zza(this.c[v1]);
        }
        return v;
    }

    @Override
    public final int indexOf(Object object0) {
        if(!(object0 instanceof Long)) {
            return -1;
        }
        long v = (long)(((Long)object0));
        int v1 = this.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            if(this.c[v2] == v) {
                return v2;
            }
        }
        return -1;
    }

    @Override  // com.google.android.gms.internal.measurement.f3
    public final Object remove(int v) {
        this.a();
        this.b(v);
        long[] arr_v = this.c;
        long v1 = arr_v[v];
        int v2 = this.d;
        if(v < v2 - 1) {
            System.arraycopy(arr_v, v + 1, arr_v, v, v2 - v - 1);
        }
        --this.d;
        ++this.modCount;
        return v1;
    }

    @Override
    public final void removeRange(int v, int v1) {
        this.a();
        if(v1 < v) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        System.arraycopy(this.c, v1, this.c, v, this.d - v1);
        this.d -= v1 - v;
        ++this.modCount;
    }

    @Override  // com.google.android.gms.internal.measurement.f3
    public final Object set(int v, Object object0) {
        this.a();
        this.b(v);
        long[] arr_v = this.c;
        long v1 = arr_v[v];
        arr_v[v] = (long)(((Long)object0));
        return v1;
    }

    @Override
    public final int size() {
        return this.d;
    }

    @Override  // com.google.android.gms.internal.measurement.f3, com.google.android.gms.internal.measurement.Z3
    public final Y3 zza(int v) {
        return this.zzc(v);
    }

    public final void zza(long v) {
        this.a();
        int v1 = this.d;
        long[] arr_v = this.c;
        if(v1 == arr_v.length) {
            long[] arr_v1 = new long[v1 * 3 / 2 + 1];
            System.arraycopy(arr_v, 0, arr_v1, 0, v1);
            this.c = arr_v1;
        }
        int v2 = this.d;
        this.d = v2 + 1;
        this.c[v2] = v;
    }

    @Override  // com.google.android.gms.internal.measurement.Z3
    public final long zzb(int v) {
        this.b(v);
        return this.c[v];
    }

    @Override  // com.google.android.gms.internal.measurement.Z3
    public final Z3 zzc(int v) {
        if(v < this.d) {
            throw new IllegalArgumentException();
        }
        return new i4(Arrays.copyOf(this.c, v), this.d, true);
    }

    public static i4 zzd() {
        return i4.e;
    }
}

