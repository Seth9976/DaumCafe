package com.google.android.gms.internal.measurement;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;

public abstract class zzhu implements Serializable, Iterable {
    public static final zzhu zza;
    private static final q3 zzb;
    private static final Comparator zzc;
    private int zzd;

    static {
        zzhu.zza = new zzie(S3.zzb);
        zzhu.zzb = new s3();  // 初始化器: Ljava/lang/Object;-><init>()V
        zzhu.zzc = new l3();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public zzhu() {
        super();
        this.zzd = 0;
    }

    @Override
    public abstract boolean equals(Object arg1);

    @Override
    public final int hashCode() {
        int v = this.zzd;
        if(v == 0) {
            int v1 = this.zzb();
            v = this.zzb(v1, 0, v1);
            if(v == 0) {
                v = 1;
            }
            this.zzd = v;
        }
        return v;
    }

    @Override
    public Iterator iterator() {
        return new m3(this);
    }

    @Override
    public final String toString() {
        String s1;
        String s = Integer.toHexString(System.identityHashCode(this));
        int v = this.zzb();
        if(this.zzb() <= 50) {
            s1 = n0.l(this);
            return j0.r(a.v("<ByteString@", v, s, " size=", " contents=\""), s1, "\">");
        }
        s1 = a.p(n0.l(this.zza(0, 0x2F)), "...");
        return j0.r(a.v("<ByteString@", v, s, " size=", " contents=\""), s1, "\">");
    }

    public static int zza(byte b) {
        return b & 0xFF;
    }

    public static int zza(int v, int v1, int v2) {
        int v3 = v1 - v;
        if((v | v1 | v3 | v2 - v1) < 0) {
            if(v < 0) {
                throw new IndexOutOfBoundsException("Beginning index: " + v + " < 0");
            }
            throw v1 >= v ? new IndexOutOfBoundsException("End index: " + v1 + " >= " + v2) : new IndexOutOfBoundsException("Beginning index larger than ending index: " + v + ", " + v1);
        }
        return v3;
    }

    public static zzhu zza(String s) {
        return new zzie(s.getBytes(S3.a));
    }

    public static zzhu zza(byte[] arr_b) {
        return new zzie(arr_b);
    }

    public static zzhu zza(byte[] arr_b, int v, int v1) {
        zzhu.zza(v, v + v1, arr_b.length);
        return new zzie(((s3)zzhu.zzb).zza(arr_b, v, v1));
    }

    public abstract byte zza(int arg1);

    public final int zza() {
        return this.zzd;
    }

    public abstract zzhu zza(int arg1, int arg2);

    public abstract String zza(Charset arg1);

    public abstract void zza(k3 arg1);

    public abstract byte zzb(int arg1);

    public abstract int zzb();

    public abstract int zzb(int arg1, int arg2, int arg3);

    public static r3 zzc(int v) {
        return new r3(v);
    }

    public final String zzc() {
        return this.zzb() == 0 ? "" : this.zza(S3.a);
    }

    public abstract boolean zzd();
}

