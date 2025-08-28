package com.google.android.gms.measurement.internal;

import A4.c;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri.Builder;
import android.os.Build.VERSION;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import androidx.collection.f;
import com.google.android.gms.internal.measurement.D5;
import com.google.android.gms.internal.measurement.G6;
import com.google.android.gms.internal.measurement.H1;
import com.google.android.gms.internal.measurement.I1;
import com.google.android.gms.internal.measurement.I5;
import com.google.android.gms.internal.measurement.M3;
import com.google.android.gms.internal.measurement.N1;
import com.google.android.gms.internal.measurement.O1;
import com.google.android.gms.internal.measurement.O6;
import com.google.android.gms.internal.measurement.Q3;
import com.google.android.gms.internal.measurement.S1;
import com.google.android.gms.internal.measurement.T6;
import com.google.android.gms.internal.measurement.V1;
import com.google.android.gms.internal.measurement.W5;
import com.google.android.gms.internal.measurement.X1;
import com.google.android.gms.internal.measurement.b6;
import com.google.android.gms.internal.measurement.c6;
import com.google.android.gms.internal.measurement.e2;
import com.google.android.gms.internal.measurement.f2;
import com.google.android.gms.internal.measurement.h6;
import com.google.android.gms.internal.measurement.r1;
import com.google.android.gms.internal.measurement.s1;
import com.google.android.gms.internal.measurement.t1;
import com.google.android.gms.internal.measurement.u6;
import com.google.android.gms.internal.measurement.y1;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import u4.s;
import x4.a;
import y4.g;
import y4.i;

public final class s5 implements e3 {
    public long A;
    public final HashMap B;
    public final HashMap C;
    public final HashMap D;
    public k4 E;
    public String F;
    public final z5 G;
    public static volatile s5 H;
    public final n2 a;
    public final W1 b;
    public k c;
    public Y1 d;
    public k5 e;
    public N5 f;
    public final A5 g;
    public i4 h;
    public S4 i;
    public final o5 j;
    public j2 k;
    public final D2 l;
    public boolean m;
    public boolean n;
    public long o;
    public ArrayList p;
    public final HashSet q;
    public int r;
    public int s;
    public boolean t;
    public boolean u;
    public boolean v;
    public FileLock w;
    public FileChannel x;
    public ArrayList y;
    public ArrayList z;

    public s5(C5 c50) {
        super();
        this.m = false;
        this.q = new HashSet();
        this.G = new z5(this);
        s.checkNotNull(c50);
        this.l = D2.zza(c50.a, null, null);
        this.A = -1L;
        this.j = new o5(this);  // 初始化器: Lcom/google/android/gms/measurement/internal/m5;-><init>(Lcom/google/android/gms/measurement/internal/s5;)V
        A5 a50 = new A5(this);  // 初始化器: Lcom/google/android/gms/measurement/internal/p5;-><init>(Lcom/google/android/gms/measurement/internal/s5;)V
        a50.zzal();
        this.g = a50;
        W1 w10 = new W1(this);
        w10.zzal();
        this.b = w10;
        n2 n20 = new n2(this);
        n20.zzal();
        this.a = n20;
        this.B = new HashMap();
        this.C = new HashMap();
        this.D = new HashMap();
        this.zzl().zzb(new v5(this, c50));
    }

    public final void A(zzbe zzbe0, zzo zzo0) {
        s.checkNotEmpty(zzo0.zza);
        T1 t10 = T1.zza(zzbe0);
        this.zzq().l(t10.zzb, this.zzf().zzc(zzo0.zza));
        this.zzq().n(t10, this.zze().zzb(zzo0.zza));
        zzbe zzbe1 = t10.zza();
        if("_cmp".equals(zzbe1.zza) && "referrer API v2".equals(zzbe1.zzb.b.getString("_cis"))) {
            String s = zzbe1.zzb.b.getString("gclid");
            if(!TextUtils.isEmpty(s)) {
                this.n(new zznb(zzbe1.zzd, s, "_lgclid", "auto"), zzo0);
            }
        }
        if(W5.zza() && W5.zzc() && "_cmp".equals(zzbe1.zza) && "referrer API v2".equals(zzbe1.zzb.b.getString("_cis"))) {
            String s1 = zzbe1.zzb.b.getString("gbraid");
            if(!TextUtils.isEmpty(s1)) {
                this.n(new zznb(zzbe1.zzd, s1, "_gbraid", "auto"), zzo0);
            }
        }
        this.j(zzbe1, zzo0);
    }

    public final void B(Z1 z10) {
        this.zzl().zzt();
        if(TextUtils.isEmpty(z10.zzac()) && TextUtils.isEmpty(z10.zzv())) {
            this.o(((String)s.checkNotNull(z10.zzx())), 204, null, null, null);
            return;
        }
        Uri.Builder uri$Builder0 = new Uri.Builder();
        String s = z10.zzac();
        if(TextUtils.isEmpty(s)) {
            s = z10.zzv();
        }
        f f0 = null;
        uri$Builder0.scheme(((String)D.zze.zza(null))).encodedAuthority(((String)D.zzf.zza(null))).path("config/app/" + s).appendQueryParameter("platform", "android").appendQueryParameter("gmp_version", "84002").appendQueryParameter("runtime_version", "0");
        String s1 = uri$Builder0.build().toString();
        try {
            Object object0 = s.checkNotNull(z10.zzx());
            URL uRL0 = new URL(s1);
            this.zzj().zzp().zza("Fetching remote configuration", ((String)object0));
            y1 y10 = this.zzi().j(((String)object0));
            n2 n20 = this.zzi();
            n20.zzt();
            String s2 = (String)n20.m.get(((String)object0));
            if(y10 != null) {
                if(!TextUtils.isEmpty(s2)) {
                    f0 = new f();
                    f0.put("If-Modified-Since", s2);
                }
                n2 n21 = this.zzi();
                n21.zzt();
                String s3 = (String)n21.n.get(((String)object0));
                if(!TextUtils.isEmpty(s3)) {
                    if(f0 == null) {
                        f0 = new f();
                    }
                    f0.put("If-None-Match", s3);
                }
            }
            this.t = true;
            W1 w10 = this.zzh();
            x5 x50 = new x5(this);
            w10.zzt();
            w10.zzak();
            s.checkNotNull(uRL0);
            s.checkNotNull(x50);
            w10.zzl().zza(new a2(w10, ((String)object0), uRL0, null, f0, x50));
        }
        catch(MalformedURLException unused_ex) {
            this.zzj().zzg().zza("Failed to parse config URL. Not fetching. appId", P1.c(z10.zzx()), s1);
        }
    }

    public final zzo C(String s) {
        Z1 z10 = this.zzf().zzd(s);
        if(z10 != null && !TextUtils.isEmpty(z10.zzaa())) {
            Boolean boolean0 = this.c(z10);
            if(boolean0 != null && !boolean0.booleanValue()) {
                this.zzj().zzg().zza("App version does not match; dropping. appId", P1.c(s));
                return null;
            }
            f3 f30 = this.y(s);
            if(D5.zza() && this.zze().zza(D.zzcm)) {
                String s1 = this.F(s).zzf();
                return new zzo(s, z10.zzac(), z10.zzaa(), z10.zzc(), z10.zzz(), z10.zzo(), z10.zzl(), null, z10.zzal(), false, z10.zzab(), z10.zzb(), 0L, 0, z10.zzak(), false, z10.zzv(), z10.zzu(), z10.zzm(), z10.zzah(), f30.zze(), "", null, z10.zzan(), z10.zzt(), f30.zza(), s1, z10.zza(), z10.zzd(), z10.zzag());
            }
            return new zzo(s, z10.zzac(), z10.zzaa(), z10.zzc(), z10.zzz(), z10.zzo(), z10.zzl(), null, z10.zzal(), false, z10.zzab(), z10.zzb(), 0L, 0, z10.zzak(), false, z10.zzv(), z10.zzu(), z10.zzm(), z10.zzah(), f30.zze(), "", null, z10.zzan(), z10.zzt(), 100, "", z10.zza(), z10.zzd(), z10.zzag());
        }
        this.zzj().zzc().zza("No app data available; dropping", s);
        return null;
    }

    public final void D(zzbe zzbe0, zzo zzo0) {
        boolean z7;
        G1 g10;
        y y1;
        D2 d23;
        String s4;
        p p0;
        String s3;
        E5 e51;
        z5 z52;
        D2 d22;
        long v4;
        D2 d21;
        double f;
        boolean z2;
        Iterator iterator1;
        z5 z51;
        s.checkNotNull(zzo0);
        s.checkNotEmpty(zzo0.zza);
        long v = System.nanoTime();
        this.zzl().zzt();
        this.J();
        String s = zzo0.zza;
        this.zzp();
        s.checkNotNull(zzbe0);
        s.checkNotNull(zzo0);
        if(TextUtils.isEmpty(zzo0.zzb) && TextUtils.isEmpty(zzo0.zzp)) {
            return;
        }
        if(!zzo0.zzh) {
            this.b(zzo0);
            return;
        }
        boolean z = this.zzi().l(s, zzbe0.zza);
        z5 z50 = this.G;
        D2 d20 = this.l;
        if(z) {
            this.zzj().zzu().zza("Dropping blocked event. appId", P1.c(s), d20.zzk().c(zzbe0.zza));
            boolean z1 = "1".equals(this.zzi().zza(s, "measurement.upload.blacklist_internal")) || "1".equals(this.zzi().zza(s, "measurement.upload.blacklist_public"));
            if(!z1 && !"_err".equals(zzbe0.zza)) {
                this.zzq();
                H5.o(z50, s, 11, "_ev", zzbe0.zza, 0);
            }
            if(z1) {
                Z1 z10 = this.zzf().zzd(s);
                if(z10 != null) {
                    long v1 = Math.max(z10.zzn(), z10.zze());
                    long v2 = Math.abs(((i)this.zzb()).currentTimeMillis() - v1);
                    this.zze();
                    if(v2 > ((long)(((Long)D.zzz.zza(null))))) {
                        this.zzj().zzc().zza("Fetching config for blocked app");
                        this.B(z10);
                    }
                }
            }
            return;
        }
        T1 t10 = T1.zza(zzbe0);
        this.zzq().n(t10, this.zze().zzb(s));
        int v3 = !h6.zza() || !this.zze().zza(D.zzcc) ? 0 : this.zze().zza(s, D.zzaq, 10, 35);
        Iterator iterator0 = new TreeSet(t10.zzb.keySet()).iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            String s1 = (String)object0;
            if("items".equals(s1)) {
                H5 h50 = this.zzq();
                z51 = z50;
                Parcelable[] arr_parcelable = t10.zzb.getParcelableArray(s1);
                if(h6.zza()) {
                    iterator1 = iterator0;
                    if(this.zze().zza(D.zzcc)) {
                        z2 = true;
                        goto label_51;
                    }
                }
                else {
                    iterator1 = iterator0;
                }
                z2 = false;
            label_51:
                h50.q(arr_parcelable, v3, z2);
            }
            else {
                z51 = z50;
                iterator1 = iterator0;
            }
            iterator0 = iterator1;
            z50 = z51;
        }
        zzbe zzbe1 = t10.zza();
        if(this.zzj().g(2)) {
            this.zzj().zzp().zza("Logging event", d20.zzk().b(zzbe1));
        }
        if(b6.zza()) {
            this.zze().zza(D.zzbz);
        }
        this.zzf().zzp();
        try {
            this.b(zzo0);
            boolean z3 = "ecommerce_purchase".equals(zzbe1.zza) || ("purchase".equals(zzbe1.zza) || "refund".equals(zzbe1.zza));
            if("_iap".equals(zzbe1.zza) || z3) {
                String s2 = zzbe1.zzb.b();
                if(z3) {
                    f = ((double)zzbe1.zzb.a()) * 1000000.0;
                    if(f == 0.0) {
                        d21 = d20;
                        f = ((double)zzbe1.zzb.b.getLong("value")) * 1000000.0;
                    }
                    else {
                        d21 = d20;
                    }
                    if(f > 9223372036854776000.0 || f < -9223372036854776000.0) {
                        this.zzj().zzu().zza("Data lost. Currency value is too big. appId", P1.c(s), f);
                        this.zzf().zzw();
                        goto label_119;
                    }
                    v4 = Math.round(f);
                    if("refund".equals(zzbe1.zza)) {
                        v4 = -v4;
                    }
                }
                else {
                    d21 = d20;
                    v4 = zzbe1.zzb.b.getLong("value");
                }
                if(TextUtils.isEmpty(s2)) {
                    d22 = d21;
                    goto label_122;
                label_87:
                    E5 e50 = this.zzf().zze(s, "_ltv_" + s3);
                    if(e50 == null) {
                        d22 = d21;
                        z52 = z50;
                    label_101:
                        k k0 = this.zzf();
                        int v6 = this.zze().zzb(s, D.zzae);
                        s.checkNotEmpty(s);
                        k0.zzt();
                        k0.zzak();
                        try {
                            k0.a().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like \'_ltv_%\' order by set_timestamp desc limit ?,10);", new String[]{s, s, String.valueOf(v6 - 1)});
                        }
                        catch(SQLiteException sQLiteException0) {
                            k0.zzj().zzg().zza("Error pruning currencies. appId", P1.c(s), sQLiteException0);
                        }
                        long v7 = ((i)this.zzb()).currentTimeMillis();
                        e51 = new E5(s, zzbe1.zzc, "_ltv_" + s3, v7, v4);
                    }
                    else {
                        Object object1 = e50.e;
                        if(object1 instanceof Long) {
                            long v5 = ((i)this.zzb()).currentTimeMillis();
                            z52 = z50;
                            d22 = d21;
                            e51 = new E5(s, zzbe1.zzc, "_ltv_" + s3, v5, ((long)(((long)(((Long)object1))) + v4)));
                        }
                        else {
                            d22 = d21;
                            z52 = z50;
                            goto label_101;
                        }
                    }
                    if(!this.zzf().zza(e51)) {
                        this.zzj().zzg().zza("Too many unique user properties are set. Ignoring user property. appId", P1.c(s), d22.zzk().g(e51.c), e51.e);
                        this.zzq();
                        H5.o(z52, s, 9, null, null, 0);
                    }
                }
                else {
                    s3 = s2.toUpperCase(Locale.US);
                    if(s3.matches("[A-Z]{3}")) {
                        goto label_87;
                    }
                    else {
                        d22 = d21;
                        goto label_122;
                    }
                }
            }
            else {
                goto label_121;
            }
            goto label_123;
        }
        catch(Throwable throwable0) {
            this.zzf().zzu();
            throw throwable0;
        }
    label_119:
        this.zzf().zzu();
        return;
        try {
        label_121:
            d22 = d20;
        label_122:
            z52 = z50;
        label_123:
            boolean z4 = H5.M(zzbe1.zza);
            boolean z5 = "_err".equals(zzbe1.zza);
            this.zzq();
            long v8 = H5.zza(zzbe1.zzb);
            p0 = this.zzf().zza(this.L(), s, v8 + 1L, true, z4, false, z5, false);
            long v9 = p0.b;
            this.zze();
            long v10 = v9 - ((long)(((int)(((Integer)D.zzk.zza(null))))));
            if(Long.compare(v10, 0L) <= 0) {
                if(!z4) {
                    goto label_137;
                }
                long v11 = p0.a;
                this.zze();
                long v12 = v11 - ((long)(((int)(((Integer)D.zzm.zza(null))))));
                if(v12 <= 0L) {
                label_137:
                    if(!z5) {
                        goto label_140;
                    }
                    long v13 = p0.d - ((long)Math.max(0, Math.min(1000000, this.zze().zzb(zzo0.zza, D.zzl))));
                    if(v13 <= 0L) {
                    label_140:
                        Bundle bundle0 = zzbe1.zzb.zzb();
                        this.zzq().m(bundle0, "_o", zzbe1.zzc);
                        H5 h51 = this.zzq();
                        h51.getClass();
                        if((TextUtils.isEmpty(s) ? false : h51.zze().zzn().equals(s))) {
                            this.zzq().m(bundle0, "_dbg", 1L);
                            this.zzq().m(bundle0, "_r", 1L);
                        }
                        if("_s".equals(zzbe1.zza)) {
                            E5 e52 = this.zzf().zze(zzo0.zza, "_sno");
                            if(e52 != null && e52.e instanceof Long) {
                                this.zzq().m(bundle0, "_sno", e52.e);
                            }
                        }
                        long v14 = this.zzf().zza(s);
                        if(v14 > 0L) {
                            this.zzj().zzu().zza("Data lost. Too many events stored on disk, deleted. appId", P1.c(s), v14);
                        }
                        boolean z6 = false;
                        v v15 = new v(this.l, zzbe1.zzc, s, zzbe1.zza, zzbe1.zzd, bundle0);
                        s4 = v15.b;
                        y y0 = this.zzf().zzd(s, s4);
                        if(y0 != null) {
                            d23 = d22;
                            v15 = v15.a(d23, y0.f);
                            y1 = y0.a(v15.d);
                            goto label_170;
                        }
                        long v16 = this.zzf().zzb(s);
                        h h0 = this.zze();
                        h0.getClass();
                        g10 = D.zzah;
                        if(v16 < ((long)h0.zza(s, g10, 500, 2000)) || !z4) {
                            y1 = new y(s, s4, v15.d);
                            d23 = d22;
                        label_170:
                            this.zzf().zza(y1);
                            this.zzl().zzt();
                            this.J();
                            s.checkNotNull(v15);
                            s.checkNotNull(zzo0);
                            s.checkNotEmpty(v15.a);
                            s.checkArgument(v15.a.equals(zzo0.zza));
                            com.google.android.gms.internal.measurement.W1 w10 = X1.zzu().zzg(1).zzp("android");
                            if(!TextUtils.isEmpty(zzo0.zza)) {
                                w10.zzb(zzo0.zza);
                            }
                            if(!TextUtils.isEmpty(zzo0.zzd)) {
                                w10.zzd(zzo0.zzd);
                            }
                            if(!TextUtils.isEmpty(zzo0.zzc)) {
                                w10.zze(zzo0.zzc);
                            }
                            if(G6.zza() && !TextUtils.isEmpty(zzo0.zzv) && (this.zze().zza(D.zzbp) || this.zze().zze(zzo0.zza, D.zzbr))) {
                                w10.zzr(zzo0.zzv);
                            }
                            long v17 = zzo0.zzj;
                            if(v17 != 0xFFFFFFFF80000000L) {
                                w10.zze(((int)v17));
                            }
                            w10.zzf(zzo0.zze);
                            if(!TextUtils.isEmpty(zzo0.zzb)) {
                                w10.zzm(zzo0.zzb);
                            }
                            f3 f30 = this.y(((String)s.checkNotNull(zzo0.zza))).zza(f3.zza(zzo0.zzt));
                            w10.zzg(f30.zze());
                            if(w10.zzx().isEmpty() && !TextUtils.isEmpty(zzo0.zzp)) {
                                w10.zza(zzo0.zzp);
                            }
                            if(u6.zza() && this.zze().zze(zzo0.zza, D.zzce)) {
                                this.zzq();
                                if(H5.J(zzo0.zza)) {
                                    w10.zzd(zzo0.zzaa);
                                    long v18 = f30.zzg() || zzo0.zzab == 0L ? zzo0.zzab : zzo0.zzab & -2L | 0x20L;
                                    if(v18 == 1L) {
                                        z6 = true;
                                    }
                                    w10.zza(z6);
                                    if(v18 != 0L) {
                                        H1 h10 = I1.zza();
                                        h10.zzc((v18 & 1L) != 0L);
                                        h10.zze((2L & v18) != 0L);
                                        h10.zzf((4L & v18) != 0L);
                                        h10.zzg((8L & v18) != 0L);
                                        h10.zzb((16L & v18) != 0L);
                                        h10.zza((0x20L & v18) != 0L);
                                        h10.zzd((v18 & 0x40L) != 0L);
                                        w10.zza(((I1)(((Q3)h10.zzah()))));
                                    }
                                }
                            }
                            long v19 = zzo0.zzf;
                            if(v19 != 0L) {
                                w10.zzc(v19);
                            }
                            w10.zzd(zzo0.zzr);
                            ArrayList arrayList0 = this.zzp().J();
                            if(arrayList0 != null) {
                                w10.zzc(arrayList0);
                            }
                            f3 f31 = this.y(((String)s.checkNotNull(zzo0.zza))).zza(f3.zza(zzo0.zzt));
                            if(f31.zzg() && zzo0.zzn) {
                                S4 s40 = this.i;
                                s40.getClass();
                                Pair pair0 = f31.zzg() ? s40.b(zzo0.zza) : new Pair("", Boolean.FALSE);
                                if(!TextUtils.isEmpty(((CharSequence)pair0.first)) && zzo0.zzn) {
                                    w10.zzq(((String)pair0.first));
                                    Object object2 = pair0.second;
                                    if(object2 != null) {
                                        w10.zzc(((Boolean)object2).booleanValue());
                                    }
                                    if(com.google.android.gms.internal.measurement.x5.zza() && this.zze().zza(D.zzcr) && !v15.b.equals("_fx") && !((String)pair0.first).equals("00000000-0000-0000-0000-000000000000")) {
                                        Z1 z11 = this.zzf().zzd(zzo0.zza);
                                        if(z11 != null && z11.zzao()) {
                                            Z1 z12 = this.zzf().zzd(zzo0.zza);
                                            if(z12 != null) {
                                                z12.zzd(false);
                                                if(z12.zzam()) {
                                                    this.zzf().zza(z12);
                                                }
                                            }
                                            Bundle bundle1 = new Bundle();
                                            bundle1.putLong("_r", 1L);
                                            z52.zza(zzo0.zza, "_fx", bundle1);
                                        }
                                    }
                                }
                            }
                            d23.zzg().a();
                            com.google.android.gms.internal.measurement.W1 w11 = w10.zzi(Build.MODEL);
                            d23.zzg().a();
                            w11.zzo(Build.VERSION.RELEASE).zzi(((int)d23.zzg().zzg())).zzs(d23.zzg().zzh());
                            w10.zzj(zzo0.zzx);
                            if(d23.zzac()) {
                                w10.zzt();
                                if(!TextUtils.isEmpty(null)) {
                                    w10.zzj(null);
                                }
                            }
                            Z1 z13 = this.zzf().zzd(zzo0.zza);
                            if(z13 == null) {
                                z13 = new Z1(d23, zzo0.zza);
                                z13.zzb(this.d(f31));
                                z13.zze(zzo0.zzk);
                                z13.zzf(zzo0.zzb);
                                if(f31.zzg()) {
                                    z13.zzh(this.i.a(zzo0.zza, zzo0.zzn));
                                }
                                z13.zzo(0L);
                                z13.zzp(0L);
                                z13.zzn(0L);
                                z13.zzd(zzo0.zzc);
                                z13.zza(zzo0.zzj);
                                z13.zzc(zzo0.zzd);
                                z13.zzm(zzo0.zze);
                                z13.zzj(zzo0.zzf);
                                z13.zzb(zzo0.zzh);
                                z13.zzk(zzo0.zzr);
                                this.zzf().zza(z13);
                            }
                            if(f31.zzh() && !TextUtils.isEmpty(z13.zzy())) {
                                w10.zzc(((String)s.checkNotNull(z13.zzy())));
                            }
                            if(!TextUtils.isEmpty(z13.zzab())) {
                                w10.zzl(((String)s.checkNotNull(z13.zzab())));
                            }
                            List list0 = this.zzf().zzi(zzo0.zza);
                            for(int v20 = 0; v20 < list0.size(); ++v20) {
                                e2 e20 = f2.zze().zza(((E5)list0.get(v20)).c).zzb(((E5)list0.get(v20)).d);
                                this.zzp().u(e20, ((E5)list0.get(v20)).e);
                                w10.zza(e20);
                                if("_sid".equals(((E5)list0.get(v20)).c) && z13.zzs() != 0L) {
                                    A5 a50 = this.zzp();
                                    a50.getClass();
                                    if((TextUtils.isEmpty(zzo0.zzv) ? 0L : a50.b(zzo0.zzv.getBytes(Charset.forName("UTF-8")))) != z13.zzs()) {
                                        w10.zzr();
                                    }
                                }
                            }
                            try {
                                long v21 = this.zzf().zza(((X1)(((Q3)w10.zzah()))));
                            }
                            catch(IOException iOException0) {
                                this.zzj().zzg().zza("Data loss. Failed to insert raw event metadata. appId", P1.c(w10.zzt()), iOException0);
                                this.zzf().zzw();
                                goto label_307;
                            }
                            k k1 = this.zzf();
                            zzaz zzaz0 = v15.f;
                            if(zzaz0 == null) {
                            label_303:
                                z7 = false;
                            }
                            else {
                                Iterator iterator2 = zzaz0.iterator();
                                do {
                                    if(!iterator2.hasNext()) {
                                        if(!this.zzi().k(v15.a, v15.b) || this.zzf().zza(this.L(), v15.a, false, false, false, false, false).e >= ((long)this.zze().zzc(v15.a))) {
                                            goto label_303;
                                        }
                                        break;
                                    }
                                    Object object3 = iterator2.next();
                                }
                                while(!"_r".equals(((String)object3)));
                                z7 = true;
                            }
                            if(k1.zza(v15, v21, z7)) {
                                this.o = 0L;
                            }
                            this.zzf().zzw();
                            goto label_307;
                        }
                        goto label_311;
                    }
                    goto label_321;
                }
                goto label_326;
            }
            goto label_333;
        }
        catch(Throwable throwable0) {
            this.zzf().zzu();
            throw throwable0;
        }
    label_307:
        this.zzf().zzu();
        this.w();
        this.zzj().zzp().zza("Background event processing time, ms", ((long)((System.nanoTime() - v + 500000L) / 1000000L)));
        return;
        try {
        label_311:
            R1 r10 = this.zzj().zzg();
            U1 u10 = P1.c(s);
            String s5 = d22.zzk().c(s4);
            h h1 = this.zze();
            h1.getClass();
            r10.zza("Too many event names used, ignoring event. appId, name, supported count", u10, s5, h1.zza(s, g10, 500, 2000));
            this.zzq();
            H5.o(z52, s, 8, null, null, 0);
        }
        catch(Throwable throwable0) {
            this.zzf().zzu();
            throw throwable0;
        }
        this.zzf().zzu();
        return;
        try {
        label_321:
            if(v13 == 1L) {
                this.zzj().zzg().zza("Too many error events logged. appId, count", P1.c(s), p0.d);
            }
            this.zzf().zzw();
        }
        catch(Throwable throwable0) {
            this.zzf().zzu();
            throw throwable0;
        }
        this.zzf().zzu();
        return;
        try {
        label_326:
            if(v12 % 1000L == 1L) {
                this.zzj().zzg().zza("Data loss. Too many public events logged. appId, count", P1.c(s), p0.a);
            }
            this.zzq();
            H5.o(z52, s, 16, "_ev", zzbe1.zza, 0);
            this.zzf().zzw();
        }
        catch(Throwable throwable0) {
            this.zzf().zzu();
            throw throwable0;
        }
        this.zzf().zzu();
        return;
        try {
        label_333:
            if(v10 % 1000L == 1L) {
                this.zzj().zzg().zza("Data loss. Too many events logged. appId, count", P1.c(s), p0.b);
            }
            this.zzf().zzw();
        }
        catch(Throwable throwable0) {
            this.zzf().zzu();
            throw throwable0;
        }
        this.zzf().zzu();
    }

    public final void E(zzo zzo0) {
        ApplicationInfo applicationInfo0;
        boolean z2;
        PackageInfo packageInfo0;
        long v6;
        y y0;
        int v4;
        D2 d21;
        int v2;
        this.zzl().zzt();
        this.J();
        s.checkNotNull(zzo0);
        s.checkNotEmpty(zzo0.zza);
        if(!s5.H(zzo0)) {
            return;
        }
        Z1 z10 = this.zzf().zzd(zzo0.zza);
        if(z10 != null && TextUtils.isEmpty(z10.zzac()) && !TextUtils.isEmpty(zzo0.zzb)) {
            z10.zzc(0L);
            this.zzf().zza(z10);
            n2 n20 = this.zzi();
            n20.zzt();
            n20.h.remove(zzo0.zza);
        }
        if(!zzo0.zzh) {
            this.b(zzo0);
            return;
        }
        long v = zzo0.zzl == 0L ? ((i)this.zzb()).currentTimeMillis() : zzo0.zzl;
        D2 d20 = this.l;
        w w0 = d20.zzg();
        w0.zzt();
        w0.f = null;
        w0.g = 0L;
        int v1 = zzo0.zzm;
        if(v1 == 0 || v1 == 1) {
            v2 = v1;
        }
        else {
            this.zzj().zzu().zza("Incorrect app type, assuming installed app. appId, appType", P1.c(zzo0.zza), v1);
            v2 = 0;
        }
        this.zzf().zzp();
        try {
            E5 e50 = this.zzf().zze(zzo0.zza, "_npa");
            if(e50 == null || "auto".equals(e50.b)) {
                if(zzo0.zzq != null) {
                    zznb zznb0 = new zznb(v, ((long)(zzo0.zzq.booleanValue() ? 1L : 0L)), "_npa", "auto");
                    if(e50 == null || !e50.e.equals(zznb0.zzc)) {
                        this.n(zznb0, zzo0);
                    }
                }
                else if(e50 != null) {
                    this.q("_npa", zzo0);
                }
            }
            Z1 z11 = this.zzf().zzd(((String)s.checkNotNull(zzo0.zza)));
            if(z11 != null) {
                this.zzq();
                String s = z11.zzac();
                String s1 = z11.zzv();
                if(H5.y(zzo0.zzb, s, zzo0.zzp, s1)) {
                    this.zzj().zzu().zza("New GMP App Id passed in. Removing cached database data. appId", P1.c(z11.zzx()));
                    k k0 = this.zzf();
                    String s2 = z11.zzx();
                    k0.zzak();
                    k0.zzt();
                    s.checkNotEmpty(s2);
                    try {
                        SQLiteDatabase sQLiteDatabase0 = k0.a();
                        String[] arr_s = {s2};
                        int v3 = sQLiteDatabase0.delete("events", "app_id=?", arr_s) + sQLiteDatabase0.delete("user_attributes", "app_id=?", arr_s) + sQLiteDatabase0.delete("conditional_properties", "app_id=?", arr_s) + sQLiteDatabase0.delete("apps", "app_id=?", arr_s) + sQLiteDatabase0.delete("raw_events", "app_id=?", arr_s) + sQLiteDatabase0.delete("raw_events_metadata", "app_id=?", arr_s) + sQLiteDatabase0.delete("event_filters", "app_id=?", arr_s) + sQLiteDatabase0.delete("property_filters", "app_id=?", arr_s) + sQLiteDatabase0.delete("audience_filter_values", "app_id=?", arr_s) + sQLiteDatabase0.delete("consent_settings", "app_id=?", arr_s) + sQLiteDatabase0.delete("default_event_params", "app_id=?", arr_s) + sQLiteDatabase0.delete("trigger_uris", "app_id=?", arr_s);
                        if(v3 > 0) {
                            k0.zzj().zzp().zza("Deleted application data. app, records", s2, v3);
                        }
                    }
                    catch(SQLiteException sQLiteException0) {
                        k0.zzj().zzg().zza("Error deleting application data. appId, error", P1.c(s2), sQLiteException0);
                    }
                    z11 = null;
                }
            }
            if(z11 == null) {
                d21 = d20;
            }
            else {
                if(z11.zzc() == 0xFFFFFFFF80000000L) {
                    d21 = d20;
                    v4 = 0;
                }
                else {
                    d21 = d20;
                    v4 = z11.zzc() == zzo0.zzj ? 0 : 1;
                }
                String s3 = z11.zzaa();
                if((v4 | (z11.zzc() != 0xFFFFFFFF80000000L || s3 == null || s3.equals(zzo0.zzc) ? 0 : 1)) != 0) {
                    Bundle bundle0 = new Bundle();
                    bundle0.putString("_pv", s3);
                    this.j(new zzbe("_au", new zzaz(bundle0), "auto", v), zzo0);
                }
            }
            this.b(zzo0);
            if(v2 == 0) {
                y0 = this.zzf().zzd(zzo0.zza, "_f");
            }
            else {
                y0 = v2 == 1 ? this.zzf().zzd(zzo0.zza, "_v") : null;
            }
            if(y0 == null) {
                long v5 = (v / 3600000L + 1L) * 3600000L;
                if(v2 == 0) {
                    this.n(new zznb(v, v5, "_fot", "auto"), zzo0);
                    this.zzl().zzt();
                    j2 j20 = (j2)s.checkNotNull(this.k);
                    String s4 = zzo0.zza;
                    if(s4 != null && !s4.isEmpty()) {
                        j20.a.zzl().zzt();
                        boolean z = j20.a();
                        D2 d22 = j20.a;
                        if(z) {
                            i2 i20 = new i2(j20, s4);
                            d22.zzl().zzt();
                            Intent intent0 = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
                            v6 = v;
                            intent0.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
                            PackageManager packageManager0 = d22.zza().getPackageManager();
                            if(packageManager0 == null) {
                                d22.zzj().zzw().zza("Failed to obtain Package Manager to verify binding conditions for Install Referrer");
                            }
                            else {
                                List list0 = packageManager0.queryIntentServices(intent0, 0);
                                if(list0 == null || list0.isEmpty()) {
                                    d22.zzj().zzn().zza("Play Service for fetching Install Referrer is unavailable on device");
                                }
                                else {
                                    ServiceInfo serviceInfo0 = ((ResolveInfo)list0.get(0)).serviceInfo;
                                    if(serviceInfo0 != null) {
                                        if(serviceInfo0.name == null || !"com.android.vending".equals(serviceInfo0.packageName) || !j20.a()) {
                                            d22.zzj().zzu().zza("Play Store version 8.3.73 or higher required for Install Referrer");
                                        }
                                        else {
                                            Intent intent1 = new Intent(intent0);
                                            try {
                                                boolean z1 = a.getInstance().bindService(d22.zza(), intent1, i20, 1);
                                                d22.zzj().zzp().zza("Install Referrer Service is", (z1 ? "available" : "not available"));
                                                goto label_121;
                                            }
                                            catch(RuntimeException runtimeException0) {
                                            }
                                            d22.zzj().zzg().zza("Exception occurred while binding to Install Referrer Service", runtimeException0.getMessage());
                                        }
                                    }
                                }
                            }
                        }
                        else {
                            d22.zzj().zzn().zza("Install Referrer Reporter is not available");
                            v6 = v;
                        }
                    }
                    else {
                        v6 = v;
                        j20.a.zzj().zzw().zza("Install Referrer Reporter was called with invalid app package name");
                    }
                label_121:
                    this.zzl().zzt();
                    this.J();
                    Bundle bundle1 = new Bundle();
                    bundle1.putLong("_c", 1L);
                    bundle1.putLong("_r", 1L);
                    bundle1.putLong("_uwa", 0L);
                    bundle1.putLong("_pfo", 0L);
                    bundle1.putLong("_sys", 0L);
                    bundle1.putLong("_sysu", 0L);
                    bundle1.putLong("_et", 1L);
                    if(zzo0.zzo) {
                        bundle1.putLong("_dac", 1L);
                    }
                    String s5 = (String)s.checkNotNull(zzo0.zza);
                    k k1 = this.zzf();
                    s.checkNotEmpty(s5);
                    k1.zzt();
                    k1.zzak();
                    long v7 = k1.l(s5);
                    if(d21.zza().getPackageManager() == null) {
                        this.zzj().zzg().zza("PackageManager is null, first open report might be inaccurate. appId", P1.c(s5));
                    }
                    else {
                        try {
                            packageInfo0 = c.packageManager(d21.zza()).getPackageInfo(s5, 0);
                        }
                        catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
                            this.zzj().zzg().zza("Package info is null, first open report might be inaccurate. appId", P1.c(s5), packageManager$NameNotFoundException0);
                            packageInfo0 = null;
                        }
                        if(packageInfo0 != null) {
                            long v8 = packageInfo0.firstInstallTime;
                            if(v8 != 0L) {
                                if(v8 == packageInfo0.lastUpdateTime) {
                                    z2 = true;
                                }
                                else {
                                    if(!this.zze().zza(D.zzbk)) {
                                        bundle1.putLong("_uwa", 1L);
                                    }
                                    else if(v7 == 0L) {
                                        bundle1.putLong("_uwa", 1L);
                                    }
                                    z2 = false;
                                }
                                this.n(new zznb(v6, ((long)(z2 ? 1L : 0L)), "_fi", "auto"), zzo0);
                            }
                        }
                        try {
                            applicationInfo0 = c.packageManager(d21.zza()).getApplicationInfo(s5, 0);
                        }
                        catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException1) {
                            this.zzj().zzg().zza("Application info is null, first open report might be inaccurate. appId", P1.c(s5), packageManager$NameNotFoundException1);
                            applicationInfo0 = null;
                        }
                        if(applicationInfo0 != null) {
                            if((applicationInfo0.flags & 1) != 0) {
                                bundle1.putLong("_sys", 1L);
                            }
                            if((applicationInfo0.flags & 0x80) != 0) {
                                bundle1.putLong("_sysu", 1L);
                            }
                        }
                    }
                    if(v7 >= 0L) {
                        bundle1.putLong("_pfo", v7);
                    }
                    this.A(new zzbe("_f", new zzaz(bundle1), "auto", v6), zzo0);
                }
                else if(v2 == 1) {
                    this.n(new zznb(v, v5, "_fvt", "auto"), zzo0);
                    this.zzl().zzt();
                    this.J();
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("_c", 1L);
                    bundle2.putLong("_r", 1L);
                    bundle2.putLong("_et", 1L);
                    if(zzo0.zzo) {
                        bundle2.putLong("_dac", 1L);
                    }
                    this.A(new zzbe("_v", new zzaz(bundle2), "auto", v), zzo0);
                }
            }
            else if(zzo0.zzi) {
                this.A(new zzbe("_cd", new zzaz(new Bundle()), "auto", v), zzo0);
            }
            this.zzf().zzw();
        }
        catch(Throwable throwable0) {
            this.zzf().zzu();
            throw throwable0;
        }
        this.zzf().zzu();
    }

    public final t F(String s) {
        this.zzl().zzt();
        this.J();
        if(D5.zza()) {
            HashMap hashMap0 = this.C;
            t t0 = (t)hashMap0.get(s);
            if(t0 == null) {
                t0 = this.zzf().zzf(s);
                hashMap0.put(s, t0);
            }
            return t0;
        }
        return t.zza;
    }

    public final void G(zzo zzo0) {
        if(this.y != null) {
            ArrayList arrayList0 = new ArrayList();
            this.z = arrayList0;
            arrayList0.addAll(this.y);
        }
        k k0 = this.zzf();
        String s = (String)s.checkNotNull(zzo0.zza);
        s.checkNotEmpty(s);
        k0.zzt();
        k0.zzak();
        try {
            SQLiteDatabase sQLiteDatabase0 = k0.a();
            String[] arr_s = {s};
            int v = sQLiteDatabase0.delete("apps", "app_id=?", arr_s) + sQLiteDatabase0.delete("events", "app_id=?", arr_s) + sQLiteDatabase0.delete("user_attributes", "app_id=?", arr_s) + sQLiteDatabase0.delete("conditional_properties", "app_id=?", arr_s) + sQLiteDatabase0.delete("raw_events", "app_id=?", arr_s) + sQLiteDatabase0.delete("raw_events_metadata", "app_id=?", arr_s) + sQLiteDatabase0.delete("queue", "app_id=?", arr_s) + sQLiteDatabase0.delete("audience_filter_values", "app_id=?", arr_s) + sQLiteDatabase0.delete("main_event_params", "app_id=?", arr_s) + sQLiteDatabase0.delete("default_event_params", "app_id=?", arr_s) + sQLiteDatabase0.delete("trigger_uris", "app_id=?", arr_s);
            if(v > 0) {
                k0.zzj().zzp().zza("Reset analytics data. app, records", s, v);
            }
        }
        catch(SQLiteException sQLiteException0) {
            k0.zzj().zzg().zza("Error resetting analytics data. appId, error", P1.c(s), sQLiteException0);
        }
        if(zzo0.zzh) {
            this.E(zzo0);
        }
    }

    // 去混淆评级： 低(20)
    public static boolean H(zzo zzo0) {
        return !TextUtils.isEmpty(zzo0.zzb) || !TextUtils.isEmpty(zzo0.zzp);
    }

    public final void I() {
        this.zzl().zzt();
        this.J();
        if(!this.n) {
            this.n = true;
            this.zzl().zzt();
            D2 d20 = this.l;
            if(this.w == null || !this.w.isValid()) {
                File file0 = new File(d20.zza().getFilesDir(), "google_app_measurement.db");
                try {
                    FileChannel fileChannel0 = new RandomAccessFile(file0, "rw").getChannel();
                    this.x = fileChannel0;
                    FileLock fileLock0 = fileChannel0.tryLock();
                    this.w = fileLock0;
                    if(fileLock0 == null) {
                        this.zzj().zzg().zza("Storage concurrent data access panic");
                        return;
                    }
                    this.zzj().zzp().zza("Storage concurrent access okay");
                }
                catch(FileNotFoundException fileNotFoundException0) {
                    this.zzj().zzg().zza("Failed to acquire storage lock", fileNotFoundException0);
                    return;
                }
                catch(IOException iOException0) {
                    this.zzj().zzg().zza("Failed to access storage lock file", iOException0);
                    return;
                }
                catch(OverlappingFileLockException overlappingFileLockException0) {
                    this.zzj().zzu().zza("Storage lock already acquired", overlappingFileLockException0);
                    return;
                }
            }
            else {
                this.zzj().zzp().zza("Storage concurrent access okay");
            }
            FileChannel fileChannel1 = this.x;
            this.zzl().zzt();
            int v = 0;
            if(fileChannel1 == null || !fileChannel1.isOpen()) {
                this.zzj().zzg().zza("Bad channel to read from");
            }
            else {
                ByteBuffer byteBuffer0 = ByteBuffer.allocate(4);
                try {
                    fileChannel1.position(0L);
                    int v1 = fileChannel1.read(byteBuffer0);
                    if(v1 == 4) {
                        byteBuffer0.flip();
                        v = byteBuffer0.getInt();
                    }
                    else if(v1 != -1) {
                        this.zzj().zzu().zza("Unexpected data length. Bytes read", v1);
                    }
                    goto label_46;
                }
                catch(IOException iOException1) {
                }
                this.zzj().zzg().zza("Failed to read from channel", iOException1);
            }
        label_46:
            J1 j10 = d20.zzh();
            j10.zzu();
            int v2 = j10.e;
            this.zzl().zzt();
            if(v > v2) {
                this.zzj().zzg().zza("Panic: can\'t downgrade version. Previous, current version", v, v2);
                return;
            }
            if(v < v2) {
                FileChannel fileChannel2 = this.x;
                this.zzl().zzt();
                if(fileChannel2 != null && fileChannel2.isOpen()) {
                    ByteBuffer byteBuffer1 = ByteBuffer.allocate(4);
                    byteBuffer1.putInt(v2);
                    byteBuffer1.flip();
                    try {
                        fileChannel2.truncate(0L);
                        fileChannel2.write(byteBuffer1);
                        fileChannel2.force(true);
                        if(fileChannel2.size() != 4L) {
                            this.zzj().zzg().zza("Error writing to channel. Bytes written", fileChannel2.size());
                        }
                    }
                    catch(IOException iOException2) {
                        this.zzj().zzg().zza("Failed to write to channel", iOException2);
                        this.zzj().zzg().zza("Storage version upgrade failed. Previous, current version", v, v2);
                        return;
                    }
                    this.zzj().zzp().zza("Storage version upgraded. Previous, current version", v, v2);
                    return;
                }
                this.zzj().zzg().zza("Bad channel to read from");
                this.zzj().zzg().zza("Storage version upgrade failed. Previous, current version", v, v2);
            }
        }
    }

    public final void J() {
        if(!this.m) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    public final void K() {
        boolean z5;
        int v11;
        List list1;
        ArrayList arrayList0;
        int v8;
        com.google.android.gms.internal.measurement.U1 u10;
        String s1;
        long v;
        this.zzl().zzt();
        this.J();
        this.v = true;
        try {
            Boolean boolean0 = this.l.zzr().e;
            if(boolean0 != null) {
                if(!boolean0.booleanValue()) {
                    if(this.o <= 0L) {
                        this.zzl().zzt();
                        if(this.y == null) {
                            if(this.zzh().zzu()) {
                                v = ((i)this.zzb()).currentTimeMillis();
                                int v1 = this.zze().zzb(null, D.zzas);
                                this.zze();
                                long v2 = h.zzh();
                                for(int v3 = 0; v3 < v1 && this.u(v - v2); ++v3) {
                                }
                                if(u6.zza()) {
                                    this.zzl().zzt();
                                    for(Object object0: this.q) {
                                        String s = (String)object0;
                                        if(u6.zza() && this.zze().zze(s, D.zzce)) {
                                            this.zzj().zzc().zza("Notifying app that trigger URIs are available. App ID", s);
                                            Intent intent0 = new Intent();
                                            intent0.setAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                                            intent0.setPackage(s);
                                            this.l.zza().sendBroadcast(intent0);
                                        }
                                    }
                                    this.q.clear();
                                }
                                long v4 = this.i.zzc.zza();
                                if(v4 != 0L) {
                                    this.zzj().zzc().zza("Uploading events. Elapsed time since last upload attempt (ms)", Math.abs(v - v4));
                                }
                                s1 = this.zzf().f_();
                                if(TextUtils.isEmpty(s1)) {
                                    goto label_166;
                                }
                                else {
                                    if(this.A == -1L) {
                                        this.A = this.zzf().b_();
                                    }
                                    int v5 = this.zze().zzb(s1, D.zzg);
                                    int v6 = Math.max(0, this.zze().zzb(s1, D.zzh));
                                    List list0 = this.zzf().zza(s1, v5, v6);
                                    if(!list0.isEmpty()) {
                                        if(this.y(s1).zzg()) {
                                            String s2 = null;
                                            for(Object object1: list0) {
                                                X1 x10 = (X1)((Pair)object1).first;
                                                if(!x10.zzal().isEmpty()) {
                                                    s2 = x10.zzal();
                                                    break;
                                                }
                                            }
                                            if(s2 != null) {
                                                int v7 = 0;
                                                while(v7 < list0.size()) {
                                                    X1 x11 = (X1)((Pair)list0.get(v7)).first;
                                                    if(x11.zzal().isEmpty() || x11.zzal().equals(s2)) {
                                                        ++v7;
                                                    }
                                                    else {
                                                        list0 = list0.subList(0, v7);
                                                        if(true) {
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        u10 = V1.zzb();
                                        v8 = list0.size();
                                        arrayList0 = new ArrayList(list0.size());
                                        int v9 = !this.zze().zzi(s1) || !this.y(s1).zzg() ? 0 : 1;
                                        boolean z = this.y(s1).zzg();
                                        boolean z1 = this.y(s1).zzh();
                                        boolean z2 = !G6.zza() || !this.zze().zze(s1, D.zzbr) ? false : true;
                                        int v10 = 0;
                                        while(v10 < v8) {
                                            com.google.android.gms.internal.measurement.W1 w10 = (com.google.android.gms.internal.measurement.W1)((X1)((Pair)list0.get(v10)).first).zzby();
                                            arrayList0.add(((Long)((Pair)list0.get(v10)).second));
                                            this.zze();
                                            w10.zzl(84002L).zzk(v).zzd(false);
                                            if(v9 == 0) {
                                                w10.zzj();
                                            }
                                            if(!z) {
                                                w10.zzq();
                                                w10.zzm();
                                            }
                                            if(!z1) {
                                                w10.zzg();
                                            }
                                            this.h(w10, s1);
                                            if(!z2) {
                                                w10.zzr();
                                            }
                                            if(!com.google.android.gms.internal.measurement.x5.zza() || !this.zze().zza(D.zzcr)) {
                                                list1 = list0;
                                                v11 = v9;
                                            }
                                            else {
                                                String s3 = w10.zzz();
                                                if(TextUtils.isEmpty(s3) || s3.equals("00000000-0000-0000-0000-000000000000")) {
                                                    ArrayList arrayList1 = new ArrayList(w10.zzaa());
                                                    boolean z3 = false;
                                                    boolean z4 = false;
                                                    Iterator iterator2 = arrayList1.iterator();
                                                    while(iterator2.hasNext()) {
                                                        Object object2 = iterator2.next();
                                                        O1 o10 = (O1)object2;
                                                        if("_fx".equals(o10.zzg())) {
                                                            iterator2.remove();
                                                            z3 = true;
                                                            z4 = true;
                                                        }
                                                        else if("_f".equals(o10.zzg())) {
                                                            z4 = true;
                                                        }
                                                    }
                                                    list1 = list0;
                                                    v11 = v9;
                                                    if(z3) {
                                                        w10.zzk();
                                                        w10.zzb(arrayList1);
                                                    }
                                                    if(z4) {
                                                        String s4 = w10.zzt();
                                                        Z1 z10 = this.zzf().zzd(s4);
                                                        if(z10 != null) {
                                                            z10.zzd(true);
                                                            if(z10.zzam()) {
                                                                this.zzf().zza(z10);
                                                            }
                                                        }
                                                    }
                                                }
                                                else {
                                                    list1 = list0;
                                                    v11 = v9;
                                                }
                                                if(w10.zzc() == 0) {
                                                    z5 = z;
                                                    goto label_134;
                                                }
                                            }
                                            if(this.zze().zze(s1, D.zzbe)) {
                                                byte[] arr_b = ((X1)(((Q3)w10.zzah()))).zzbv();
                                                z5 = z;
                                                w10.zza(this.zzp().b(arr_b));
                                            }
                                            else {
                                                z5 = z;
                                            }
                                            u10.zza(w10);
                                        label_134:
                                            ++v10;
                                            z = z5;
                                            list0 = list1;
                                            v9 = v11;
                                        }
                                        if(com.google.android.gms.internal.measurement.x5.zza() && this.zze().zza(D.zzcr) && u10.zza() == 0) {
                                            this.t(arrayList0);
                                            this.r(false, 204, null, null);
                                            goto label_142;
                                        }
                                        goto label_145;
                                    }
                                }
                                goto label_174;
                            }
                            goto label_177;
                        }
                        goto label_182;
                    }
                    goto label_186;
                }
                goto label_190;
            }
            goto label_194;
        }
        catch(Throwable throwable0) {
            this.v = false;
            this.v();
            throw throwable0;
        }
    label_142:
        this.v = false;
        this.v();
        return;
        try {
        label_145:
            String s5 = this.zzj().g(2) ? this.zzp().j(((V1)(((Q3)u10.zzah())))) : null;
            this.zzp();
            byte[] arr_b1 = ((V1)(((Q3)u10.zzah()))).zzbv();
            t5 t50 = this.j.zzb(s1);
            try {
                this.t(arrayList0);
                this.i.zzd.zza(v);
                String s6 = v8 <= 0 ? "?" : u10.zza(0).zzx();
                this.zzj().zzp().zza("Uploading data. app, uncompressed size, data", s6, ((int)arr_b1.length), s5);
                this.u = true;
                W1 w11 = this.zzh();
                URL uRL0 = new URL(t50.zza());
                u5 u50 = new u5(this, s1);
                w11.zzt();
                w11.zzak();
                s.checkNotNull(uRL0);
                s.checkNotNull(arr_b1);
                s.checkNotNull(u50);
                w11.zzl().zza(new a2(w11, s1, uRL0, arr_b1, t50.zzb(), u50));
            }
            catch(MalformedURLException unused_ex) {
                this.zzj().zzg().zza("Failed to parse upload URL. Not uploading. appId", P1.c(s1), t50.zza());
            }
            goto label_174;
        label_166:
            this.A = -1L;
            k k0 = this.zzf();
            this.zze();
            String s7 = k0.zza(v - h.zzh());
            if(!TextUtils.isEmpty(s7)) {
                Z1 z11 = this.zzf().zzd(s7);
                if(z11 != null) {
                    this.B(z11);
                }
            }
        }
        catch(Throwable throwable0) {
            this.v = false;
            this.v();
            throw throwable0;
        }
    label_174:
        this.v = false;
        this.v();
        return;
        try {
        label_177:
            this.zzj().zzp().zza("Network not connected, ignoring upload request");
            this.w();
        }
        catch(Throwable throwable0) {
            this.v = false;
            this.v();
            throw throwable0;
        }
        this.v = false;
        this.v();
        return;
        try {
        label_182:
            this.zzj().zzp().zza("Uploading requested multiple times");
        }
        catch(Throwable throwable0) {
            this.v = false;
            this.v();
            throw throwable0;
        }
        this.v = false;
        this.v();
        return;
        try {
        label_186:
            this.w();
        }
        catch(Throwable throwable0) {
            this.v = false;
            this.v();
            throw throwable0;
        }
        this.v = false;
        this.v();
        return;
        try {
        label_190:
            this.zzj().zzg().zza("Upload called in the client side when service should be used");
        }
        catch(Throwable throwable0) {
            this.v = false;
            this.v();
            throw throwable0;
        }
        this.v = false;
        this.v();
        return;
        try {
        label_194:
            this.zzj().zzu().zza("Upload data called on the client side before use of service was decided");
        }
        catch(Throwable throwable0) {
            this.v = false;
            this.v();
            throw throwable0;
        }
        this.v = false;
        this.v();
    }

    public final long L() {
        long v = ((i)this.zzb()).currentTimeMillis();
        S4 s40 = this.i;
        s40.zzak();
        s40.zzt();
        long v1 = s40.zze.zza();
        if(v1 == 0L) {
            v1 = ((long)s40.zzq().P().nextInt(86400000)) + 1L;
            s40.zze.zza(v1);
        }
        return (v + v1) / 1000L / 60L / 60L / 24L;
    }

    public final Y1 M() {
        Y1 y10 = this.d;
        if(y10 == null) {
            throw new IllegalStateException("Network broadcast receiver not created");
        }
        return y10;
    }

    public final t a(String s, t t0, f3 f30, com.google.android.gms.measurement.internal.i i0) {
        int v = 90;
        if(D5.zza()) {
            if(this.zzi().h(s) == null) {
                if(t0.zzc() == Boolean.FALSE) {
                    v = t0.zza();
                    i0.zza(zzif.zza.zzc, v);
                    return new t(Boolean.FALSE, v, Boolean.TRUE, "-");
                }
                i0.zza(zzif.zza.zzc, zzak.zzi);
                return new t(Boolean.FALSE, 90, Boolean.TRUE, "-");
            }
            Boolean boolean0 = t0.zzc();
            n2 n20 = this.a;
            if(boolean0 == null) {
                zzif.zza zzif$zza0 = zzif.zza.zzc;
                n20.zzt();
                n20.o(s);
                t1 t10 = n20.h(s);
                zzif.zza zzif$zza1 = null;
                if(t10 != null) {
                    for(Object object0: t10.zze()) {
                        r1 r10 = (r1)object0;
                        if(zzif$zza0 == n2.c(r10.zzc())) {
                            zzif$zza1 = n2.c(r10.zzb());
                            break;
                        }
                        if(false) {
                            break;
                        }
                    }
                }
                if(zzif$zza1 == zzif.zza.zza && f30.zzc() != null) {
                    boolean0 = f30.zzc();
                    i0.zza(zzif.zza.zzc, zzak.zzc);
                }
                if(boolean0 == null) {
                    boolean0 = Boolean.valueOf(n20.i(s, zzif.zza.zzc));
                    i0.zza(zzif.zza.zzc, zzak.zzb);
                }
            }
            else {
                v = t0.zza();
                i0.zza(zzif.zza.zzc, v);
            }
            s.checkNotNull(boolean0);
            n20.zzt();
            n20.o(s);
            t1 t11 = n20.h(s);
            boolean z = t11 == null || !t11.zzg() || t11.zzf();
            n2 n21 = this.zzi();
            n21.zzt();
            n21.o(s);
            TreeSet treeSet0 = new TreeSet();
            t1 t12 = n21.h(s);
            if(t12 != null) {
                for(Object object1: t12.zzc()) {
                    treeSet0.add(((s1)object1).zzb());
                }
            }
            if(boolean0.booleanValue() && !treeSet0.isEmpty()) {
                String s1 = z ? TextUtils.join("", treeSet0) : "";
                return new t(Boolean.TRUE, v, Boolean.valueOf(z), s1);
            }
            return new t(Boolean.FALSE, v, Boolean.valueOf(z), "-");
        }
        return t.zza;
    }

    public final Z1 b(zzo zzo0) {
        this.zzl().zzt();
        this.J();
        s.checkNotNull(zzo0);
        s.checkNotEmpty(zzo0.zza);
        if(!zzo0.zzu.isEmpty()) {
            r5 r50 = new r5(this, zzo0.zzu);
            this.D.put(zzo0.zza, r50);
        }
        Z1 z10 = this.zzf().zzd(zzo0.zza);
        f3 f30 = this.y(zzo0.zza).zza(f3.zza(zzo0.zzt));
        String s = f30.zzg() ? this.i.a(zzo0.zza, zzo0.zzn) : "";
        if(z10 == null) {
            z10 = new Z1(this.l, zzo0.zza);
            if(f30.zzh()) {
                z10.zzb(this.d(f30));
            }
            if(f30.zzg()) {
                z10.zzh(s);
            }
        }
        else if(f30.zzg() && s != null && !s.equals(z10.zzae())) {
            z10.zzh(s);
            if(zzo0.zzn) {
                S4 s40 = this.i;
                s40.getClass();
                if(!"00000000-0000-0000-0000-000000000000".equals((f30.zzg() ? s40.b(zzo0.zza) : new Pair("", Boolean.FALSE)).first)) {
                    z10.zzb(this.d(f30));
                    if(this.zzf().zze(zzo0.zza, "_id") != null && this.zzf().zze(zzo0.zza, "_lair") == null) {
                        long v = ((i)this.zzb()).currentTimeMillis();
                        E5 e50 = new E5(zzo0.zza, "auto", "_lair", v, 1L);
                        this.zzf().zza(e50);
                    }
                }
            }
        }
        else if(TextUtils.isEmpty(z10.zzy()) && f30.zzh()) {
            z10.zzb(this.d(f30));
        }
        z10.zzf(zzo0.zzb);
        z10.zza(zzo0.zzp);
        if(!TextUtils.isEmpty(zzo0.zzk)) {
            z10.zze(zzo0.zzk);
        }
        long v1 = zzo0.zze;
        if(v1 != 0L) {
            z10.zzm(v1);
        }
        if(!TextUtils.isEmpty(zzo0.zzc)) {
            z10.zzd(zzo0.zzc);
        }
        z10.zza(zzo0.zzj);
        String s1 = zzo0.zzd;
        if(s1 != null) {
            z10.zzc(s1);
        }
        z10.zzj(zzo0.zzf);
        z10.zzb(zzo0.zzh);
        if(!TextUtils.isEmpty(zzo0.zzg)) {
            z10.zzg(zzo0.zzg);
        }
        z10.zza(zzo0.zzn);
        z10.zza(zzo0.zzq);
        z10.zzk(zzo0.zzr);
        if(G6.zza() && (this.zze().zza(D.zzbp) || this.zze().zze(zzo0.zza, D.zzbr))) {
            z10.zzi(zzo0.zzv);
        }
        if(I5.zza() && this.zze().zza(D.zzbo)) {
            z10.zza(zzo0.zzs);
        }
        else if(I5.zza() && this.zze().zza(D.zzbn)) {
            z10.zza(null);
        }
        if(O6.zza() && this.zze().zza(D.zzbs)) {
            z10.zzc(zzo0.zzw);
            if(this.zze().zza(D.zzbt)) {
                z10.zzj(zzo0.zzac);
            }
        }
        if(u6.zza() && this.zze().zza(D.zzce)) {
            z10.zza(zzo0.zzaa);
        }
        z10.zzr(zzo0.zzx);
        if(z10.zzam()) {
            this.zzf().zza(z10);
        }
        return z10;
    }

    public final Boolean c(Z1 z10) {
        try {
            long v = z10.zzc();
            D2 d20 = this.l;
            if(Long.compare(v, 0xFFFFFFFF80000000L) != 0) {
                int v1 = c.packageManager(d20.zza()).getPackageInfo(z10.zzx(), 0).versionCode;
                return z10.zzc() == ((long)v1);
            }
            String s = c.packageManager(d20.zza()).getPackageInfo(z10.zzx(), 0).versionName;
            String s1 = z10.zzaa();
            return s1 == null || !s1.equals(s) ? false : true;
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
            return null;
        }
    }

    public final String d(f3 f30) {
        if(f30.zzh()) {
            byte[] arr_b = new byte[16];
            this.zzq().P().nextBytes(arr_b);
            return String.format(Locale.US, "%032x", new BigInteger(1, arr_b));
        }
        return null;
    }

    public static void e(N1 n10, int v, String s) {
        List list0 = n10.zzf();
        for(int v1 = 0; v1 < list0.size(); ++v1) {
            if("_err".equals(((S1)list0.get(v1)).zzg())) {
                return;
            }
        }
        S1 s10 = (S1)(((Q3)S1.zze().zza("_err").zza(((long)v)).zzah()));
        S1 s11 = (S1)(((Q3)S1.zze().zza("_ev").zzb(s).zzah()));
        n10.zza(s10).zza(s11);
    }

    public static void f(N1 n10, String s) {
        List list0 = n10.zzf();
        for(int v = 0; v < list0.size(); ++v) {
            if(s.equals(((S1)list0.get(v)).zzg())) {
                n10.zza(v);
                return;
            }
        }
    }

    public final void g(com.google.android.gms.internal.measurement.W1 w10, long v, boolean z) {
        E5 e51;
        E5 e50 = this.zzf().zze(w10.zzt(), (z ? "_se" : "_lte"));
        if(e50 == null) {
            e51 = new E5(w10.zzt(), "auto", (z ? "_se" : "_lte"), ((i)this.zzb()).currentTimeMillis(), v);
        }
        else {
            Object object0 = e50.e;
            e51 = object0 == null ? new E5(w10.zzt(), "auto", (z ? "_se" : "_lte"), ((i)this.zzb()).currentTimeMillis(), v) : new E5(w10.zzt(), "auto", (z ? "_se" : "_lte"), ((i)this.zzb()).currentTimeMillis(), ((long)(((long)(((Long)object0))) + v)));
        }
        e2 e20 = f2.zze().zza((z ? "_se" : "_lte")).zzb(((i)this.zzb()).currentTimeMillis());
        Object object1 = e51.e;
        f2 f20 = (f2)(((Q3)e20.zza(((long)(((Long)object1)))).zzah()));
        int v1 = A5.a(w10, (z ? "_se" : "_lte"));
        if(v1 >= 0) {
            w10.zza(v1, f20);
        }
        else {
            w10.zza(f20);
        }
        if(v > 0L) {
            this.zzf().zza(e51);
            this.zzj().zzp().zza("Updated engagement user property. scope, value", (z ? "session-scoped" : "lifetime"), object1);
        }
    }

    public final void h(com.google.android.gms.internal.measurement.W1 w10, String s) {
        n2 n20 = this.zzi();
        n20.zzt();
        n20.o(s);
        Set set0 = (Set)n20.e.get(s);
        if(set0 != null) {
            w10.zzd(set0);
        }
        n2 n21 = this.zzi();
        n21.zzt();
        n21.o(s);
        if(n21.e.get(s) != null && (((Set)n21.e.get(s)).contains("device_model") || ((Set)n21.e.get(s)).contains("device_info"))) {
            w10.zzi();
        }
        if(this.zzi().n(s)) {
            if(this.zze().zze(s, D.zzbu)) {
                String s1 = w10.zzy();
                if(!TextUtils.isEmpty(s1)) {
                    int v = s1.indexOf(".");
                    if(v != -1) {
                        w10.zzo(s1.substring(0, v));
                    }
                }
            }
            else {
                w10.zzn();
            }
        }
        n2 n22 = this.zzi();
        n22.zzt();
        n22.o(s);
        if(n22.e.get(s) != null && ((Set)n22.e.get(s)).contains("user_id")) {
            int v1 = A5.a(w10, "_id");
            if(v1 != -1) {
                w10.zzc(v1);
            }
        }
        n2 n23 = this.zzi();
        n23.zzt();
        n23.o(s);
        if(n23.e.get(s) != null && ((Set)n23.e.get(s)).contains("google_signals")) {
            w10.zzj();
        }
        if(this.zzi().m(s)) {
            w10.zzg();
            HashMap hashMap0 = this.D;
            r5 r50 = (r5)hashMap0.get(s);
            if(r50 == null) {
                r50 = new r5(this, this.zzq().zzp());
                hashMap0.put(s, r50);
            }
            else {
                long v2 = this.zze().zzc(s, D.zzau);
                long v3 = ((i)this.zzb()).elapsedRealtime();
                if(v2 + r50.b < v3) {
                    r50 = new r5(this, this.zzq().zzp());
                    hashMap0.put(s, r50);
                }
            }
            w10.zzk(r50.a);
        }
        n2 n24 = this.zzi();
        n24.zzt();
        n24.o(s);
        if(n24.e.get(s) != null && ((Set)n24.e.get(s)).contains("enhanced_user_id")) {
            w10.zzr();
        }
    }

    public final void i(zzae zzae0, zzo zzo0) {
        s.checkNotNull(zzae0);
        s.checkNotEmpty(zzae0.zza);
        s.checkNotNull(zzae0.zzc);
        s.checkNotEmpty(zzae0.zzc.zza);
        this.zzl().zzt();
        this.J();
        if(!s5.H(zzo0)) {
            return;
        }
        if(!zzo0.zzh) {
            this.b(zzo0);
            return;
        }
        this.zzf().zzp();
        try {
            this.b(zzo0);
            String s = (String)s.checkNotNull(zzae0.zza);
            zzae zzae1 = this.zzf().zzc(s, zzae0.zzc.zza);
            D2 d20 = this.l;
            if(zzae1 == null) {
                this.zzj().zzu().zza("Conditional user property doesn\'t exist", P1.c(zzae0.zza), d20.zzk().g(zzae0.zzc.zza));
            }
            else {
                this.zzj().zzc().zza("Removing conditional user property", zzae0.zza, d20.zzk().g(zzae0.zzc.zza));
                this.zzf().zza(s, zzae0.zzc.zza);
                if(zzae1.zze) {
                    this.zzf().zzh(s, zzae0.zzc.zza);
                }
                zzbe zzbe0 = zzae0.zzk;
                if(zzbe0 != null) {
                    Bundle bundle0 = zzbe0.zzb == null ? null : zzbe0.zzb.zzb();
                    this.D(((zzbe)s.checkNotNull(this.zzq().i(((zzbe)s.checkNotNull(zzae0.zzk)).zza, bundle0, zzae1.zzb, zzae0.zzk.zzd, true))), zzo0);
                }
            }
            this.zzf().zzw();
        }
        catch(Throwable throwable0) {
            this.zzf().zzu();
            throw throwable0;
        }
        this.zzf().zzu();
    }

    public final void j(zzbe zzbe0, zzo zzo0) {
        List list3;
        List list2;
        D2 d20;
        List list1;
        zzbe zzbe2;
        s.checkNotNull(zzo0);
        s.checkNotEmpty(zzo0.zza);
        this.zzl().zzt();
        this.J();
        String s = zzo0.zza;
        long v = zzbe0.zzd;
        T1 t10 = T1.zza(zzbe0);
        this.zzl().zzt();
        H5.zza((this.E == null || (this.F == null || !this.F.equals(s)) ? null : this.E), t10.zzb, false);
        zzbe zzbe1 = t10.zza();
        this.zzp();
        s.checkNotNull(zzbe1);
        s.checkNotNull(zzo0);
        if(TextUtils.isEmpty(zzo0.zzb) && TextUtils.isEmpty(zzo0.zzp)) {
            return;
        }
        if(!zzo0.zzh) {
            this.b(zzo0);
            return;
        }
        List list0 = zzo0.zzs;
        if(list0 == null) {
            zzbe2 = zzbe1;
        }
        else {
            if(list0.contains(zzbe1.zza)) {
                Bundle bundle0 = zzbe1.zzb.zzb();
                bundle0.putLong("ga_safelisted", 1L);
                zzaz zzaz0 = new zzaz(bundle0);
                zzbe2 = new zzbe(zzbe1.zza, zzaz0, zzbe1.zzc, zzbe1.zzd);
                goto label_29;
            }
            this.zzj().zzc().zza("Dropping non-safelisted event. appId, event name, origin", s, zzbe1.zza, zzbe1.zzc);
            return;
        }
    label_29:
        this.zzf().zzp();
        try {
            k k0 = this.zzf();
            s.checkNotEmpty(s);
            k0.zzt();
            k0.zzak();
            int v1 = Long.compare(v, 0L);
            if(v1 < 0) {
                k0.zzj().zzu().zza("Invalid time querying timed out conditional properties", P1.c(s), v);
                list1 = Collections.emptyList();
            }
            else {
                list1 = k0.zza("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{s, String.valueOf(v)});
            }
            Iterator iterator0 = list1.iterator();
            while(true) {
                boolean z = iterator0.hasNext();
                d20 = this.l;
                if(!z) {
                    break;
                }
                Object object0 = iterator0.next();
                zzae zzae0 = (zzae)object0;
                if(zzae0 != null) {
                    this.zzj().zzp().zza("User property timed out", zzae0.zza, d20.zzk().g(zzae0.zzc.zza), zzae0.zzc.zza());
                    if(zzae0.zzg != null) {
                        this.D(new zzbe(zzae0.zzg, v), zzo0);
                    }
                    this.zzf().zza(s, zzae0.zzc.zza);
                }
            }
            k k1 = this.zzf();
            s.checkNotEmpty(s);
            k1.zzt();
            k1.zzak();
            if(v1 < 0) {
                k1.zzj().zzu().zza("Invalid time querying expired conditional properties", P1.c(s), v);
                list2 = Collections.emptyList();
            }
            else {
                list2 = k1.zza("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{s, String.valueOf(v)});
            }
            ArrayList arrayList0 = new ArrayList(list2.size());
            for(Object object1: list2) {
                zzae zzae1 = (zzae)object1;
                if(zzae1 != null) {
                    this.zzj().zzp().zza("User property expired", zzae1.zza, d20.zzk().g(zzae1.zzc.zza), zzae1.zzc.zza());
                    this.zzf().zzh(s, zzae1.zzc.zza);
                    zzbe zzbe3 = zzae1.zzk;
                    if(zzbe3 != null) {
                        arrayList0.add(zzbe3);
                    }
                    this.zzf().zza(s, zzae1.zzc.zza);
                }
            }
            int v2 = arrayList0.size();
            int v3 = 0;
            while(v3 < v2) {
                Object object2 = arrayList0.get(v3);
                ++v3;
                this.D(new zzbe(((zzbe)object2), v), zzo0);
            }
            k k2 = this.zzf();
            String s1 = zzbe2.zza;
            s.checkNotEmpty(s);
            s.checkNotEmpty(s1);
            k2.zzt();
            k2.zzak();
            if(v1 < 0) {
                k2.zzj().zzu().zza("Invalid time querying triggered conditional properties", P1.c(s), k2.zzi().c(s1), v);
                list3 = Collections.emptyList();
            }
            else {
                list3 = k2.zza("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{s, s1, String.valueOf(v)});
            }
            ArrayList arrayList1 = new ArrayList(list3.size());
            for(Object object3: list3) {
                zzae zzae2 = (zzae)object3;
                if(zzae2 != null) {
                    zznb zznb0 = zzae2.zzc;
                    String s2 = (String)s.checkNotNull(zzae2.zza);
                    String s3 = zzae2.zzb;
                    Object object4 = s.checkNotNull(zznb0.zza());
                    E5 e50 = new E5(s2, s3, zznb0.zza, v, object4);
                    Object object5 = e50.e;
                    String s4 = e50.c;
                    if(this.zzf().zza(e50)) {
                        this.zzj().zzp().zza("User property triggered", zzae2.zza, d20.zzk().g(s4), object5);
                    }
                    else {
                        this.zzj().zzg().zza("Too many active user properties, ignoring", P1.c(zzae2.zza), d20.zzk().g(s4), object5);
                    }
                    zzbe zzbe4 = zzae2.zzi;
                    if(zzbe4 != null) {
                        arrayList1.add(zzbe4);
                    }
                    zzae2.zzc = new zznb(e50);
                    zzae2.zze = true;
                    this.zzf().zza(zzae2);
                }
            }
            this.D(zzbe2, zzo0);
            int v4 = arrayList1.size();
            int v5 = 0;
            while(v5 < v4) {
                Object object6 = arrayList1.get(v5);
                ++v5;
                this.D(new zzbe(((zzbe)object6), v), zzo0);
            }
            this.zzf().zzw();
        }
        catch(Throwable throwable0) {
            this.zzf().zzu();
            throw throwable0;
        }
        this.zzf().zzu();
    }

    public final void k(zzbe zzbe0, String s) {
        int v;
        String s1;
        Z1 z10 = this.zzf().zzd(s);
        if(z10 != null && !TextUtils.isEmpty(z10.zzaa())) {
            Boolean boolean0 = this.c(z10);
            if(boolean0 != null) {
                if(!boolean0.booleanValue()) {
                    this.zzj().zzg().zza("App version does not match; dropping event. appId", P1.c(s));
                    return;
                }
            }
            else if(!"_ui".equals(zzbe0.zza)) {
                this.zzj().zzu().zza("Could not find package. appId", P1.c(s));
            }
            f3 f30 = this.y(s);
            if(!D5.zza() || !this.zze().zza(D.zzcm)) {
                s1 = "";
                v = 100;
            }
            else {
                s1 = this.F(s).zzf();
                v = f30.zza();
            }
            this.A(zzbe0, new zzo(s, z10.zzac(), z10.zzaa(), z10.zzc(), z10.zzz(), z10.zzo(), z10.zzl(), null, z10.zzal(), false, z10.zzab(), z10.zzb(), 0L, 0, z10.zzak(), false, z10.zzv(), z10.zzu(), z10.zzm(), z10.zzah(), f30.zze(), "", null, z10.zzan(), z10.zzt(), v, s1, z10.zza(), z10.zzd(), z10.zzag()));
            return;
        }
        this.zzj().zzc().zza("No app data available; dropping event", s);
    }

    public final void l(Z1 z10, com.google.android.gms.internal.measurement.W1 w10) {
        int v;
        this.zzl().zzt();
        this.J();
        com.google.android.gms.measurement.internal.i i0 = com.google.android.gms.measurement.internal.i.zza(w10.zzv());
        String s = z10.zzx();
        this.zzl().zzt();
        this.J();
        if(D5.zza()) {
            f3 f30 = this.y(s);
            if(D5.zza() && this.zze().zza(D.zzco)) {
                w10.zzg(f30.zzf());
            }
            if(f30.zzc() == null) {
                i0.zza(zzif.zza.zza, zzak.zzi);
            }
            else {
                i0.zza(zzif.zza.zza, f30.zza());
            }
            if(f30.zzd() == null) {
                i0.zza(zzif.zza.zzb, zzak.zzi);
            }
            else {
                i0.zza(zzif.zza.zzb, f30.zza());
            }
        }
        String s1 = z10.zzx();
        this.zzl().zzt();
        this.J();
        if(D5.zza()) {
            t t0 = this.a(s1, this.F(s1), this.y(s1), i0);
            w10.zzb(((Boolean)s.checkNotNull(t0.zzd())).booleanValue());
            if(!TextUtils.isEmpty(t0.zze())) {
                w10.zzh(t0.zze());
            }
        }
        this.zzl().zzt();
        this.J();
        boolean z = D5.zza();
        n2 n20 = this.a;
        boolean z1 = true;
        if(z) {
            f2 f20 = null;
            for(Object object0: w10.zzab()) {
                f2 f21 = (f2)object0;
                if("_npa".equals(f21.zzg())) {
                    f20 = f21;
                    break;
                }
            }
            if(f20 != null) {
                zzif.zza zzif$zza0 = zzif.zza.zzd;
                if(i0.zza(zzif$zza0) == zzak.zza) {
                    if(!T6.zza() || !this.zze().zza(D.zzcx)) {
                    label_54:
                        Boolean boolean0 = z10.zzu();
                        if(boolean0 == null || boolean0 == Boolean.TRUE && f20.zzc() != 1L || boolean0 == Boolean.FALSE && f20.zzc() != 0L) {
                            i0.zza(zzif$zza0, zzak.zzf);
                        }
                        else {
                            i0.zza(zzif$zza0, zzak.zzd);
                        }
                    }
                    else {
                        E5 e50 = this.zzf().zze(z10.zzx(), "_npa");
                        if(e50 == null) {
                            goto label_54;
                        }
                        else {
                            String s2 = e50.b;
                            if("tcf".equals(s2)) {
                                i0.zza(zzif$zza0, zzak.zzh);
                            }
                            else if("app".equals(s2)) {
                                i0.zza(zzif$zza0, zzak.zzf);
                            }
                            else {
                                i0.zza(zzif$zza0, zzak.zzd);
                            }
                        }
                    }
                }
            }
            else if(D5.zza() && this.zze().zza(D.zzcp)) {
                if(n20.h(z10.zzx()) == null) {
                    i0.zza(zzif.zza.zzd, zzak.zzi);
                    v = 1;
                }
                else {
                    v = !n20.i(z10.zzx(), zzif.zza.zzd);
                    i0.zza(zzif.zza.zzd, zzak.zzb);
                }
                w10.zza(((f2)(((Q3)f2.zze().zza("_npa").zzb(((i)this.zzb()).currentTimeMillis()).zza(((long)v)).zzah()))));
            }
        }
        w10.zzf(i0.toString());
        if(T6.zza() && this.zze().zza(D.zzcx)) {
            String s3 = z10.zzx();
            n20.zzt();
            n20.o(s3);
            t1 t10 = n20.h(s3);
            if(t10 != null && t10.zzg() && !t10.zzf()) {
                z1 = false;
            }
            List list0 = w10.zzaa();
            for(int v2 = 0; v2 < list0.size(); ++v2) {
                if("_tcf".equals(((O1)list0.get(v2)).zzg())) {
                    N1 n10 = (N1)((O1)list0.get(v2)).zzby();
                    List list1 = n10.zzf();
                    for(int v1 = 0; v1 < list1.size(); ++v1) {
                        if("_tcfd".equals(((S1)list1.get(v1)).zzg())) {
                            String s4 = i5.zza(((S1)list1.get(v1)).zzh(), z1);
                            n10.zza(v1, S1.zze().zza("_tcfd").zzb(s4));
                            break;
                        }
                    }
                    w10.zza(v2, n10);
                    return;
                }
            }
        }
    }

    public static void m(p5 p50) {
        if(p50 == null) {
            throw new IllegalStateException("Upload Component not created");
        }
        if(!p50.c) {
            throw new IllegalStateException("Component not initialized: " + p50.getClass());
        }
    }

    public final void n(zznb zznb0, zzo zzo0) {
        long v4;
        this.zzl().zzt();
        this.J();
        if(!s5.H(zzo0)) {
            return;
        }
        if(!zzo0.zzh) {
            this.b(zzo0);
            return;
        }
        int v = this.zzq().zzb(zznb0.zza);
        int v1 = 0;
        z5 z50 = this.G;
        if(v != 0) {
            this.zzq();
            this.zze();
            String s = H5.zza(zznb0.zza, 24, true);
            this.zzq();
            H5.o(z50, zzo0.zza, v, "_ev", s, (zznb0.zza == null ? 0 : zznb0.zza.length()));
            return;
        }
        int v2 = this.zzq().c(zznb0.zza(), zznb0.zza);
        if(v2 != 0) {
            this.zzq();
            this.zze();
            String s1 = H5.zza(zznb0.zza, 24, true);
            Object object0 = zznb0.zza();
            if(object0 != null && (object0 instanceof String || object0 instanceof CharSequence)) {
                v1 = String.valueOf(object0).length();
            }
            this.zzq();
            H5.o(z50, zzo0.zza, v2, "_ev", s1, v1);
            return;
        }
        Object object1 = this.zzq().H(zznb0.zza(), zznb0.zza);
        if(object1 == null) {
            return;
        }
        if("_sid".equals(zznb0.zza)) {
            long v3 = zznb0.zzb;
            String s2 = zznb0.zze;
            String s3 = (String)s.checkNotNull(zzo0.zza);
            E5 e50 = this.zzf().zze(s3, "_sno");
            if(e50 == null) {
            label_41:
                if(e50 != null) {
                    this.zzj().zzu().zza("Retrieved last session number from database does not contain a valid (long) value", e50.e);
                }
                y y0 = this.zzf().zzd(s3, "_s");
                if(y0 == null) {
                    v4 = 0L;
                }
                else {
                    R1 r10 = this.zzj().zzp();
                    v4 = y0.c;
                    r10.zza("Backfill the session number. Last used session number", v4);
                }
            }
            else {
                Object object2 = e50.e;
                if(object2 instanceof Long) {
                    v4 = (long)(((Long)object2));
                    goto label_50;
                }
                goto label_41;
            }
        label_50:
            this.n(new zznb(v3, ((long)(v4 + 1L)), "_sno", s2), zzo0);
        }
        E5 e51 = new E5(((String)s.checkNotNull(zzo0.zza)), ((String)s.checkNotNull(zznb0.zze)), zznb0.zza, zznb0.zzb, object1);
        R1 r11 = this.zzj().zzp();
        D2 d20 = this.l;
        String s4 = e51.c;
        r11.zza("Setting user property", d20.zzk().g(s4), object1);
        this.zzf().zzp();
        try {
            Object object3 = e51.e;
            if("_id".equals(s4)) {
                E5 e52 = this.zzf().zze(zzo0.zza, "_id");
                if(e52 != null && !object3.equals(e52.e)) {
                    this.zzf().zzh(zzo0.zza, "_lair");
                }
            }
            this.b(zzo0);
            boolean z = this.zzf().zza(e51);
            if("_sid".equals(zznb0.zza)) {
                A5 a50 = this.zzp();
                a50.getClass();
                long v5 = TextUtils.isEmpty(zzo0.zzv) ? 0L : a50.b(zzo0.zzv.getBytes(Charset.forName("UTF-8")));
                Z1 z10 = this.zzf().zzd(zzo0.zza);
                if(z10 != null) {
                    z10.zzq(v5);
                    if(z10.zzam()) {
                        this.zzf().zza(z10);
                    }
                }
            }
            this.zzf().zzw();
            if(!z) {
                this.zzj().zzg().zza("Too many unique user properties are set. Ignoring user property", d20.zzk().g(s4), object3);
                this.zzq();
                H5.o(z50, zzo0.zza, 9, null, null, 0);
            }
        }
        catch(Throwable throwable0) {
            this.zzf().zzu();
            throw throwable0;
        }
        this.zzf().zzu();
    }

    public final void o(String s, int v, Throwable throwable0, byte[] arr_b, Map map0) {
        Z1 z10;
        this.zzl().zzt();
        this.J();
        s.checkNotEmpty(s);
        try {
            if(arr_b == null) {
                arr_b = new byte[0];
            }
            this.zzj().zzp().zza("onConfigFetched. Response size", ((int)arr_b.length));
            this.zzf().zzp();
        }
        catch(Throwable throwable1) {
            this.t = false;
            this.v();
            throw throwable1;
        }
        try {
            z10 = this.zzf().zzd(s);
            if(z10 == null) {
                goto label_47;
            }
            else if((v != 200 && (v != 204 && v != 304) || throwable0 != null) && v != 404) {
                z10.zzl(((i)this.zzb()).currentTimeMillis());
                this.zzf().zza(z10);
                this.zzj().zzp().zza("Fetching config failed. code, error", v, throwable0);
                n2 n20 = this.zzi();
                n20.zzt();
                n20.m.put(s, null);
                this.i.zzd.zza(((i)this.zzb()).currentTimeMillis());
                if(v == 429 || v == 503) {
                    this.i.zzb.zza(((i)this.zzb()).currentTimeMillis());
                }
                this.w();
            }
            else {
                List list0 = map0 == null ? null : ((List)map0.get("Last-Modified"));
                String s1 = list0 == null || list0.isEmpty() ? null : ((String)list0.get(0));
                List list1 = map0 == null ? null : ((List)map0.get("ETag"));
                String s2 = list1 == null || list1.isEmpty() ? null : ((String)list1.get(0));
                if(v == 304 || v == 404) {
                    goto label_31;
                }
                else if(!this.zzi().f(s, s1, s2, arr_b)) {
                    goto label_27;
                }
                goto label_32;
            }
            goto label_48;
        }
        catch(Throwable throwable2) {
            goto label_51;
        }
        try {
        label_27:
            this.zzf().zzu();
        }
        catch(Throwable throwable1) {
            this.t = false;
            this.v();
            throw throwable1;
        }
        this.t = false;
        this.v();
        return;
        try {
        label_31:
            if(this.zzi().j(s) == null && !this.zzi().f(s, null, null, null)) {
                goto label_43;
            }
        label_32:
            z10.zzc(((i)this.zzb()).currentTimeMillis());
            this.zzf().zza(z10);
            if(v == 404) {
                this.zzj().zzv().zza("Config not found. Using empty config. appId", s);
            }
            else {
                this.zzj().zzp().zza("Successfully fetched config. Got network response. code, size", v, ((int)arr_b.length));
            }
            if(!this.zzh().zzu() || !this.x()) {
                this.w();
            }
            else {
                this.K();
            }
            goto label_48;
        }
        catch(Throwable throwable2) {
            goto label_51;
        }
        try {
        label_43:
            this.zzf().zzu();
        }
        catch(Throwable throwable1) {
            this.t = false;
            this.v();
            throw throwable1;
        }
        this.t = false;
        this.v();
        return;
        try {
        label_47:
            this.zzj().zzu().zza("App does not exist in onConfigFetched. appId", P1.c(s));
        label_48:
            this.zzf().zzw();
            goto label_53;
        }
        catch(Throwable throwable2) {
        }
        try {
        label_51:
            this.zzf().zzu();
            throw throwable2;
        label_53:
            this.zzf().zzu();
        }
        catch(Throwable throwable1) {
            this.t = false;
            this.v();
            throw throwable1;
        }
        this.t = false;
        this.v();
    }

    public final void p(String s, com.google.android.gms.internal.measurement.R1 r10, Bundle bundle0, String s1) {
        List list0 = g.listOf(new String[]{"_o", "_sn", "_sc", "_si"});
        int v = H5.L(r10.zzf()) || H5.L(s) ? Math.max(this.zze().a(s1, true), 0x100) : this.zze().a(s1, true);
        long v1 = (long)r10.zzg().codePointCount(0, r10.zzg().length());
        this.zzq();
        String s2 = r10.zzf();
        this.zze();
        String s3 = H5.zza(s2, 40, true);
        if(v1 > ((long)v) && !list0.contains(r10.zzf())) {
            if("_ev".equals(r10.zzf())) {
                this.zzq();
                bundle0.putString("_ev", H5.zza(r10.zzg(), Math.max(this.zze().a(s1, true), 0x100), true));
                return;
            }
            this.zzj().zzv().zza("Param value is too long; discarded. Name, value length", s3, v1);
            if(bundle0.getLong("_err") == 0L) {
                bundle0.putLong("_err", 4L);
                if(bundle0.getString("_ev") == null) {
                    bundle0.putString("_ev", s3);
                    bundle0.putLong("_el", v1);
                }
            }
            bundle0.remove(r10.zzf());
        }
    }

    public final void q(String s, zzo zzo0) {
        this.zzl().zzt();
        this.J();
        if(!s5.H(zzo0)) {
            return;
        }
        if(!zzo0.zzh) {
            this.b(zzo0);
            return;
        }
        if("_npa".equals(s) && zzo0.zzq != null) {
            this.zzj().zzc().zza("Falling back to manifest metadata value for ad personalization");
            this.n(new zznb(((i)this.zzb()).currentTimeMillis(), ((long)(zzo0.zzq.booleanValue() ? 1L : 0L)), "_npa", "auto"), zzo0);
            return;
        }
        R1 r10 = this.zzj().zzc();
        D2 d20 = this.l;
        r10.zza("Removing user property", d20.zzk().g(s));
        this.zzf().zzp();
        try {
            this.b(zzo0);
            if("_id".equals(s)) {
                this.zzf().zzh(((String)s.checkNotNull(zzo0.zza)), "_lair");
            }
            this.zzf().zzh(((String)s.checkNotNull(zzo0.zza)), s);
            this.zzf().zzw();
            this.zzj().zzc().zza("User property removed", d20.zzk().g(s));
        }
        catch(Throwable throwable0) {
            this.zzf().zzu();
            throw throwable0;
        }
        this.zzf().zzu();
    }

    public final void r(boolean z, int v, Throwable throwable0, byte[] arr_b) {
        k k0;
        this.zzl().zzt();
        this.J();
        try {
            if(arr_b == null) {
                arr_b = new byte[0];
            }
            List list0 = (List)s.checkNotNull(this.y);
            this.y = null;
            if(com.google.android.gms.internal.measurement.x5.zza() && (this.zze().zza(D.zzcr) && !z)) {
                try {
                label_15:
                    if(!com.google.android.gms.internal.measurement.x5.zza() || !this.zze().zza(D.zzcr) || z) {
                        this.i.zzc.zza(((i)this.zzb()).currentTimeMillis());
                    }
                    this.i.zzd.zza(0L);
                    this.w();
                    if(com.google.android.gms.internal.measurement.x5.zza()) {
                        h h0 = this.zze();
                        G1 g10 = D.zzcr;
                        if(!h0.zza(g10) || z) {
                            this.zzj().zzp().zza("Successful upload. Got network response. code, size", v, ((int)arr_b.length));
                        }
                        else if(com.google.android.gms.internal.measurement.x5.zza() && this.zze().zza(g10)) {
                            this.zzj().zzp().zza("Purged empty bundles");
                        }
                    }
                    else {
                        this.zzj().zzp().zza("Successful upload. Got network response. code, size", v, ((int)arr_b.length));
                    }
                    this.zzf().zzp();
                    goto label_30;
                }
                catch(SQLiteException sQLiteException0) {
                    goto label_63;
                }
            }
            else {
                if(v != 200 && v != 204 || throwable0 != null) {
                    this.zzj().zzp().zza("Network upload failed. Will retry later. code, error", v, throwable0);
                    this.i.zzd.zza(((i)this.zzb()).currentTimeMillis());
                    if(v == 429 || v == 503) {
                        this.i.zzb.zza(((i)this.zzb()).currentTimeMillis());
                    }
                    this.zzf().g(list0);
                    this.w();
                    goto label_71;
                }
                goto label_15;
            }
            goto label_71;
        }
        catch(Throwable throwable1) {
            this.u = false;
            this.v();
            throw throwable1;
        }
        try {
        label_30:
            for(Object object0: list0) {
                Long long0 = (Long)object0;
                try {
                    k0 = this.zzf();
                    k0.zzt();
                    k0.zzak();
                    SQLiteDatabase sQLiteDatabase0 = k0.a();
                    String[] arr_s = {String.valueOf(((long)long0))};
                }
                catch(SQLiteException sQLiteException1) {
                    goto label_45;
                }
                try {
                    if(sQLiteDatabase0.delete("queue", "rowid=?", arr_s) != 1) {
                        throw new SQLiteException("Deleted fewer rows from queue than expected");
                    }
                    continue;
                }
                catch(SQLiteException sQLiteException2) {
                    try {
                        k0.zzj().zzg().zza("Failed to delete a bundle in a queue table", sQLiteException2);
                        throw sQLiteException2;
                    }
                    catch(SQLiteException sQLiteException1) {
                    }
                }
            label_45:
                if(this.z == null || !this.z.contains(long0)) {
                    throw sQLiteException1;
                }
                if(false) {
                    break;
                }
            }
            this.zzf().zzw();
            goto label_53;
        }
        catch(Throwable throwable2) {
            try {
                try {
                    this.zzf().zzu();
                    throw throwable2;
                label_53:
                    this.zzf().zzu();
                    this.z = null;
                    if(!this.zzh().zzu() || !this.x()) {
                        this.A = -1L;
                        this.w();
                    }
                    else {
                        this.K();
                    }
                    this.o = 0L;
                    goto label_71;
                }
                catch(SQLiteException sQLiteException0) {
                }
            label_63:
                this.zzj().zzg().zza("Database error while trying to delete uploaded bundles", sQLiteException0);
                this.o = ((i)this.zzb()).elapsedRealtime();
                this.zzj().zzp().zza("Disable upload, time", this.o);
                goto label_71;
            }
            catch(Throwable throwable1) {
            }
        }
        this.u = false;
        this.v();
        throw throwable1;
    label_71:
        this.u = false;
        this.v();
    }

    public final boolean s(N1 n10, N1 n11) {
        s.checkArgument("_e".equals(n10.zze()));
        this.zzp();
        S1 s10 = A5.e(((O1)(((Q3)n10.zzah()))), "_sc");
        String s = null;
        String s1 = s10 == null ? null : s10.zzh();
        this.zzp();
        S1 s11 = A5.e(((O1)(((Q3)n11.zzah()))), "_pc");
        if(s11 != null) {
            s = s11.zzh();
        }
        if(s != null && s.equals(s1)) {
            s.checkArgument("_e".equals(n10.zze()));
            this.zzp();
            S1 s12 = A5.e(((O1)(((Q3)n10.zzah()))), "_et");
            if(s12 != null && s12.zzl() && s12.zzd() > 0L) {
                long v = s12.zzd();
                this.zzp();
                S1 s13 = A5.e(((O1)(((Q3)n11.zzah()))), "_et");
                if(s13 != null && s13.zzd() > 0L) {
                    v += s13.zzd();
                }
                this.zzp();
                A5.r(n11, "_et", v);
                this.zzp();
                A5.r(n10, "_fr", 1L);
            }
            return true;
        }
        return false;
    }

    public final void t(ArrayList arrayList0) {
        s.checkArgument(!arrayList0.isEmpty());
        if(this.y != null) {
            this.zzj().zzg().zza("Set uploading progress before finishing the previous upload");
            return;
        }
        this.y = new ArrayList(arrayList0);
    }

    public final boolean u(long v) {
        String s15;
        Throwable throwable6;
        y y4;
        long v38;
        String s12_1;
        y y3;
        long v37;
        String s11_1;
        N1 n111;
        long v36;
        com.google.android.gms.internal.measurement.W1 w15;
        int v35;
        SecureRandom secureRandom1;
        ArrayList arrayList3;
        q5 q52;
        long v34;
        y y1;
        int v33;
        long v32;
        N1 n110;
        q5 q51;
        com.google.android.gms.internal.measurement.W1 w14;
        int v30;
        SecureRandom secureRandom0;
        ArrayList arrayList2;
        HashMap hashMap0;
        int v29;
        com.google.android.gms.internal.measurement.W1 w13;
        int v23;
        N1 n19;
        boolean z9;
        N1 n18;
        boolean z8;
        int v18;
        com.google.android.gms.internal.measurement.W1 w12;
        int v17;
        int v16;
        boolean z7;
        N1 n15;
        com.google.android.gms.internal.measurement.W1 w11;
        N1 n14;
        boolean z1;
        Throwable throwable4;
        N1 n10;
        Cursor cursor1;
        String[] arr_s2;
        String s3;
        X1 x10;
        String[] arr_s1;
        String s2;
        String s1;
        Cursor cursor0;
        SQLiteDatabase sQLiteDatabase0;
        String s;
        long v1;
        k k0;
        q5 q50;
        this.zzf().zzp();
        try {
            q50 = new q5(this);
            k0 = this.zzf();
            v1 = this.A;
            s.checkNotNull(q50);
            k0.zzt();
            k0.zzak();
        }
        catch(Throwable throwable0) {
            throwable6 = throwable0;
            this.zzf().zzu();
            throw throwable6;
        }
        try {
            try {
                s = "";
                sQLiteDatabase0 = k0.a();
                if(TextUtils.isEmpty(null)) {
                    goto label_10;
                }
                else {
                    goto label_23;
                }
                goto label_114;
            }
            catch(SQLiteException sQLiteException0) {
                goto label_33;
            }
            try {
            label_10:
                int v2 = Long.compare(v1, -1L);
                String[] arr_s = v2 == 0 ? new String[]{String.valueOf(v)} : new String[]{String.valueOf(v1), String.valueOf(v)};
                if(v2 != 0) {
                    s = "rowid <= ? and ";
                }
                cursor0 = sQLiteDatabase0.rawQuery("select app_id, metadata_fingerprint from raw_events where " + s + "app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;", arr_s);
            }
            catch(SQLiteException sQLiteException1) {
                goto label_94;
            }
        }
        catch(Throwable throwable1) {
            throwable4 = throwable1;
            cursor0 = null;
            goto label_108;
        }
        try {
            if(cursor0.moveToFirst()) {
                s1 = cursor0.getString(0);
                goto label_20;
            }
            else {
                goto label_55;
            }
            goto label_114;
        }
        catch(SQLiteException sQLiteException1) {
            goto label_95;
            try {
            label_20:
                s2 = cursor0.getString(1);
                cursor0.close();
                goto label_46;
            }
            catch(SQLiteException sQLiteException1) {
                goto label_87;
            }
            catch(Throwable throwable2) {
                throwable4 = throwable2;
                goto label_108;
            }
        label_23:
            int v3 = Long.compare(v1, -1L);
            if(v3 == 0) {
                try {
                    arr_s1 = new String[]{0};
                }
                catch(SQLiteException sQLiteException0) {
                    goto label_33;
                }
                catch(Throwable throwable1) {
                    throwable4 = throwable1;
                    cursor0 = null;
                    goto label_108;
                }
            }
            else {
                arr_s1 = new String[]{0, String.valueOf(v1)};
            }
            if(v3 == 0) {
                cursor0 = sQLiteDatabase0.rawQuery("select metadata_fingerprint from raw_events where app_id = ?" + s + " order by rowid limit 1;", arr_s1);
                goto label_37;
            }
            else {
                try {
                    try {
                        s = " and rowid <= ?";
                    }
                    catch(SQLiteException sQLiteException1) {
                        goto label_94;
                    }
                    try {
                        cursor0 = sQLiteDatabase0.rawQuery("select metadata_fingerprint from raw_events where app_id = ?" + s + " order by rowid limit 1;", arr_s1);
                        goto label_37;
                    }
                    catch(SQLiteException sQLiteException0) {
                    }
                }
                catch(Throwable throwable1) {
                    throwable4 = throwable1;
                    cursor0 = null;
                    goto label_108;
                }
            }
        label_33:
            SQLiteException sQLiteException2 = sQLiteException0;
            cursor0 = null;
            s1 = null;
            goto label_97;
            try {
            label_37:
                if(cursor0.moveToFirst()) {
                    s2 = cursor0.getString(0);
                    cursor0.close();
                    s1 = null;
                    goto label_46;
                }
                else {
                    goto label_113;
                }
                goto label_114;
            }
            catch(SQLiteException sQLiteException3) {
            }
            catch(Throwable throwable2) {
                throwable4 = throwable2;
                goto label_108;
            }
            sQLiteException2 = sQLiteException3;
            s1 = null;
            goto label_97;
            try {
            label_46:
                cursor0 = sQLiteDatabase0.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{s1, s2}, null, null, "rowid", "2");
                if(cursor0.moveToFirst()) {
                    byte[] arr_b = cursor0.getBlob(0);
                    try {
                        x10 = (X1)(((Q3)((com.google.android.gms.internal.measurement.W1)A5.f(X1.zzu(), arr_b)).zzah()));
                        goto label_57;
                    }
                    catch(IOException iOException0) {
                        k0.zzj().zzg().zza("Data loss. Failed to merge raw event metadata. appId", P1.c(s1), iOException0);
                        goto label_55;
                    }
                }
                else {
                    k0.zzj().zzg().zza("Raw event metadata record is missing. appId", P1.c(s1));
                    goto label_55;
                }
                goto label_114;
            }
            catch(SQLiteException sQLiteException1) {
                goto label_87;
            }
            catch(Throwable throwable2) {
                throwable4 = throwable2;
                goto label_108;
            }
            try {
            label_55:
                cursor0.close();
                goto label_114;
            }
            catch(Throwable throwable0) {
                throwable6 = throwable0;
                this.zzf().zzu();
                throw throwable6;
            }
            try {
            label_57:
                if(cursor0.moveToNext()) {
                    k0.zzj().zzu().zza("Get multiple raw event metadata records, expected one. appId", P1.c(s1));
                }
                cursor0.close();
                q50.zza(x10);
                if(v1 == -1L) {
                    s3 = "app_id = ? and metadata_fingerprint = ?";
                    arr_s2 = new String[]{s1, s2};
                }
                else {
                    s3 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                    arr_s2 = new String[]{s1, s2, String.valueOf(v1)};
                }
                cursor1 = sQLiteDatabase0.query("raw_events", new String[]{"rowid", "name", "timestamp", "data"}, s3, arr_s2, null, null, "rowid", null);
                goto label_71;
            }
            catch(SQLiteException sQLiteException1) {
            }
            catch(Throwable throwable2) {
                throwable4 = throwable2;
                goto label_108;
            }
            goto label_87;
            try {
            label_71:
                if(cursor1.moveToFirst()) {
                    do {
                        long v4 = cursor1.getLong(0);
                        byte[] arr_b1 = cursor1.getBlob(3);
                        try {
                            n10 = (N1)A5.f(O1.zze(), arr_b1);
                        }
                        catch(IOException iOException1) {
                            k0.zzj().zzg().zza("Data loss. Failed to merge raw event. appId", P1.c(s1), iOException1);
                            continue;
                        }
                        n10.zza(cursor1.getString(1)).zzb(cursor1.getLong(2));
                        if(!q50.zza(v4, ((O1)(((Q3)n10.zzah()))))) {
                            break;
                        }
                    }
                    while(cursor1.moveToNext());
                }
                else {
                    k0.zzj().zzu().zza("Raw event data disappeared while in transaction. appId", P1.c(s1));
                }
                goto label_111;
            }
            catch(SQLiteException sQLiteException1) {
            }
            catch(Throwable throwable3) {
                goto label_106;
            }
            cursor0 = cursor1;
            try {
                while(true) {
                label_87:
                    sQLiteException2 = sQLiteException1;
                    break;
                label_94:
                    cursor0 = null;
                label_95:
                    s1 = null;
                }
            }
            catch(SQLiteException sQLiteException1) {
                goto label_94;
            }
            catch(Throwable throwable1) {
                throwable4 = throwable1;
                cursor0 = null;
                goto label_108;
            }
            try {
            label_97:
                k0.zzj().zzg().zza("Data loss. Error selecting raw event. appId", P1.c(s1), sQLiteException2);
                goto label_102;
            }
            catch(Throwable throwable2) {
            }
            throwable4 = throwable2;
            goto label_108;
        }
        catch(Throwable throwable2) {
            throwable4 = throwable2;
            goto label_108;
        }
    label_102:
        if(cursor0 != null) {
            try {
                cursor0.close();
                goto label_114;
            label_106:
                throwable4 = throwable3;
                cursor0 = cursor1;
            label_108:
                if(cursor0 != null) {
                    cursor0.close();
                }
                throw throwable4;
            label_111:
                cursor1.close();
                goto label_114;
            label_113:
                cursor0.close();
            label_114:
                if(q50.c != null && !q50.c.isEmpty()) {
                    com.google.android.gms.internal.measurement.W1 w10 = ((com.google.android.gms.internal.measurement.W1)q50.a.zzby()).zzk();
                    boolean z = false;
                    N1 n11 = null;
                    N1 n12 = null;
                    int v5 = 0;
                    int v6 = 0;
                    int v7 = -1;
                    int v8 = -1;
                    while(true) {
                        z1 = z;
                        if(v5 >= q50.c.size()) {
                            break;
                        }
                        N1 n13 = (N1)((O1)q50.c.get(v5)).zzby();
                        boolean z2 = this.zzi().l(q50.a.zzx(), n13.zze());
                        D2 d20 = this.l;
                        if(z2) {
                            this.zzj().zzu().zza("Dropping blocked raw event. appId", P1.c(q50.a.zzx()), d20.zzk().c(n13.zze()));
                            if(!"1".equals(this.zzi().zza(q50.a.zzx(), "measurement.upload.blacklist_internal")) && !"1".equals(this.zzi().zza(q50.a.zzx(), "measurement.upload.blacklist_public")) && !"_err".equals(n13.zze())) {
                                this.zzq();
                                String s7 = q50.a.zzx();
                                String s8 = n13.zze();
                                H5.o(this.G, s7, 11, "_ev", s8, 0);
                            }
                            n18 = n12;
                            z = z1;
                            w12 = w10;
                            v23 = v5;
                        }
                        else {
                            if(n13.zze().equals(g3.zza("_ai"))) {
                                n13.zza("_ai");
                                this.zzj().zzp().zza("Renaming ad_impression to _ai");
                                if(this.zzj().g(5)) {
                                    for(int v9 = 0; v9 < n13.zza(); ++v9) {
                                        if("ad_platform".equals(n13.zzb(v9).zzg()) && !n13.zzb(v9).zzh().isEmpty() && "admob".equalsIgnoreCase(n13.zzb(v9).zzh())) {
                                            this.zzj().zzv().zza("AdMob ad impression logged from app. Potentially duplicative.");
                                        }
                                    }
                                }
                            }
                            boolean z3 = this.zzi().k(q50.a.zzx(), n13.zze());
                            if(z3) {
                                n14 = n11;
                                goto label_148;
                            }
                            else {
                                this.zzp();
                                String s4 = n13.zze();
                                s.checkNotEmpty(s4);
                                n14 = n11;
                                if(s4.hashCode() == 95027 && s4.equals("_ui")) {
                                label_148:
                                    boolean z4 = false;
                                    boolean z5 = false;
                                    int v10 = 0;
                                    while(true) {
                                        w11 = w10;
                                        if(v10 >= n13.zza()) {
                                            break;
                                        }
                                        if("_c".equals(n13.zzb(v10).zzg())) {
                                            n13.zza(v10, ((S1)(((Q3)((com.google.android.gms.internal.measurement.R1)n13.zzb(v10).zzby()).zza(1L).zzah()))));
                                            z4 = true;
                                        }
                                        else if("_r".equals(n13.zzb(v10).zzg())) {
                                            n13.zza(v10, ((S1)(((Q3)((com.google.android.gms.internal.measurement.R1)n13.zzb(v10).zzby()).zza(1L).zzah()))));
                                            z5 = true;
                                        }
                                        ++v10;
                                        w10 = w11;
                                    }
                                    if(!z4 && z3) {
                                        this.zzj().zzp().zza("Marking event as conversion", d20.zzk().c(n13.zze()));
                                        n13.zza(S1.zze().zza("_c").zza(1L));
                                    }
                                    if(!z5) {
                                        this.zzj().zzp().zza("Marking event as real-time", d20.zzk().c(n13.zze()));
                                        n13.zza(S1.zze().zza("_r").zza(1L));
                                    }
                                    n15 = n12;
                                    if(this.zzf().zza(this.L(), q50.a.zzx(), false, false, false, false, true).e > ((long)this.zze().zzc(q50.a.zzx()))) {
                                        s5.f(n13, "_r");
                                    }
                                    else {
                                        z1 = true;
                                    }
                                    if(H5.M(n13.zze()) && z3 && this.zzf().zza(this.L(), q50.a.zzx(), false, false, true, false, false).c > ((long)this.zze().zzb(q50.a.zzx(), D.zzn))) {
                                        this.zzj().zzu().zza("Too many conversions. Not logging as conversion. appId", P1.c(q50.a.zzx()));
                                        int v11 = -1;
                                        com.google.android.gms.internal.measurement.R1 r10 = null;
                                        boolean z6 = false;
                                        for(int v12 = 0; v12 < n13.zza(); ++v12) {
                                            S1 s10 = n13.zzb(v12);
                                            if("_c".equals(s10.zzg())) {
                                                r10 = (com.google.android.gms.internal.measurement.R1)s10.zzby();
                                                v11 = v12;
                                            }
                                            else if("_err".equals(s10.zzg())) {
                                                z6 = true;
                                            }
                                        }
                                        if(z6 && r10 != null) {
                                            n13.zza(v11);
                                        }
                                        else if(r10 == null) {
                                            this.zzj().zzg().zza("Did not find conversion parameter. appId", P1.c(q50.a.zzx()));
                                        }
                                        else {
                                            n13.zza(v11, ((S1)(((Q3)((com.google.android.gms.internal.measurement.R1)(((M3)r10.clone()))).zza("_err").zza(10L).zzah()))));
                                        }
                                    }
                                }
                                else {
                                    w11 = w10;
                                    n15 = n12;
                                }
                                z7 = z1;
                            }
                            if(z3) {
                                ArrayList arrayList0 = new ArrayList(n13.zzf());
                                int v14 = -1;
                                int v15 = -1;
                                for(int v13 = 0; v13 < arrayList0.size(); ++v13) {
                                    if("value".equals(((S1)arrayList0.get(v13)).zzg())) {
                                        v14 = v13;
                                    }
                                    else if("currency".equals(((S1)arrayList0.get(v13)).zzg())) {
                                        v15 = v13;
                                    }
                                }
                                if(v14 != -1) {
                                    if(!((S1)arrayList0.get(v14)).zzl() && !((S1)arrayList0.get(v14)).zzj()) {
                                        this.zzj().zzv().zza("Value must be specified with a numeric type.");
                                        n13.zza(v14);
                                        s5.f(n13, "_c");
                                        s5.e(n13, 18, "value");
                                    }
                                    else if(v15 == -1) {
                                    label_229:
                                        this.zzj().zzv().zza("Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter.");
                                        n13.zza(v14);
                                        s5.f(n13, "_c");
                                        s5.e(n13, 19, "currency");
                                    }
                                    else {
                                        String s5 = ((S1)arrayList0.get(v15)).zzh();
                                        if(s5.length() == 3) {
                                            v16 = 0;
                                            while(v16 < s5.length()) {
                                                v17 = s5.codePointAt(v16);
                                                if(!Character.isLetter(v17)) {
                                                    goto label_229;
                                                }
                                                v16 += Character.charCount(v17);
                                            }
                                        }
                                        else {
                                            goto label_229;
                                        }
                                    }
                                }
                            }
                            if("_e".equals(n13.zze())) {
                                this.zzp();
                                if(A5.e(((O1)(((Q3)n13.zzah()))), "_fr") == null) {
                                    if(n15 != null && Math.abs(n15.zzc() - n13.zzc()) <= 1000L) {
                                        N1 n16 = (N1)(((M3)n15.clone()));
                                        if(this.s(n13, n16)) {
                                            w12 = w11;
                                            w12.zza(v8, n16);
                                            n15 = null;
                                            n14 = null;
                                            goto label_270;
                                        }
                                    }
                                    w12 = w11;
                                    v7 = v6;
                                    n14 = n13;
                                    goto label_270;
                                }
                                else {
                                    v18 = v8;
                                    w12 = w11;
                                    goto label_269;
                                }
                                goto label_253;
                            }
                            else {
                            label_253:
                                v18 = v8;
                                w12 = w11;
                                if("_vs".equals(n13.zze())) {
                                    this.zzp();
                                    if(A5.e(((O1)(((Q3)n13.zzah()))), "_et") == null) {
                                        if(n14 != null && Math.abs(n14.zzc() - n13.zzc()) <= 1000L) {
                                            N1 n17 = (N1)(((M3)n14.clone()));
                                            if(this.s(n17, n13)) {
                                                w12.zza(v7, n17);
                                                v8 = v18;
                                                n15 = null;
                                                n14 = null;
                                                goto label_270;
                                            }
                                        }
                                        v8 = v6;
                                        n15 = n13;
                                        goto label_270;
                                    }
                                }
                            }
                        label_269:
                            v8 = v18;
                        label_270:
                            if(!c6.zza() || !this.zze().zza(D.zzcu) || n13.zza() == 0) {
                                z8 = z7;
                                n18 = n15;
                            }
                            else {
                                this.zzp();
                                Bundle bundle0 = A5.zza(n13.zzf());
                                int v19 = 0;
                                while(v19 < n13.zza()) {
                                    S1 s11 = n13.zzb(v19);
                                    if(!s11.zzg().equals("items") || s11.zzi().isEmpty()) {
                                        z9 = z7;
                                        n19 = n15;
                                        if(!s11.zzg().equals("items")) {
                                            this.p(n13.zze(), ((com.google.android.gms.internal.measurement.R1)s11.zzby()), bundle0, q50.a.zzx());
                                        }
                                    }
                                    else {
                                        String s6 = q50.a.zzx();
                                        List list0 = s11.zzi();
                                        Bundle[] arr_bundle = new Bundle[list0.size()];
                                        z9 = z7;
                                        for(int v20 = 0; v20 < list0.size(); ++v20) {
                                            S1 s12 = (S1)list0.get(v20);
                                            this.zzp();
                                            Bundle bundle1 = A5.zza(s12.zzi());
                                            for(Object object0: s12.zzi()) {
                                                this.p(n13.zze(), ((com.google.android.gms.internal.measurement.R1)((S1)object0).zzby()), bundle1, s6);
                                            }
                                            arr_bundle[v20] = bundle1;
                                        }
                                        n19 = n15;
                                        bundle0.putParcelableArray("items", arr_bundle);
                                    }
                                    ++v19;
                                    z7 = z9;
                                    n15 = n19;
                                }
                                z8 = z7;
                                n18 = n15;
                                n13.zzd();
                                A5 a50 = this.zzp();
                                ArrayList arrayList1 = new ArrayList();
                                for(Object object1: bundle0.keySet()) {
                                    com.google.android.gms.internal.measurement.R1 r11 = S1.zze().zza(((String)object1));
                                    Object object2 = bundle0.get(((String)object1));
                                    if(object2 != null) {
                                        a50.s(r11, object2);
                                        arrayList1.add(((S1)(((Q3)r11.zzah()))));
                                    }
                                }
                                int v21 = arrayList1.size();
                                int v22 = 0;
                                while(v22 < v21) {
                                    Object object3 = arrayList1.get(v22);
                                    ++v22;
                                    n13.zza(((S1)object3));
                                }
                            }
                            v23 = v5;
                            q50.c.set(v23, ((O1)(((Q3)n13.zzah()))));
                            ++v6;
                            w12.zza(n13);
                            z = z8;
                            n11 = n14;
                        }
                        v5 = v23 + 1;
                        w10 = w12;
                        n12 = n18;
                    }
                    w13 = w10;
                    int v24 = v6;
                    long v25 = 0L;
                    for(int v26 = 0; v26 < v24; ++v26) {
                        O1 o10 = w13.zza(v26);
                        if("_e".equals(o10.zzg())) {
                            this.zzp();
                            if(A5.e(o10, "_fr") != null) {
                                w13.zzb(v26);
                                --v24;
                                --v26;
                            }
                        }
                        else {
                            this.zzp();
                            S1 s13 = A5.e(o10, "_et");
                            if(s13 != null) {
                                Long long0 = s13.zzl() ? s13.zzd() : null;
                                if(long0 != null && ((long)long0) > 0L) {
                                    v25 += (long)long0;
                                }
                            }
                        }
                    }
                    this.g(w13, v25, false);
                    for(Object object4: w13.zzaa()) {
                        if("_s".equals(((O1)object4).zzg())) {
                            this.zzf().zzh(w13.zzt(), "_se");
                            break;
                        }
                        if(false) {
                            break;
                        }
                    }
                    if(A5.a(w13, "_sid") >= 0) {
                        this.g(w13, v25, true);
                    }
                    else {
                        int v27 = A5.a(w13, "_se");
                        if(v27 >= 0) {
                            w13.zzc(v27);
                            this.zzj().zzg().zza("Session engagement user property is in the bundle without session ID. appId", P1.c(q50.a.zzx()));
                        }
                    }
                    this.zzp().t(w13);
                    if(D5.zza() && this.zze().zza(D.zzcm)) {
                        String s9 = q50.a.zzx();
                        this.zzl().zzt();
                        this.J();
                        if(D5.zza()) {
                            Z1 z10 = this.zzf().zzd(s9);
                            if(z10 == null) {
                                this.zzj().zzg().zza("Cannot fix consent fields without appInfo. appId", P1.c(s9));
                            }
                            else {
                                this.l(z10, w13);
                            }
                        }
                    }
                    w13.zzi(0x7FFFFFFFFFFFFFFFL).zze(0x8000000000000000L);
                    for(int v28 = 0; v28 < w13.zzc(); ++v28) {
                        O1 o11 = w13.zza(v28);
                        if(o11.zzd() < w13.zzf()) {
                            w13.zzi(o11.zzd());
                        }
                        if(o11.zzd() > w13.zze()) {
                            w13.zze(o11.zzd());
                        }
                    }
                    w13.zzs();
                    if(!u6.zza() || !this.zze().zze(q50.a.zzx(), D.zzce)) {
                        goto label_414;
                    }
                    this.zzq();
                    if(!H5.J(q50.a.zzx()) || !this.y(q50.a.zzx()).zzg() || !q50.a.zzar()) {
                        goto label_414;
                    }
                    v29 = 0;
                    while(true) {
                    label_413:
                        if(v29 >= q50.c.size()) {
                        label_414:
                            w13.zzh().zza(this.zzc().b(w13.zzt(), w13.zzaa(), w13.zzab(), w13.zzf(), w13.zze()));
                            if(this.zze().zzj(q50.a.zzx())) {
                                hashMap0 = new HashMap();
                                arrayList2 = new ArrayList();
                                secureRandom0 = this.zzq().P();
                                v30 = 0;
                                while(true) {
                                label_420:
                                    if(v30 >= w13.zzc()) {
                                        w14 = w13;
                                        if(arrayList2.size() < w14.zzc()) {
                                            w14.zzk().zzb(arrayList2);
                                        }
                                        for(Object object5: hashMap0.entrySet()) {
                                            this.zzf().zza(((y)((Map.Entry)object5).getValue()));
                                        }
                                        q51 = q50;
                                        break;
                                    }
                                    n110 = (N1)w13.zza(v30).zzby();
                                    if(n110.zze().equals("_ep")) {
                                        this.zzp();
                                        String s10_1 = (String)A5.D(((O1)(((Q3)n110.zzah()))), "_en");
                                        y y0 = (y)hashMap0.get(s10_1);
                                        if(y0 == null) {
                                            y0 = this.zzf().zzd(q50.a.zzx(), ((String)s.checkNotNull(s10_1)));
                                            if(y0 != null) {
                                                hashMap0.put(s10_1, y0);
                                            }
                                        }
                                        if(y0 != null && y0.i == null) {
                                            if(y0.j != null && ((long)y0.j) > 1L) {
                                                this.zzp();
                                                A5.r(n110, "_sr", y0.j);
                                            }
                                            if(y0.k != null && y0.k.booleanValue()) {
                                                this.zzp();
                                                A5.r(n110, "_efs", 1L);
                                            }
                                            arrayList2.add(((O1)(((Q3)n110.zzah()))));
                                        }
                                        w13.zza(v30, n110);
                                        goto label_488;
                                    }
                                    else {
                                        long v31 = this.zzi().zza(q50.a.zzx());
                                        this.zzq();
                                        v32 = H5.zza(n110.zzc(), v31);
                                        O1 o12 = (O1)(((Q3)n110.zzah()));
                                        if(!TextUtils.isEmpty("_dbg")) {
                                            for(Object object6: o12.zzh()) {
                                                S1 s14 = (S1)object6;
                                                if(!"_dbg".equals(s14.zzg())) {
                                                    continue;
                                                }
                                                if(!1L.equals(s14.zzd())) {
                                                    break;
                                                }
                                                v33 = 1;
                                                goto label_464;
                                            }
                                        }
                                        v33 = this.zzi().g(q50.a.zzx(), n110.zze());
                                    label_464:
                                        if(v33 <= 0) {
                                            this.zzj().zzu().zza("Sample rate must be positive. event, rate", n110.zze(), v33);
                                            arrayList2.add(((O1)(((Q3)n110.zzah()))));
                                            w13.zza(v30, n110);
                                            goto label_488;
                                        }
                                        else {
                                            y1 = (y)hashMap0.get(n110.zze());
                                            if(y1 == null) {
                                                v34 = v31;
                                                y y2 = this.zzf().zzd(q50.a.zzx(), n110.zze());
                                                if(y2 == null) {
                                                    this.zzj().zzu().zza("Event being bundled has no eventAggregate. appId, eventName", q50.a.zzx(), n110.zze());
                                                    y1 = new y(q50.a.zzx(), n110.zze(), 1L, 1L, 1L, n110.zzc(), 0L, null, null, null, null);
                                                }
                                                else {
                                                    y1 = y2;
                                                }
                                            }
                                            else {
                                                v34 = v31;
                                            }
                                            this.zzp();
                                            Long long1 = (Long)A5.D(((O1)(((Q3)n110.zzah()))), "_eid");
                                            boolean z10_1 = long1 != null;
                                            if(v33 == 1) {
                                                arrayList2.add(((O1)(((Q3)n110.zzah()))));
                                                if(z10_1 && (y1.i != null || y1.j != null || y1.k != null)) {
                                                    hashMap0.put(n110.zze(), y1.b(null, null, null));
                                                }
                                                w13.zza(v30, n110);
                                            label_488:
                                                q52 = q50;
                                                arrayList3 = arrayList2;
                                                secureRandom1 = secureRandom0;
                                                v35 = v30;
                                                w15 = w13;
                                            }
                                            else {
                                                if(secureRandom0.nextInt(v33) == 0) {
                                                    goto label_524;
                                                }
                                                else {
                                                    q52 = q50;
                                                    arrayList3 = arrayList2;
                                                    secureRandom1 = secureRandom0;
                                                    Long long2 = y1.h;
                                                    if(long2 == null) {
                                                        this.zzq();
                                                        v36 = H5.zza(n110.zzb(), v34);
                                                    }
                                                    else {
                                                        v36 = (long)long2;
                                                    }
                                                    if(v36 == v32) {
                                                        n111 = n110;
                                                        if(z10_1) {
                                                            hashMap0.put(n111.zze(), y1.b(long1, null, null));
                                                        }
                                                    }
                                                    else {
                                                        this.zzp();
                                                        n111 = n110;
                                                        A5.r(n111, "_efs", 1L);
                                                        this.zzp();
                                                        A5.r(n111, "_sr", ((long)v33));
                                                        arrayList3.add(((O1)(((Q3)n111.zzah()))));
                                                        if(z10_1) {
                                                            y1 = y1.b(null, ((long)v33), Boolean.TRUE);
                                                        }
                                                        s11_1 = n111.zze();
                                                        v37 = n111.zzc();
                                                        goto label_519;
                                                    }
                                                    v35 = v30;
                                                    w15 = w13;
                                                }
                                                goto label_543;
                                            }
                                        }
                                    }
                                    goto label_544;
                                }
                            }
                            else {
                                goto label_550;
                            }
                            goto label_552;
                        }
                        goto label_616;
                    }
                }
                goto label_638;
            }
            catch(Throwable throwable0) {
                throwable6 = throwable0;
                this.zzf().zzu();
                throw throwable6;
            }
        }
        goto label_114;
        try {
        label_519:
            y3 = new y(y1.a, y1.b, y1.c, y1.d, y1.e, y1.f, v37, v32, y1.i, y1.j, y1.k);
        }
        catch(Throwable throwable5) {
            throwable6 = throwable5;
            goto label_642;
        }
        try {
            hashMap0.put(s11_1, y3);
            v35 = v30;
            w15 = w13;
            goto label_543;
        label_524:
            this.zzp();
            A5.r(n110, "_sr", ((long)v33));
            arrayList2.add(((O1)(((Q3)n110.zzah()))));
            if(z10_1) {
                y1 = y1.b(null, ((long)v33), null);
            }
            s12_1 = n110.zze();
            v38 = n110.zzc();
        }
        catch(Throwable throwable0) {
            throwable6 = throwable0;
            this.zzf().zzu();
            throw throwable6;
        }
        try {
            secureRandom1 = secureRandom0;
            q52 = q50;
            arrayList3 = arrayList2;
            y4 = new y(y1.a, y1.b, y1.c, y1.d, y1.e, y1.f, v38, v32, y1.i, y1.j, y1.k);
            goto label_539;
        }
        catch(Throwable throwable5) {
            try {
                throwable6 = throwable5;
                goto label_642;
            label_539:
                hashMap0.put(s12_1, y4);
                v35 = v30;
                w15 = w13;
                n111 = n110;
            label_543:
                w15.zza(v35, n111);
            label_544:
                v30 = v35 + 1;
                w13 = w15;
                secureRandom0 = secureRandom1;
                q50 = q52;
                arrayList2 = arrayList3;
                goto label_420;
            label_550:
                w14 = w13;
                q51 = q50;
            label_552:
                String s13_1 = q51.a.zzx();
                Z1 z11 = this.zzf().zzd(s13_1);
                if(z11 == null) {
                    this.zzj().zzg().zza("Bundling raw events w/o app info. appId", P1.c(q51.a.zzx()));
                }
                else if(w14.zzc() > 0) {
                    long v39 = z11.zzp();
                    if(v39 == 0L) {
                        w14.zzo();
                    }
                    else {
                        w14.zzg(v39);
                    }
                    long v40 = z11.zzr();
                    if(v40 != 0L) {
                        v39 = v40;
                    }
                    if(v39 == 0L) {
                        w14.zzp();
                    }
                    else {
                        w14.zzh(v39);
                    }
                    z11.zzaj();
                    w14.zzf(((int)z11.zzq()));
                    z11.zzp(w14.zzf());
                    z11.zzn(w14.zze());
                    String s14_1 = z11.zzw();
                    if(s14_1 == null) {
                        w14.zzl();
                    }
                    else {
                        w14.zzn(s14_1);
                    }
                    this.zzf().zza(z11);
                }
                if(w14.zzc() > 0) {
                    y1 y10 = this.zzi().j(q51.a.zzx());
                    if(y10 != null && y10.zzs()) {
                        w14.zzb(y10.zzc());
                    }
                    else if(q51.a.zzah().isEmpty()) {
                        w14.zzb(-1L);
                    }
                    else {
                        this.zzj().zzu().zza("Did not find measurement config or missing version info. appId", P1.c(q51.a.zzx()));
                    }
                    this.zzf().zza(((X1)(((Q3)w14.zzah()))), z1);
                }
                k k1 = this.zzf();
                ArrayList arrayList4 = q51.b;
                s.checkNotNull(arrayList4);
                k1.zzt();
                k1.zzak();
                StringBuilder stringBuilder0 = new StringBuilder("rowid in (");
                for(int v41 = 0; v41 < arrayList4.size(); ++v41) {
                    if(v41 != 0) {
                        stringBuilder0.append(",");
                    }
                    stringBuilder0.append(((long)(((Long)arrayList4.get(v41)))));
                }
                stringBuilder0.append(")");
                int v42 = k1.a().delete("raw_events", stringBuilder0.toString(), null);
                if(v42 != arrayList4.size()) {
                    k1.zzj().zzg().zza("Deleted fewer rows from raw events table than expected", v42, arrayList4.size());
                }
                k k2 = this.zzf();
                SQLiteDatabase sQLiteDatabase1 = k2.a();
                try {
                    sQLiteDatabase1.execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", new String[]{s13_1, s13_1});
                }
                catch(SQLiteException sQLiteException4) {
                    k2.zzj().zzg().zza("Failed to remove unused event metadata. appId", P1.c(s13_1), sQLiteException4);
                }
                this.zzf().zzw();
            }
            catch(Throwable throwable0) {
                throwable6 = throwable0;
                this.zzf().zzu();
                throw throwable6;
            }
        }
        this.zzf().zzu();
        return true;
        try {
        label_616:
            N1 n112 = (N1)((O1)q50.c.get(v29)).zzby();
            for(Object object7: n112.zzf()) {
                if("_c".equals(((S1)object7).zzg())) {
                    if(q50.a.zza() >= this.zze().zzb(q50.a.zzx(), D.zzav)) {
                        if(this.zze().zze(q50.a.zzx(), D.zzcg)) {
                            s15 = this.zzq().zzp();
                            n112.zza(((S1)(((Q3)S1.zze().zza("_tu").zzb(s15).zzah()))));
                        }
                        else {
                            s15 = null;
                        }
                        n112.zza(((S1)(((Q3)S1.zze().zza("_tr").zza(1L).zzah()))));
                        zzmh zzmh0 = this.zze().zze(q50.a.zzx(), D.zzci) ? this.zzp().h(q50.a.zzx(), w13, n112, s15) : this.zzp().i(q50.a.zzx(), q50.a, n112, s15);
                        if(zzmh0 != null) {
                            this.zzj().zzp().zza("Generated trigger URI. appId, uri", q50.a.zzx(), zzmh0.zza);
                            this.zzf().zza(q50.a.zzx(), zzmh0);
                            this.q.add(q50.a.zzx());
                        }
                    }
                    w13.zza(v29, ((O1)(((Q3)n112.zzah()))));
                    break;
                }
                if(false) {
                    break;
                }
            }
            ++v29;
            goto label_413;
        label_638:
            this.zzf().zzw();
            goto label_644;
        }
        catch(Throwable throwable0) {
            throwable6 = throwable0;
        }
    label_642:
        this.zzf().zzu();
        throw throwable6;
    label_644:
        this.zzf().zzu();
        return false;
    }

    public final void v() {
        this.zzl().zzt();
        if(!this.t && !this.u && !this.v) {
            this.zzj().zzp().zza("Stopping uploading service(s)");
            ArrayList arrayList0 = this.p;
            if(arrayList0 == null) {
                return;
            }
            for(Object object0: arrayList0) {
                ((Runnable)object0).run();
            }
            ((List)s.checkNotNull(this.p)).clear();
            return;
        }
        this.zzj().zzp().zza("Not stopping services. fetch, network, upload", Boolean.valueOf(this.t), Boolean.valueOf(this.u), Boolean.valueOf(this.v));
    }

    public final void w() {
        long v10;
        long v3;
        this.zzl().zzt();
        this.J();
        if(this.o > 0L) {
            long v = Math.abs(((i)this.zzb()).elapsedRealtime() - this.o);
            if(3600000L - v > 0L) {
                this.zzj().zzp().zza("Upload has been suspended. Will update scheduling later in approximately ms", ((long)(3600000L - v)));
                this.M().zzb();
                k5 k50 = this.e;
                s5.m(k50);
                k50.zzu();
                return;
            }
            this.o = 0L;
        }
        if(this.l.c() && this.x()) {
            long v1 = ((i)this.zzb()).currentTimeMillis();
            this.zze();
            long v2 = Math.max(0L, ((long)(((Long)D.zzaa.zza(null)))));
            boolean z = this.zzf().zzz() || this.zzf().zzy();
            if(z) {
                String s = this.zze().zzn();
                if(TextUtils.isEmpty(s) || ".none.".equals(s)) {
                    this.zze();
                    v3 = Math.max(0L, ((long)(((Long)D.zzu.zza(null)))));
                }
                else {
                    this.zze();
                    v3 = Math.max(0L, ((long)(((Long)D.zzv.zza(null)))));
                }
            }
            else {
                this.zze();
                v3 = Math.max(0L, ((long)(((Long)D.zzt.zza(null)))));
            }
            long v4 = this.i.zzc.zza();
            long v5 = this.i.zzd.zza();
            long v6 = Math.max(this.zzf().c_(), this.zzf().d_());
            if(v6 == 0L) {
                v10 = 0L;
            }
            else {
                long v7 = v1 - Math.abs(v6 - v1);
                long v8 = v1 - Math.abs(v5 - v1);
                long v9 = Math.max(v1 - Math.abs(v4 - v1), v8);
                v10 = !z || v9 <= 0L ? v7 + v2 : Math.min(v7, v9) + v3;
                if(!this.zzp().B(v9, v3)) {
                    v10 = v9 + v3;
                }
                if(v8 != 0L && v8 >= v7) {
                    int v11 = 0;
                    while(true) {
                        this.zze();
                        if(v11 >= Math.min(20, Math.max(0, ((int)(((Integer)D.zzac.zza(null))))))) {
                            break;
                        }
                        this.zze();
                        v10 += Math.max(0L, ((long)(((Long)D.zzab.zza(null))))) * (1L << v11);
                        if(v10 > v8) {
                            goto label_50;
                        }
                        ++v11;
                    }
                    v10 = 0L;
                }
            }
        label_50:
            if(v10 == 0L) {
                this.zzj().zzp().zza("Next upload time is 0");
                this.M().zzb();
                k5 k51 = this.e;
                s5.m(k51);
                k51.zzu();
                return;
            }
            if(!this.zzh().zzu()) {
                this.zzj().zzp().zza("No network");
                this.M().zza();
                k5 k52 = this.e;
                s5.m(k52);
                k52.zzu();
                return;
            }
            long v12 = this.i.zzb.zza();
            this.zze();
            long v13 = Math.max(0L, ((long)(((Long)D.zzr.zza(null)))));
            if(!this.zzp().B(v12, v13)) {
                v10 = Math.max(v10, v12 + v13);
            }
            this.M().zzb();
            long v14 = v10 - ((i)this.zzb()).currentTimeMillis();
            if(v14 <= 0L) {
                this.zze();
                v14 = Math.max(0L, ((long)(((Long)D.zzw.zza(null)))));
                this.i.zzc.zza(((i)this.zzb()).currentTimeMillis());
            }
            this.zzj().zzp().zza("Upload scheduled in approximately ms", v14);
            k5 k53 = this.e;
            s5.m(k53);
            k53.zza(v14);
            return;
        }
        this.zzj().zzp().zza("Nothing to upload or uploading impossible");
        this.M().zzb();
        k5 k54 = this.e;
        s5.m(k54);
        k54.zzu();
    }

    public final boolean x() {
        this.zzl().zzt();
        this.J();
        return this.zzf().zzx() || !TextUtils.isEmpty(this.zzf().f_());
    }

    public final f3 y(String s) {
        this.zzl().zzt();
        this.J();
        HashMap hashMap0 = this.B;
        f3 f30 = (f3)hashMap0.get(s);
        if(f30 == null) {
            f30 = this.zzf().zzg(s);
            if(f30 == null) {
                f30 = f3.zza;
            }
            this.zzl().zzt();
            this.J();
            hashMap0.put(s, f30);
            this.zzf().zza(s, f30);
        }
        return f30;
    }

    public final void z(zzae zzae0, zzo zzo0) {
        s.checkNotNull(zzae0);
        s.checkNotEmpty(zzae0.zza);
        s.checkNotNull(zzae0.zzb);
        s.checkNotNull(zzae0.zzc);
        s.checkNotEmpty(zzae0.zzc.zza);
        this.zzl().zzt();
        this.J();
        if(!s5.H(zzo0)) {
            return;
        }
        if(!zzo0.zzh) {
            this.b(zzo0);
            return;
        }
        zzae zzae1 = new zzae(zzae0);
        boolean z = false;
        zzae1.zze = false;
        this.zzf().zzp();
        try {
            zzae zzae2 = this.zzf().zzc(((String)s.checkNotNull(zzae1.zza)), zzae1.zzc.zza);
            D2 d20 = this.l;
            if(zzae2 != null && !zzae2.zzb.equals(zzae1.zzb)) {
                this.zzj().zzu().zza("Updating a conditional user property with different origin. name, origin, origin (from DB)", d20.zzk().g(zzae1.zzc.zza), zzae1.zzb, zzae2.zzb);
            }
            if(zzae2 != null && zzae2.zze) {
                zzae1.zzb = zzae2.zzb;
                zzae1.zzd = zzae2.zzd;
                zzae1.zzh = zzae2.zzh;
                zzae1.zzf = zzae2.zzf;
                zzae1.zzi = zzae2.zzi;
                zzae1.zze = true;
                zzae1.zzc = new zznb(zzae2.zzc.zzb, zzae1.zzc.zza(), zzae1.zzc.zza, zzae2.zzc.zze);
            }
            else if(TextUtils.isEmpty(zzae1.zzf)) {
                zzae1.zzc = new zznb(zzae1.zzd, zzae1.zzc.zza(), zzae1.zzc.zza, zzae1.zzc.zze);
                z = true;
                zzae1.zze = true;
            }
            if(zzae1.zze) {
                zznb zznb0 = zzae1.zzc;
                Object object0 = s.checkNotNull(zzae1.zza);
                String s = zzae1.zzb;
                Object object1 = s.checkNotNull(zznb0.zza());
                E5 e50 = new E5(((String)object0), s, zznb0.zza, zznb0.zzb, object1);
                Object object2 = e50.e;
                String s1 = e50.c;
                if(this.zzf().zza(e50)) {
                    this.zzj().zzc().zza("User property updated immediately", zzae1.zza, d20.zzk().g(s1), object2);
                }
                else {
                    this.zzj().zzg().zza("(2)Too many active user properties, ignoring", P1.c(zzae1.zza), d20.zzk().g(s1), object2);
                }
                if(z && zzae1.zzi != null) {
                    this.D(new zzbe(zzae1.zzi, zzae1.zzd), zzo0);
                }
            }
            if(this.zzf().zza(zzae1)) {
                this.zzj().zzc().zza("Conditional property added", zzae1.zza, d20.zzk().g(zzae1.zzc.zza), zzae1.zzc.zza());
            }
            else {
                this.zzj().zzg().zza("Too many conditional properties, ignoring", P1.c(zzae1.zza), d20.zzk().g(zzae1.zzc.zza), zzae1.zzc.zza());
            }
            this.zzf().zzw();
        }
        catch(Throwable throwable0) {
            this.zzf().zzu();
            throw throwable0;
        }
        this.zzf().zzu();
    }

    public static s5 zza(Context context0) {
        s.checkNotNull(context0);
        s.checkNotNull(context0.getApplicationContext());
        if(s5.H == null) {
            Class class0 = s5.class;
            __monitor_enter(class0);
            try {
                if(s5.H == null) {
                    s5.H = new s5(((C5)s.checkNotNull(new C5(context0))));
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(class0);
                throw throwable0;
            }
            __monitor_exit(class0);
        }
        return s5.H;
    }

    @Override  // com.google.android.gms.measurement.internal.e3
    public final Context zza() {
        return this.l.zza();
    }

    public final void zza(String s, k4 k40) {
        this.zzl().zzt();
        if(this.F == null || this.F.equals(s) || k40 != null) {
            this.F = s;
            this.E = k40;
        }
    }

    @Override  // com.google.android.gms.measurement.internal.e3
    public final y4.f zzb() {
        return ((D2)s.checkNotNull(this.l)).zzb();
    }

    public final N5 zzc() {
        N5 n50 = this.f;
        s5.m(n50);
        return n50;
    }

    @Override  // com.google.android.gms.measurement.internal.e3
    public final e zzd() {
        return this.l.zzd();
    }

    public final h zze() {
        return ((D2)s.checkNotNull(this.l)).zzf();
    }

    public final k zzf() {
        k k0 = this.c;
        s5.m(k0);
        return k0;
    }

    public final com.google.android.gms.measurement.internal.O1 zzg() {
        return this.l.zzk();
    }

    public final W1 zzh() {
        s5.m(this.b);
        return this.b;
    }

    public final n2 zzi() {
        s5.m(this.a);
        return this.a;
    }

    @Override  // com.google.android.gms.measurement.internal.e3
    public final P1 zzj() {
        return ((D2)s.checkNotNull(this.l)).zzj();
    }

    @Override  // com.google.android.gms.measurement.internal.e3
    public final w2 zzl() {
        return ((D2)s.checkNotNull(this.l)).zzl();
    }

    public final i4 zzm() {
        i4 i40 = this.h;
        s5.m(i40);
        return i40;
    }

    public final S4 zzn() {
        return this.i;
    }

    public final o5 zzo() {
        return this.j;
    }

    public final A5 zzp() {
        s5.m(this.g);
        return this.g;
    }

    public final H5 zzq() {
        return ((D2)s.checkNotNull(this.l)).zzt();
    }
}

