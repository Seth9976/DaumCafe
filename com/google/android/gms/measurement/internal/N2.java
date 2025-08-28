package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.collection.f;
import com.google.android.gms.internal.measurement.B1;
import com.google.android.gms.internal.measurement.B;
import com.google.android.gms.internal.measurement.M3;
import com.google.android.gms.internal.measurement.Q3;
import com.google.android.gms.internal.measurement.b1;
import com.google.android.gms.internal.measurement.c1;
import com.google.android.gms.internal.measurement.d1;
import com.google.android.gms.internal.measurement.e1;
import com.google.android.gms.internal.measurement.f1;
import com.google.android.gms.internal.measurement.g1;
import com.google.android.gms.internal.measurement.j1;
import com.google.android.gms.internal.measurement.k1;
import com.google.android.gms.internal.measurement.k2;
import com.google.android.gms.internal.measurement.l2;
import com.google.android.gms.internal.measurement.q1;
import com.google.android.gms.internal.measurement.t1;
import com.google.android.gms.internal.measurement.u1;
import com.google.android.gms.internal.measurement.v1;
import com.google.android.gms.internal.measurement.x1;
import com.google.android.gms.internal.measurement.y1;
import com.google.android.gms.internal.measurement.zzc;
import com.google.android.gms.internal.measurement.zzfc.zza.zzd;
import com.google.android.gms.internal.measurement.zzfc.zza.zze;
import com.google.android.gms.internal.measurement.zzjq;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import u4.s;

public final class n2 extends p5 implements j {
    public final f d;
    public final f e;
    public final f f;
    public final f g;
    public final f h;
    public final f i;
    public final t2 j;
    public final s2 k;
    public final f l;
    public final f m;
    public final f n;

    public n2(s5 s50) {
        super(s50);
        this.d = new f();
        this.e = new f();
        this.f = new f();
        this.g = new f();
        this.h = new f();
        this.l = new f();
        this.m = new f();
        this.n = new f();
        this.i = new f();
        this.j = new t2(this);
        this.k = new s2(this);
    }

    public static f a(y1 y10) {
        f f0 = new f();
        if(y10 != null) {
            for(Object object0: y10.zzn()) {
                f0.put(((B1)object0).zzb(), ((B1)object0).zzc());
            }
        }
        return f0;
    }

    public final y1 b(String s, byte[] arr_b) {
        if(arr_b == null) {
            return y1.zzg();
        }
        try {
            y1 y10 = (y1)(((Q3)((x1)A5.f(y1.zze(), arr_b)).zzah()));
            R1 r10 = this.zzj().zzp();
            String s1 = null;
            Long long0 = y10.zzs() ? y10.zzc() : null;
            if(y10.zzq()) {
                s1 = y10.zzi();
            }
            r10.zza("Parsed config. version, gmp_app_id", long0, s1);
            return y10;
        }
        catch(zzjq zzjq0) {
        }
        catch(RuntimeException runtimeException0) {
            this.zzj().zzu().zza("Unable to merge remote config. appId", P1.c(s), runtimeException0);
            return y1.zzg();
        }
        this.zzj().zzu().zza("Unable to merge remote config. appId", P1.c(s), zzjq0);
        return y1.zzg();
    }

    public static zzif.zza c(zzfc.zza.zze zzfc$zza$zze0) {
        switch(u2.b[zzfc$zza$zze0.ordinal()]) {
            case 1: {
                return zzif.zza.zza;
            }
            case 2: {
                return zzif.zza.zzb;
            }
            case 3: {
                return zzif.zza.zzc;
            }
            case 4: {
                return zzif.zza.zzd;
            }
            default: {
                return null;
            }
        }
    }

    public final void d(String s, x1 x10) {
        HashSet hashSet0 = new HashSet();
        f f0 = new f();
        f f1 = new f();
        f f2 = new f();
        if(x10 != null) {
            for(Object object0: x10.zze()) {
                hashSet0.add(((u1)object0).zzb());
            }
            for(int v = 0; v < x10.zza(); ++v) {
                v1 v10 = (v1)x10.zza(v).zzby();
                if(v10.zzb().isEmpty()) {
                    this.zzj().zzu().zza("EventConfig contained null event name");
                }
                else {
                    String s1 = v10.zzb();
                    String s2 = g3.zzb(v10.zzb());
                    if(!TextUtils.isEmpty(s2)) {
                        v10 = v10.zza(s2);
                        x10.zza(v, v10);
                    }
                    if(v10.zze() && v10.zzc()) {
                        f0.put(s1, Boolean.TRUE);
                    }
                    if(v10.zzf() && v10.zzd()) {
                        f1.put(v10.zzb(), Boolean.TRUE);
                    }
                    if(v10.zzg()) {
                        if(v10.zza() < 2 || v10.zza() > 0xFFFF) {
                            this.zzj().zzu().zza("Invalid sampling rate. Event name, sample rate", v10.zzb(), v10.zza());
                        }
                        else {
                            f2.put(v10.zzb(), v10.zza());
                        }
                    }
                }
            }
        }
        this.e.put(s, hashSet0);
        this.f.put(s, f0);
        this.g.put(s, f1);
        this.i.put(s, f2);
    }

    public final void e(String s, y1 y10) {
        t2 t20 = this.j;
        if(y10.zza() == 0) {
            t20.remove(s);
            return;
        }
        this.zzj().zzp().zza("EES programs found", y10.zza());
        l2 l20 = (l2)y10.zzm().get(0);
        try {
            B b0 = new B();
            b0.zza("internal.remoteConfig", new o2(this, s));
            b0.zza("internal.appMetadata", new r2(this, s));
            b0.zza("internal.logger", new q2(this));
            b0.zza(l20);
            t20.put(s, b0);
            this.zzj().zzp().zza("EES program loaded for appId, activities", s, l20.zza().zza());
            for(Object object0: l20.zza().zzd()) {
                this.zzj().zzp().zza("EES program activity", ((k2)object0).zzb());
            }
        }
        catch(zzc unused_ex) {
            this.zzj().zzg().zza("Failed to load EES program. appId", s);
        }
    }

    public final boolean f(String s, String s1, String s2, byte[] arr_b) {
        byte[] arr_b1;
        boolean z;
        this.zzak();
        this.zzt();
        s.checkNotEmpty(s);
        x1 x10 = (x1)this.b(s, arr_b).zzby();
        if(x10 == null) {
            return false;
        }
        this.d(s, x10);
        this.e(s, ((y1)(((Q3)x10.zzah()))));
        f f0 = this.h;
        f0.put(s, ((y1)(((Q3)x10.zzah()))));
        String s3 = x10.zzc();
        this.l.put(s, s3);
        this.m.put(s, s1);
        this.n.put(s, s2);
        f f1 = n2.a(((y1)(((Q3)x10.zzah()))));
        this.d.put(s, f1);
        k k0 = this.zzh();
        ArrayList arrayList0 = new ArrayList(x10.zzd());
        k0.getClass();
        s.checkNotNull(arrayList0);
        int v1 = 0;
        for(int v = 0; v1 < arrayList0.size(); v = 0) {
            b1 b10 = (b1)((c1)arrayList0.get(v1)).zzby();
            if(b10.zza() != 0) {
                while(v < b10.zza()) {
                    d1 d10 = (d1)b10.zza(v).zzby();
                    d1 d11 = (d1)(((M3)d10.clone()));
                    String s4 = g3.zzb(d10.zzb());
                    if(s4 == null) {
                        z = false;
                    }
                    else {
                        d11.zza(s4);
                        z = true;
                    }
                    for(int v2 = 0; v2 < d10.zza(); ++v2) {
                        g1 g10 = d10.zza(v2);
                        String s5 = i3.zza(g10.zze());
                        if(s5 != null) {
                            d11.zza(v2, ((g1)(((Q3)((f1)g10.zzby()).zza(s5).zzah()))));
                            z = true;
                        }
                    }
                    if(z) {
                        b1 b11 = b10.zza(v, d11);
                        arrayList0.set(v1, ((c1)(((Q3)b11.zzah()))));
                        b10 = b11;
                    }
                    ++v;
                }
            }
            if(b10.zzb() != 0) {
                for(int v3 = 0; v3 < b10.zzb(); ++v3) {
                    k1 k10 = b10.zzb(v3);
                    String s6 = h3.zza(k10.zze());
                    if(s6 != null) {
                        b1 b12 = b10.zza(v3, ((j1)k10.zzby()).zza(s6));
                        arrayList0.set(v1, ((c1)(((Q3)b12.zzah()))));
                        b10 = b12;
                    }
                }
            }
            ++v1;
        }
        k0.zzak();
        k0.zzt();
        s.checkNotEmpty(s);
        s.checkNotNull(arrayList0);
        SQLiteDatabase sQLiteDatabase0 = k0.a();
        sQLiteDatabase0.beginTransaction();
        try {
            k0.zzak();
            k0.zzt();
            s.checkNotEmpty(s);
            SQLiteDatabase sQLiteDatabase1 = k0.a();
            sQLiteDatabase1.delete("property_filters", "app_id=?", new String[]{s});
            sQLiteDatabase1.delete("event_filters", "app_id=?", new String[]{s});
            Iterator iterator0 = arrayList0.iterator();
        label_76:
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                c1 c10 = (c1)object0;
                k0.zzak();
                k0.zzt();
                s.checkNotEmpty(s);
                s.checkNotNull(c10);
                if(c10.zzg()) {
                    int v4 = c10.zza();
                    Iterator iterator1 = c10.zze().iterator();
                    do {
                        if(!iterator1.hasNext()) {
                            Iterator iterator2 = c10.zzf().iterator();
                            do {
                                if(!iterator2.hasNext()) {
                                    boolean z1 = true;
                                    for(Object object1: c10.zze()) {
                                        if(!k0.h(s, v4, ((e1)object1))) {
                                            z1 = false;
                                            break;
                                        }
                                    }
                                    if(z1) {
                                        for(Object object2: c10.zzf()) {
                                            if(!k0.i(s, v4, ((k1)object2))) {
                                                z1 = false;
                                                break;
                                            }
                                            if(false) {
                                                break;
                                            }
                                        }
                                    }
                                    if(z1) {
                                        continue label_76;
                                    }
                                    k0.zzak();
                                    k0.zzt();
                                    s.checkNotEmpty(s);
                                    SQLiteDatabase sQLiteDatabase2 = k0.a();
                                    sQLiteDatabase2.delete("property_filters", "app_id=? and audience_id=?", new String[]{s, String.valueOf(v4)});
                                    sQLiteDatabase2.delete("event_filters", "app_id=? and audience_id=?", new String[]{s, String.valueOf(v4)});
                                    continue label_76;
                                }
                                Object object3 = iterator2.next();
                            }
                            while(((k1)object3).zzi());
                            k0.zzj().zzu().zza("Property filter with no ID. Audience definition ignored. appId, audienceId", P1.c(s), v4);
                            continue label_76;
                        }
                        Object object4 = iterator1.next();
                    }
                    while(((e1)object4).zzl());
                    k0.zzj().zzu().zza("Event filter with no ID. Audience definition ignored. appId, audienceId", P1.c(s), v4);
                }
                else {
                    k0.zzj().zzu().zza("Audience with no ID. appId", P1.c(s));
                }
            }
            ArrayList arrayList1 = new ArrayList();
            for(Object object5: arrayList0) {
                c1 c11 = (c1)object5;
                arrayList1.add((c11.zzg() ? c11.zza() : null));
            }
            k0.k(s, arrayList1);
            sQLiteDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            sQLiteDatabase0.endTransaction();
            throw throwable0;
        }
        sQLiteDatabase0.endTransaction();
        try {
            x10.zzb();
            arr_b1 = ((y1)(((Q3)x10.zzah()))).zzbv();
        }
        catch(RuntimeException runtimeException0) {
            this.zzj().zzu().zza("Unable to serialize reduced-size config. Storing full config instead. appId", P1.c(s), runtimeException0);
            arr_b1 = arr_b;
        }
        k k1 = this.zzh();
        s.checkNotEmpty(s);
        k1.zzt();
        k1.zzak();
        ContentValues contentValues0 = new ContentValues();
        contentValues0.put("remote_config", arr_b1);
        contentValues0.put("config_last_modified_time", s1);
        contentValues0.put("e_tag", s2);
        try {
            if(((long)k1.a().update("apps", contentValues0, "app_id = ?", new String[]{s})) == 0L) {
                k1.zzj().zzg().zza("Failed to update remote config (got 0). appId", P1.c(s));
            }
        }
        catch(SQLiteException sQLiteException0) {
            k1.zzj().zzg().zza("Error storing remote config. appId", P1.c(s), sQLiteException0);
        }
        f0.put(s, ((y1)(((Q3)x10.zzah()))));
        return true;
    }

    public final int g(String s, String s1) {
        this.zzt();
        this.o(s);
        Map map0 = (Map)this.i.get(s);
        if(map0 != null) {
            Integer integer0 = (Integer)map0.get(s1);
            return integer0 == null ? 1 : ((int)integer0);
        }
        return 1;
    }

    @Override  // com.google.android.gms.measurement.internal.m5
    public final A5 g_() {
        return super.g_();
    }

    public final t1 h(String s) {
        this.zzt();
        this.o(s);
        y1 y10 = this.j(s);
        return y10 == null || !y10.zzp() ? null : y10.zzd();
    }

    public final boolean i(String s, zzif.zza zzif$zza0) {
        this.zzt();
        this.o(s);
        t1 t10 = this.h(s);
        if(t10 == null) {
            return false;
        }
        for(Object object0: t10.zzd()) {
            q1 q10 = (q1)object0;
            if(zzif$zza0 == n2.c(q10.zzc())) {
                return q10.zzb() == zzfc.zza.zzd.zzb;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    public final y1 j(String s) {
        this.zzak();
        this.zzt();
        s.checkNotEmpty(s);
        this.o(s);
        return (y1)this.h.get(s);
    }

    public final boolean k(String s, String s1) {
        this.zzt();
        this.o(s);
        if("ecommerce_purchase".equals(s1)) {
            return true;
        }
        if(!"purchase".equals(s1) && !"refund".equals(s1)) {
            Map map0 = (Map)this.g.get(s);
            if(map0 != null) {
                Boolean boolean0 = (Boolean)map0.get(s1);
                return boolean0 == null ? false : boolean0.booleanValue();
            }
            return false;
        }
        return true;
    }

    public final boolean l(String s, String s1) {
        this.zzt();
        this.o(s);
        if("1".equals(this.zza(s, "measurement.upload.blacklist_internal")) && H5.L(s1)) {
            return true;
        }
        if("1".equals(this.zza(s, "measurement.upload.blacklist_public")) && H5.M(s1)) {
            return true;
        }
        Map map0 = (Map)this.f.get(s);
        if(map0 != null) {
            Boolean boolean0 = (Boolean)map0.get(s1);
            return boolean0 == null ? false : boolean0.booleanValue();
        }
        return false;
    }

    public final boolean m(String s) {
        this.zzt();
        this.o(s);
        return this.e.get(s) != null && ((Set)this.e.get(s)).contains("app_instance_id");
    }

    public final boolean n(String s) {
        this.zzt();
        this.o(s);
        return this.e.get(s) != null && (((Set)this.e.get(s)).contains("os_version") || ((Set)this.e.get(s)).contains("device_info"));
    }

    public final void o(String s) {
        this.zzak();
        this.zzt();
        s.checkNotEmpty(s);
        f f0 = this.h;
        if(f0.get(s) == null) {
            m m0 = this.zzh().zze(s);
            f f1 = this.n;
            f f2 = this.m;
            f f3 = this.l;
            f f4 = this.d;
            if(m0 == null) {
                f4.put(s, null);
                this.f.put(s, null);
                this.e.put(s, null);
                this.g.put(s, null);
                f0.put(s, null);
                f3.put(s, null);
                f2.put(s, null);
                f1.put(s, null);
                this.i.put(s, null);
                return;
            }
            x1 x10 = (x1)this.b(s, m0.a).zzby();
            this.d(s, x10);
            f4.put(s, n2.a(((y1)(((Q3)x10.zzah())))));
            f0.put(s, ((y1)(((Q3)x10.zzah()))));
            this.e(s, ((y1)(((Q3)x10.zzah()))));
            f3.put(s, x10.zzc());
            f2.put(s, m0.b);
            f1.put(s, m0.c);
        }
    }

    public final long zza(String s) {
        String s1 = this.zza(s, "measurement.account.time_zone_offset_minutes");
        if(!TextUtils.isEmpty(s1)) {
            try {
                return Long.parseLong(s1);
            }
            catch(NumberFormatException numberFormatException0) {
                this.zzj().zzu().zza("Unable to parse timezone offset. appId", P1.c(s), numberFormatException0);
            }
        }
        return 0L;
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final Context zza() {
        return super.zza();
    }

    @Override  // com.google.android.gms.measurement.internal.j
    public final String zza(String s, String s1) {
        this.zzt();
        this.o(s);
        Map map0 = (Map)this.d.get(s);
        return map0 == null ? null : ((String)map0.get(s1));
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final y4.f zzb() {
        return super.zzb();
    }

    @Override  // com.google.android.gms.measurement.internal.p5
    public final boolean zzc() {
        return false;
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final e zzd() {
        return super.zzd();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final h zze() {
        return super.zze();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final w zzf() {
        return super.zzf();
    }

    @Override  // com.google.android.gms.measurement.internal.m5
    public final N5 zzg() {
        return super.zzg();
    }

    @Override  // com.google.android.gms.measurement.internal.m5
    public final k zzh() {
        return super.zzh();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final O1 zzi() {
        return super.zzi();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final P1 zzj() {
        return super.zzj();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final b2 zzk() {
        return super.zzk();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final w2 zzl() {
        return super.zzl();
    }

    public final boolean zzl(String s) {
        if(TextUtils.isEmpty(s)) {
            return false;
        }
        y1 y10 = (y1)this.h.get(s);
        return y10 == null ? false : y10.zza() != 0;
    }

    @Override  // com.google.android.gms.measurement.internal.m5
    public final n2 zzm() {
        return super.zzm();
    }

    @Override  // com.google.android.gms.measurement.internal.m5
    public final S4 zzn() {
        return super.zzn();
    }

    @Override  // com.google.android.gms.measurement.internal.m5
    public final o5 zzo() {
        return super.zzo();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final H5 zzq() {
        return super.zzq();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final void zzr() {
        super.zzr();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final void zzs() {
        super.zzs();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final void zzt() {
        super.zzt();
    }
}

