package com.google.android.gms.internal.measurement;

import java.util.Arrays;

public final class Y4 {
    public int a;
    public int[] b;
    public Object[] c;
    public int d;
    public boolean e;
    public static final Y4 f;

    static {
        Y4.f = new Y4(0, new int[0], new Object[0], false);
    }

    public Y4(int v, int[] arr_v, Object[] arr_object, boolean z) {
        super();
        this.d = -1;
        this.a = v;
        this.b = arr_v;
        this.c = arr_object;
        this.e = z;
    }

    public final void a(int v) {
        int[] arr_v = this.b;
        if(v > arr_v.length) {
            int v1 = this.a / 2 + this.a;
            if(v1 >= v) {
                v = v1;
            }
            if(v < 8) {
                v = 8;
            }
            this.b = Arrays.copyOf(arr_v, v);
            this.c = Arrays.copyOf(this.c, v);
        }
    }

    public final void b(int v, Object object0) {
        if(!this.e) {
            throw new UnsupportedOperationException();
        }
        this.a(this.a + 1);
        int v1 = this.a;
        this.b[v1] = v;
        this.c[v1] = object0;
        this.a = v1 + 1;
    }

    public static void c(int v, Object object0, q5 q50) {
        switch(v & 7) {
            case 0: {
                ((z3)q50).zzb(v >>> 3, ((long)(((Long)object0))));
                return;
            }
            case 1: {
                ((z3)q50).zza(v >>> 3, ((long)(((Long)object0))));
                return;
            }
            case 2: {
                ((z3)q50).zza(v >>> 3, ((zzhu)object0));
                return;
            }
            case 3: {
                if(((z3)q50).zza() == s5.zza) {
                    ((z3)q50).zzb(v >>> 3);
                    ((Y4)object0).zzb(((z3)q50));
                    ((z3)q50).zza(v >>> 3);
                    return;
                }
                ((z3)q50).zza(v >>> 3);
                ((Y4)object0).zzb(((z3)q50));
                ((z3)q50).zzb(v >>> 3);
                return;
            }
            case 5: {
                ((z3)q50).zzb(v >>> 3, ((int)(((Integer)object0))));
                return;
            }
            default: {
                throw new RuntimeException(zzjq.zza());
            }
        }
    }

    public static Y4 d() {
        return new Y4(0, new int[8], new Object[8], true);
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Y4)) {
            return false;
        }
        int v = this.a;
        if(v == ((Y4)object0).a) {
            int[] arr_v = this.b;
            int[] arr_v1 = ((Y4)object0).b;
            for(int v1 = 0; v1 < v; ++v1) {
                if(arr_v[v1] != arr_v1[v1]) {
                    return false;
                }
            }
            Object[] arr_object = this.c;
            Object[] arr_object1 = ((Y4)object0).c;
            int v2 = this.a;
            for(int v3 = 0; v3 < v2; ++v3) {
                if(!arr_object[v3].equals(arr_object1[v3])) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final int hashCode() {
        int v = this.a;
        int[] arr_v = this.b;
        int v1 = 17;
        int v3 = 17;
        for(int v4 = 0; v4 < v; ++v4) {
            v3 = v3 * 0x1F + arr_v[v4];
        }
        Object[] arr_object = this.c;
        int v5 = this.a;
        for(int v2 = 0; v2 < v5; ++v2) {
            v1 = v1 * 0x1F + arr_object[v2].hashCode();
        }
        return ((v + 0x20F) * 0x1F + v3) * 0x1F + v1;
    }

    public final int zza() {
        int v = this.d;
        if(v != -1) {
            return v;
        }
        int v2 = 0;
        for(int v1 = 0; v1 < this.a; ++v1) {
            int v3 = this.b[v1];
            int v4 = v3 >>> 3;
            switch(v3 & 7) {
                case 0: {
                    v2 = x3.zzg(v4, ((long)(((Long)this.c[v1])))) + v2;
                    break;
                }
                case 1: {
                    v2 = x3.zzc(v4, ((long)(((Long)this.c[v1])))) + v2;
                    break;
                }
                case 2: {
                    v2 = x3.zzc(v4, ((zzhu)this.c[v1])) + v2;
                    break;
                }
                case 3: {
                    v2 = ((Y4)this.c[v1]).zza() + (x3.zzi(v4) << 1) + v2;
                    break;
                }
                case 5: {
                    v2 = x3.zzf(v4, ((int)(((Integer)this.c[v1])))) + v2;
                    break;
                }
                default: {
                    throw new IllegalStateException(zzjq.zza());
                }
            }
        }
        this.d = v2;
        return v2;
    }

    public final int zzb() {
        int v = this.d;
        if(v != -1) {
            return v;
        }
        int v2 = 0;
        for(int v1 = 0; v1 < this.a; ++v1) {
            v2 += x3.zzd(this.b[v1] >>> 3, ((zzhu)this.c[v1]));
        }
        this.d = v2;
        return v2;
    }

    public final void zzb(q5 q50) {
        if(this.a == 0) {
            return;
        }
        if(((z3)q50).zza() == s5.zza) {
            for(int v = 0; v < this.a; ++v) {
                Y4.c(this.b[v], this.c[v], ((z3)q50));
            }
            return;
        }
        for(int v1 = this.a - 1; v1 >= 0; --v1) {
            Y4.c(this.b[v1], this.c[v1], ((z3)q50));
        }
    }

    public static Y4 zzc() {
        return Y4.f;
    }

    public final void zze() {
        if(this.e) {
            this.e = false;
        }
    }
}

