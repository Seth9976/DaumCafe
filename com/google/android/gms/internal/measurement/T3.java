package com.google.android.gms.internal.measurement;

import java.util.Arrays;

public final class t3 extends u3 {
    public final byte[] d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;

    public t3(byte[] arr_b, int v) {
        super();
        this.b = 100;
        this.i = 0x7FFFFFFF;
        this.d = arr_b;
        this.e = v;
        this.g = 0;
    }

    public final void b() {
        int v = this.e + this.f;
        this.e = v;
        int v1 = this.i;
        if(v > v1) {
            int v2 = v - v1;
            this.f = v2;
            this.e = v - v2;
            return;
        }
        this.f = 0;
    }

    public final void c(int v) {
        if(v >= 0) {
            int v1 = this.g;
            if(v <= this.e - v1) {
                this.g = v1 + v;
                return;
            }
        }
        throw v >= 0 ? zzjq.zzh() : zzjq.zzf();
    }

    public final long d() {
        long v = 0L;
        for(int v1 = 0; v1 < 0x40; v1 += 7) {
            int v2 = this.g;
            if(v2 == this.e) {
                throw zzjq.zzh();
            }
            this.g = v2 + 1;
            int v3 = this.d[v2];
            v |= ((long)(v3 & 0x7F)) << v1;
            if((v3 & 0x80) == 0) {
                return v;
            }
        }
        throw zzjq.zze();
    }

    public final int e() {
        int v = this.g;
        if(this.e - v < 4) {
            throw zzjq.zzh();
        }
        this.g = v + 4;
        return (this.d[v + 3] & 0xFF) << 24 | (this.d[v] & 0xFF | (this.d[v + 1] & 0xFF) << 8 | (this.d[v + 2] & 0xFF) << 16);
    }

    public final int f() {
        int v5;
        int v = this.g;
        int v1 = this.e;
        if(v1 != v) {
            byte[] arr_b = this.d;
            int v2 = arr_b[v];
            if(v2 >= 0) {
                this.g = v + 1;
                return v2;
            }
            if(v1 - (v + 1) >= 9) {
                int v3 = v + 2;
                int v4 = arr_b[v + 1] << 7 ^ v2;
                if(v4 < 0) {
                    v5 = v4 ^ 0xFFFFFF80;
                    this.g = v3;
                    return v5;
                }
                int v6 = v + 3;
                int v7 = arr_b[v3] << 14 ^ v4;
                if(v7 >= 0) {
                    v5 = v7 ^ 0x3F80;
                    v3 = v6;
                    this.g = v3;
                    return v5;
                }
                int v8 = v + 4;
                int v9 = v7 ^ arr_b[v6] << 21;
                if(v9 < 0) {
                    v5 = 0xFFE03F80 ^ v9;
                    v3 = v8;
                    this.g = v3;
                    return v5;
                }
                v6 = v + 5;
                int v10 = arr_b[v8];
                int v11 = v9 ^ v10 << 28 ^ 0xFE03F80;
                if(v10 >= 0) {
                    v3 = v6;
                    this.g = v3;
                    return v11;
                }
                v8 = v + 6;
                if(arr_b[v6] >= 0) {
                    v3 = v8;
                    this.g = v3;
                    return v11;
                }
                v6 = v + 7;
                if(arr_b[v8] >= 0) {
                    v3 = v6;
                    this.g = v3;
                    return v11;
                }
                v8 = v + 8;
                if(arr_b[v6] >= 0) {
                    v3 = v8;
                    this.g = v3;
                    return v11;
                }
                v6 = v + 9;
                if(arr_b[v8] >= 0) {
                    v3 = v6;
                    this.g = v3;
                    return v11;
                }
                else if(arr_b[v6] >= 0) {
                    v3 = v + 10;
                    this.g = v3;
                    return v11;
                }
            }
        }
        return (int)this.d();
    }

    public final long g() {
        int v = this.g;
        if(this.e - v < 8) {
            throw zzjq.zzh();
        }
        this.g = v + 8;
        return (((long)this.d[v + 7]) & 0xFFL) << 56 | (((long)this.d[v]) & 0xFFL | (((long)this.d[v + 1]) & 0xFFL) << 8 | (((long)this.d[v + 2]) & 0xFFL) << 16 | (((long)this.d[v + 3]) & 0xFFL) << 24 | (((long)this.d[v + 4]) & 0xFFL) << 0x20 | (((long)this.d[v + 5]) & 0xFFL) << 40 | (((long)this.d[v + 6]) & 0xFFL) << 0x30);
    }

    public final long h() {
        long v13;
        long v11;
        long v9;
        long v5;
        int v = this.g;
        int v1 = this.e;
        if(v1 != v) {
            byte[] arr_b = this.d;
            int v2 = arr_b[v];
            if(v2 >= 0) {
                this.g = v + 1;
                return (long)v2;
            }
            if(v1 - (v + 1) >= 9) {
                int v3 = v + 2;
                int v4 = arr_b[v + 1] << 7 ^ v2;
                if(v4 < 0) {
                    v5 = (long)(v4 ^ 0xFFFFFF80);
                    this.g = v3;
                    return v5;
                }
                int v6 = arr_b[v3] << 14 ^ v4;
                if(v6 >= 0) {
                    v5 = (long)(v6 ^ 0x3F80);
                    v3 = v + 3;
                    this.g = v3;
                    return v5;
                }
                int v7 = v + 4;
                int v8 = v6 ^ arr_b[v + 3] << 21;
                if(v8 < 0) {
                    v9 = (long)(0xFFE03F80 ^ v8);
                    v3 = v7;
                    this.g = v3;
                    return v9;
                }
                v3 = v + 5;
                long v10 = ((long)v8) ^ ((long)arr_b[v7]) << 28;
                if(v10 >= 0L) {
                    v11 = 0xFE03F80L;
                    v5 = v11 ^ v10;
                    this.g = v3;
                    return v5;
                }
                v7 = v + 6;
                long v12 = v10 ^ ((long)arr_b[v3]) << 35;
                if(v12 < 0L) {
                    v13 = 0xFFFFFFF80FE03F80L;
                    v9 = v13 ^ v12;
                    v3 = v7;
                    this.g = v3;
                    return v9;
                }
                v3 = v + 7;
                v10 = v12 ^ ((long)arr_b[v7]) << 42;
                if(v10 >= 0L) {
                    v11 = 0x3F80FE03F80L;
                    v5 = v11 ^ v10;
                    this.g = v3;
                    return v5;
                }
                v7 = v + 8;
                v12 = v10 ^ ((long)arr_b[v3]) << 49;
                if(v12 < 0L) {
                    v13 = 0xFFFE03F80FE03F80L;
                    v9 = v13 ^ v12;
                    v3 = v7;
                    this.g = v3;
                    return v9;
                }
                v3 = v + 9;
                long v14 = v12 ^ ((long)arr_b[v7]) << 56 ^ 0xFE03F80FE03F80L;
                boolean z = false;
                if(v14 >= 0L) {
                    z = true;
                }
                else if(((long)arr_b[v3]) >= 0L) {
                    z = true;
                    v3 = v + 10;
                }
                if(z) {
                    this.g = v3;
                    return v14;
                }
            }
        }
        return this.d();
    }

    @Override  // com.google.android.gms.internal.measurement.u3
    public final double zza() {
        return Double.longBitsToDouble(this.g());
    }

    @Override  // com.google.android.gms.internal.measurement.u3
    public final int zza(int v) {
        if(v < 0) {
            throw zzjq.zzf();
        }
        int v1 = this.zzc() + v;
        if(v1 < 0) {
            throw zzjq.zzg();
        }
        int v2 = this.i;
        if(v1 > v2) {
            throw zzjq.zzh();
        }
        this.i = v1;
        this.b();
        return v2;
    }

    @Override  // com.google.android.gms.internal.measurement.u3
    public final float zzb() {
        return Float.intBitsToFloat(this.e());
    }

    @Override  // com.google.android.gms.internal.measurement.u3
    public final void zzb(int v) {
        if(this.h != v) {
            throw zzjq.zzb();
        }
    }

    @Override  // com.google.android.gms.internal.measurement.u3
    public final int zzc() {
        return this.g;
    }

    @Override  // com.google.android.gms.internal.measurement.u3
    public final void zzc(int v) {
        this.i = v;
        this.b();
    }

    @Override  // com.google.android.gms.internal.measurement.u3
    public final int zzd() {
        return this.f();
    }

    @Override  // com.google.android.gms.internal.measurement.u3
    public final boolean zzd(int v) {
        int v1 = 0;
        switch(v & 7) {
            case 0: {
                byte[] arr_b = this.d;
                if(this.e - this.g >= 10) {
                    while(v1 < 10) {
                        int v3 = this.g;
                        this.g = v3 + 1;
                        if(arr_b[v3] >= 0) {
                            return true;
                        }
                        ++v1;
                    }
                    throw zzjq.zze();
                }
                else {
                    while(true) {
                        if(v1 >= 10) {
                            throw zzjq.zze();
                        }
                        int v4 = this.g;
                        if(v4 == this.e) {
                            throw zzjq.zzh();
                        }
                        this.g = v4 + 1;
                        if(arr_b[v4] >= 0) {
                            break;
                        }
                        ++v1;
                    }
                }
                return true;
            }
            case 1: {
                this.c(8);
                return true;
            }
            default: {
                if((v & 7) != 2) {
                    switch(v & 7) {
                        case 3: {
                            do {
                                int v2 = this.zzi();
                            }
                            while(v2 != 0 && this.zzd(v2));
                            this.zzb(v >>> 3 << 3 | 4);
                            return true;
                        }
                        case 4: {
                            return false;
                        }
                        default: {
                            if((v & 7) != 5) {
                                throw zzjq.zza();
                            }
                            this.c(4);
                            return true;
                        }
                    }
                }
                this.c(this.f());
                return true;
            }
        }
    }

    @Override  // com.google.android.gms.internal.measurement.u3
    public final int zze() {
        return this.e();
    }

    @Override  // com.google.android.gms.internal.measurement.u3
    public final int zzf() {
        return this.f();
    }

    @Override  // com.google.android.gms.internal.measurement.u3
    public final int zzg() {
        return this.e();
    }

    @Override  // com.google.android.gms.internal.measurement.u3
    public final int zzh() {
        return u3.zze(this.f());
    }

    @Override  // com.google.android.gms.internal.measurement.u3
    public final int zzi() {
        if(this.zzt()) {
            this.h = 0;
            return 0;
        }
        int v = this.f();
        this.h = v;
        if(v >>> 3 == 0) {
            throw zzjq.zzc();
        }
        return v;
    }

    @Override  // com.google.android.gms.internal.measurement.u3
    public final int zzj() {
        return this.f();
    }

    @Override  // com.google.android.gms.internal.measurement.u3
    public final long zzk() {
        return this.g();
    }

    @Override  // com.google.android.gms.internal.measurement.u3
    public final long zzl() {
        return this.h();
    }

    @Override  // com.google.android.gms.internal.measurement.u3
    public final long zzn() {
        return this.g();
    }

    @Override  // com.google.android.gms.internal.measurement.u3
    public final long zzo() {
        return u3.zza(this.h());
    }

    @Override  // com.google.android.gms.internal.measurement.u3
    public final long zzp() {
        return this.h();
    }

    @Override  // com.google.android.gms.internal.measurement.u3
    public final zzhu zzq() {
        int v = this.f();
        byte[] arr_b = this.d;
        if(v > 0) {
            int v1 = this.g;
            if(v <= this.e - v1) {
                zzhu zzhu0 = zzhu.zza(arr_b, v1, v);
                this.g += v;
                return zzhu0;
            }
        }
        if(v == 0) {
            return zzhu.zza;
        }
        if(v > 0) {
            int v2 = this.g;
            if(v <= this.e - v2) {
                int v3 = v + v2;
                this.g = v3;
                return zzhu.zza(Arrays.copyOfRange(arr_b, v2, v3));
            }
        }
        throw v > 0 ? zzjq.zzh() : zzjq.zzf();
    }

    @Override  // com.google.android.gms.internal.measurement.u3
    public final String zzr() {
        int v = this.f();
        if(v > 0) {
            int v1 = this.g;
            if(v <= this.e - v1) {
                String s = new String(this.d, v1, v, S3.a);
                this.g += v;
                return s;
            }
        }
        if(v != 0) {
            throw v >= 0 ? zzjq.zzh() : zzjq.zzf();
        }
        return "";
    }

    @Override  // com.google.android.gms.internal.measurement.u3
    public final String zzs() {
        int v = this.f();
        if(v > 0) {
            int v1 = this.g;
            if(v <= this.e - v1) {
                String s = j5.d(this.d, v1, v);
                this.g += v;
                return s;
            }
        }
        if(v != 0) {
            throw v > 0 ? zzjq.zzh() : zzjq.zzf();
        }
        return "";
    }

    @Override  // com.google.android.gms.internal.measurement.u3
    public final boolean zzt() {
        return this.g == this.e;
    }

    @Override  // com.google.android.gms.internal.measurement.u3
    public final boolean zzu() {
        return this.h() != 0L;
    }
}

