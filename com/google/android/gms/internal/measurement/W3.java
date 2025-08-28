package com.google.android.gms.internal.measurement;

import java.util.logging.Level;

public final class w3 extends x3 {
    public final byte[] d;
    public final int e;
    public int f;

    public w3(byte[] arr_b, int v) {
        super();
        if(arr_b == null) {
            throw new NullPointerException("buffer");
        }
        if((arr_b.length - v | v) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", ((int)arr_b.length), 0, v));
        }
        this.d = arr_b;
        this.f = 0;
        this.e = v;
    }

    public final void b(byte[] arr_b, int v, int v1) {
        try {
            System.arraycopy(arr_b, v, this.d, this.f, v1);
            this.f += v1;
        }
        catch(IndexOutOfBoundsException indexOutOfBoundsException0) {
            throw new zzio.zzb(String.format("Pos: %d, limit: %d, len: %d", this.f, this.e, v1), indexOutOfBoundsException0);
        }
    }

    @Override  // com.google.android.gms.internal.measurement.x3
    public final int zza() {
        return this.e - this.f;
    }

    @Override  // com.google.android.gms.internal.measurement.x3
    public final void zza(byte b) {
        try {
            int v = this.f;
            this.f = v + 1;
            this.d[v] = b;
        }
        catch(IndexOutOfBoundsException indexOutOfBoundsException0) {
            throw new zzio.zzb(String.format("Pos: %d, limit: %d, len: %d", this.f, this.e, 1), indexOutOfBoundsException0);
        }
    }

    @Override  // com.google.android.gms.internal.measurement.x3
    public final void zza(int v) {
        try {
            int v1 = this.f;
            this.f = v1 + 1;
            this.d[v1] = (byte)v;
            this.f = v1 + 2;
            this.d[v1 + 1] = (byte)(v >> 8);
            this.f = v1 + 3;
            this.d[v1 + 2] = (byte)(v >> 16);
            this.f = v1 + 4;
            this.d[v1 + 3] = (byte)(v >>> 24);
        }
        catch(IndexOutOfBoundsException indexOutOfBoundsException0) {
            throw new zzio.zzb(String.format("Pos: %d, limit: %d, len: %d", this.f, this.e, 1), indexOutOfBoundsException0);
        }
    }

    @Override  // com.google.android.gms.internal.measurement.x3
    public final void zza(int v, int v1) {
        this.zzc(v, 5);
        this.zza(v1);
    }

    @Override  // com.google.android.gms.internal.measurement.x3
    public final void zza(int v, long v1) {
        this.zzc(v, 1);
        this.zza(v1);
    }

    @Override  // com.google.android.gms.internal.measurement.x3
    public final void zza(int v, r4 r40) {
        this.zzc(1, 3);
        this.zzd(2, v);
        this.zzc(3, 2);
        this.zza(r40);
        this.zzc(1, 4);
    }

    @Override  // com.google.android.gms.internal.measurement.x3
    public final void zza(int v, zzhu zzhu0) {
        this.zzc(v, 2);
        this.zza(zzhu0);
    }

    @Override  // com.google.android.gms.internal.measurement.x3
    public final void zza(int v, String s) {
        this.zzc(v, 2);
        this.zza(s);
    }

    @Override  // com.google.android.gms.internal.measurement.x3
    public final void zza(int v, boolean z) {
        this.zzc(v, 0);
        this.zza(((byte)z));
    }

    @Override  // com.google.android.gms.internal.measurement.x3
    public final void zza(long v) {
        try {
            int v1 = this.f;
            this.f = v1 + 1;
            this.d[v1] = (byte)(((int)v));
            this.f = v1 + 2;
            this.d[v1 + 1] = (byte)(((int)(v >> 8)));
            this.f = v1 + 3;
            this.d[v1 + 2] = (byte)(((int)(v >> 16)));
            this.f = v1 + 4;
            this.d[v1 + 3] = (byte)(((int)(v >> 24)));
            this.f = v1 + 5;
            this.d[v1 + 4] = (byte)(((int)(v >> 0x20)));
            this.f = v1 + 6;
            this.d[v1 + 5] = (byte)(((int)(v >> 40)));
            this.f = v1 + 7;
            this.d[v1 + 6] = (byte)(((int)(v >> 0x30)));
            this.f = v1 + 8;
            this.d[v1 + 7] = (byte)(((int)(v >> 56)));
        }
        catch(IndexOutOfBoundsException indexOutOfBoundsException0) {
            throw new zzio.zzb(String.format("Pos: %d, limit: %d, len: %d", this.f, this.e, 1), indexOutOfBoundsException0);
        }
    }

    @Override  // com.google.android.gms.internal.measurement.x3
    public final void zza(r4 r40) {
        this.zzc(((Q3)r40).zzbw());
        ((Q3)r40).zza(this);
    }

    @Override  // com.google.android.gms.internal.measurement.x3
    public final void zza(zzhu zzhu0) {
        this.zzc(zzhu0.zzb());
        zzhu0.zza(this);
    }

    @Override  // com.google.android.gms.internal.measurement.x3
    public final void zza(String s) {
        zzms zzms1;
        int v;
        try {
            v = this.f;
            int v1 = x3.zzj(s.length());
            byte[] arr_b = this.d;
            if(v1 == x3.zzj(s.length() * 3)) {
                int v2 = v + v1;
                this.f = v2;
                int v3 = j5.b(s, arr_b, v2, this.zza());
                this.f = v;
                this.zzc(v3 - v - v1);
                this.f = v3;
                return;
            }
            this.zzc(j5.a(s));
            this.f = j5.b(s, arr_b, this.f, this.zza());
            return;
        label_17:
            zzms1 = zzms0;
        }
        catch(zzms zzms0) {
            goto label_17;
        }
        catch(IndexOutOfBoundsException indexOutOfBoundsException0) {
            throw new zzio.zzb(indexOutOfBoundsException0);
        }
        this.f = v;
        x3.b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", zzms1);
        byte[] arr_b1 = s.getBytes(S3.a);
        try {
            this.zzc(arr_b1.length);
            this.zza(arr_b1, 0, arr_b1.length);
            return;
        }
        catch(IndexOutOfBoundsException indexOutOfBoundsException1) {
            throw new zzio.zzb(indexOutOfBoundsException1);
        }
        throw new zzio.zzb(indexOutOfBoundsException0);
    }

    @Override  // com.google.android.gms.internal.measurement.k3
    public final void zza(byte[] arr_b, int v, int v1) {
        this.b(arr_b, v, v1);
    }

    @Override  // com.google.android.gms.internal.measurement.x3
    public final void zzb(int v) {
        if(v >= 0) {
            this.zzc(v);
            return;
        }
        this.zzb(((long)v));
    }

    @Override  // com.google.android.gms.internal.measurement.x3
    public final void zzb(int v, int v1) {
        this.zzc(v, 0);
        this.zzb(v1);
    }

    @Override  // com.google.android.gms.internal.measurement.x3
    public final void zzb(int v, long v1) {
        this.zzc(v, 0);
        this.zzb(v1);
    }

    @Override  // com.google.android.gms.internal.measurement.x3
    public final void zzb(int v, zzhu zzhu0) {
        this.zzc(1, 3);
        this.zzd(2, v);
        this.zza(3, zzhu0);
        this.zzc(1, 4);
    }

    @Override  // com.google.android.gms.internal.measurement.x3
    public final void zzb(long v) {
        byte[] arr_b = this.d;
        if(x3.c && this.zza() >= 10) {
            while((v & 0xFFFFFFFFFFFFFF80L) != 0L) {
                int v1 = this.f;
                this.f = v1 + 1;
                i5.c.zza(arr_b, i5.f + ((long)v1), ((byte)(((int)v) | 0x80)));
                v >>>= 7;
            }
            int v2 = this.f;
            this.f = v2 + 1;
            i5.c.zza(arr_b, i5.f + ((long)v2), ((byte)(((int)v))));
            return;
        }
        try {
            while(true) {
                if((v & 0xFFFFFFFFFFFFFF80L) == 0L) {
                    int v3 = this.f;
                    this.f = v3 + 1;
                    arr_b[v3] = (byte)(((int)v));
                    return;
                }
                int v4 = this.f;
                this.f = v4 + 1;
                arr_b[v4] = (byte)(((int)v) | 0x80);
                v >>>= 7;
            }
        }
        catch(IndexOutOfBoundsException indexOutOfBoundsException0) {
        }
        throw new zzio.zzb(String.format("Pos: %d, limit: %d, len: %d", this.f, this.e, 1), indexOutOfBoundsException0);
    }

    public final void zzb(byte[] arr_b, int v, int v1) {
        this.zzc(v1);
        this.b(arr_b, 0, v1);
    }

    @Override  // com.google.android.gms.internal.measurement.x3
    public final void zzc(int v) {
        try {
            while(true) {
                byte[] arr_b = this.d;
                if((v & 0xFFFFFF80) == 0) {
                    int v1 = this.f;
                    this.f = v1 + 1;
                    arr_b[v1] = (byte)v;
                    return;
                }
                int v2 = this.f;
                this.f = v2 + 1;
                arr_b[v2] = (byte)(v | 0x80);
                v >>>= 7;
            }
        }
        catch(IndexOutOfBoundsException indexOutOfBoundsException0) {
        }
        throw new zzio.zzb(String.format("Pos: %d, limit: %d, len: %d", this.f, this.e, 1), indexOutOfBoundsException0);
    }

    @Override  // com.google.android.gms.internal.measurement.x3
    public final void zzc(int v, int v1) {
        this.zzc(v << 3 | v1);
    }

    @Override  // com.google.android.gms.internal.measurement.x3
    public final void zzd(int v, int v1) {
        this.zzc(v, 0);
        this.zzc(v1);
    }
}

