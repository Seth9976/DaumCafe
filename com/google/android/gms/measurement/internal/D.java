package com.google.android.gms.measurement.internal;

import androidx.collection.f;
import com.google.android.gms.internal.measurement.O1;
import com.google.android.gms.internal.measurement.P5;
import com.google.android.gms.internal.measurement.Q3;
import com.google.android.gms.internal.measurement.S1;
import com.google.android.gms.internal.measurement.e1;
import com.google.android.gms.internal.measurement.f2;
import com.google.android.gms.internal.measurement.g1;
import com.google.android.gms.internal.measurement.i1;
import com.google.android.gms.internal.measurement.k1;
import com.google.android.gms.internal.measurement.l1;
import com.google.android.gms.internal.measurement.zzew.zzd.zzb;
import com.google.android.gms.internal.measurement.zzew.zzf.zza;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import u4.s;

public final class d {
    public final String a;
    public final int b;
    public Boolean c;
    public Boolean d;
    public Long e;
    public Long f;
    public final int g;
    public final N5 h;
    public final Q3 i;

    public d(N5 n50, String s, int v, Q3 q30, int v1) {
        this.g = v1;
        this.h = n50;
        super();
        this.a = s;
        this.b = v;
        this.i = q30;
    }

    public static Boolean a(long v, i1 i10) {
        try {
            return d.d(new BigDecimal(v), i10, 0.0);
        }
        catch(NumberFormatException unused_ex) {
            return null;
        }
    }

    public static Boolean b(Boolean boolean0, boolean z) {
        if(boolean0 == null) {
            return null;
        }
        return boolean0.booleanValue() == z ? false : true;
    }

    public static Boolean c(String s, l1 l10, P1 p10) {
        List list0;
        s.checkNotNull(l10);
        if(s == null) {
            return null;
        }
        if(l10.zzj() && l10.zzb() != zzew.zzf.zza.zza) {
            zzew.zzf.zza zzew$zzf$zza0 = zzew.zzf.zza.zzg;
            if(l10.zzb() == zzew$zzf$zza0) {
                if(l10.zza() == 0) {
                    return null;
                }
            }
            else if(!l10.zzi()) {
                return null;
            }
            zzew.zzf.zza zzew$zzf$zza1 = l10.zzb();
            boolean z = l10.zzg();
            String s1 = z || zzew$zzf$zza1 == zzew.zzf.zza.zzb || zzew$zzf$zza1 == zzew$zzf$zza0 ? l10.zze() : l10.zze().toUpperCase(Locale.ENGLISH);
            if(l10.zza() == 0) {
                list0 = null;
            }
            else {
                list0 = l10.zzf();
                if(!z) {
                    ArrayList arrayList0 = new ArrayList(list0.size());
                    for(Object object0: list0) {
                        arrayList0.add(((String)object0).toUpperCase(Locale.ENGLISH));
                    }
                    list0 = Collections.unmodifiableList(arrayList0);
                }
            }
            zzew.zzf.zza zzew$zzf$zza2 = zzew.zzf.zza.zzb;
            String s2 = zzew$zzf$zza1 == zzew$zzf$zza2 ? s1 : null;
            if(zzew$zzf$zza1 == zzew.zzf.zza.zzg) {
                if(list0 != null && !list0.isEmpty()) {
                    goto label_31;
                }
                return null;
            }
            else if(s1 != null) {
            label_31:
                if(!z && zzew$zzf$zza1 != zzew$zzf$zza2) {
                    s = s.toUpperCase(Locale.ENGLISH);
                }
                switch(M5.a[zzew$zzf$zza1.ordinal()]) {
                    case 1: {
                        if(s2 != null) {
                            try {
                                return Boolean.valueOf(Pattern.compile(s2, (z ? 0 : 66)).matcher(s).matches());
                            }
                            catch(PatternSyntaxException unused_ex) {
                                if(p10 != null) {
                                    p10.zzu().zza("Invalid regular expression in REGEXP audience filter. expression", s2);
                                }
                            }
                        }
                        break;
                    }
                    case 2: {
                        return Boolean.valueOf(s.startsWith(s1));
                    }
                    case 3: {
                        return Boolean.valueOf(s.endsWith(s1));
                    }
                    case 4: {
                        return Boolean.valueOf(s.contains(s1));
                    }
                    case 5: {
                        return Boolean.valueOf(s.equals(s1));
                    }
                    case 6: {
                        return list0 == null ? null : Boolean.valueOf(list0.contains(s));
                    }
                    default: {
                        return null;
                    }
                }
            }
        }
        return null;
    }

    public static Boolean d(BigDecimal bigDecimal0, i1 i10, double f) {
        BigDecimal bigDecimal4;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal2;
        s.checkNotNull(i10);
        if(i10.zzh() && i10.zza() != zzew.zzd.zzb.zza) {
            zzew.zzd.zzb zzew$zzd$zzb0 = zzew.zzd.zzb.zze;
            if(i10.zza() == zzew$zzd$zzb0) {
                if(!i10.zzl() || !i10.zzk()) {
                    return null;
                }
            }
            else if(!i10.zzi()) {
                return null;
            }
            zzew.zzd.zzb zzew$zzd$zzb1 = i10.zza();
            if(i10.zza() == zzew$zzd$zzb0) {
                if(A5.E(i10.zzf()) && A5.E(i10.zze())) {
                    try {
                        BigDecimal bigDecimal1 = new BigDecimal(i10.zzf());
                        bigDecimal2 = new BigDecimal(i10.zze());
                        bigDecimal3 = bigDecimal1;
                        bigDecimal4 = null;
                        goto label_22;
                    }
                    catch(NumberFormatException unused_ex) {
                    }
                }
                return null;
            }
            else {
                if(!A5.E(i10.zzd())) {
                    return null;
                }
                try {
                    bigDecimal4 = new BigDecimal(i10.zzd());
                    bigDecimal3 = null;
                    bigDecimal2 = null;
                }
                catch(NumberFormatException unused_ex) {
                    return null;
                }
            }
        label_22:
            if(zzew$zzd$zzb1 == zzew$zzd$zzb0) {
                if(bigDecimal3 != null) {
                    goto label_26;
                }
                return null;
            }
            else if(bigDecimal4 != null) {
            label_26:
                boolean z = false;
                switch(M5.b[zzew$zzd$zzb1.ordinal()]) {
                    case 1: {
                        if(bigDecimal4 != null) {
                            if(bigDecimal0.compareTo(bigDecimal4) < 0) {
                                z = true;
                            }
                            return Boolean.valueOf(z);
                        }
                        break;
                    }
                    case 2: {
                        if(bigDecimal4 != null) {
                            if(bigDecimal0.compareTo(bigDecimal4) > 0) {
                                z = true;
                            }
                            return Boolean.valueOf(z);
                        }
                        break;
                    }
                    case 3: {
                        if(bigDecimal4 != null) {
                            if(f != 0.0) {
                                if(bigDecimal0.compareTo(bigDecimal4.subtract(new BigDecimal(f).multiply(new BigDecimal(2)))) > 0 && bigDecimal0.compareTo(bigDecimal4.add(new BigDecimal(f).multiply(new BigDecimal(2)))) < 0) {
                                    z = true;
                                }
                                return Boolean.valueOf(z);
                            }
                            if(bigDecimal0.compareTo(bigDecimal4) == 0) {
                                z = true;
                            }
                            return Boolean.valueOf(z);
                        }
                        break;
                    }
                    case 4: {
                        if(bigDecimal3 == null) {
                            return null;
                        }
                        if(bigDecimal0.compareTo(bigDecimal3) >= 0 && bigDecimal0.compareTo(bigDecimal2) <= 0) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    }
                    default: {
                        return null;
                    }
                }
            }
        }
        return null;
    }

    public boolean e(Long long0, Long long1, O1 o10, long v, y y0, boolean z) {
        Boolean boolean4;
        Iterator iterator1;
        HashSet hashSet0;
        Boolean boolean1;
        boolean z1 = P5.zza();
        String s = this.a;
        N5 n50 = this.h;
        boolean z2 = z1 && n50.zze().zzf(s, D.zzbh);
        e1 e10 = (e1)this.i;
        long v1 = e10.zzj() ? y0.e : v;
        boolean z3 = n50.zzj().g(2);
        int v2 = this.b;
        if(z3) {
            n50.zzj().zzp().zza("Evaluating filter. audience, filter, event", v2, (e10.zzl() ? e10.zzb() : null), n50.zzi().c(e10.zzf()));
            R1 r10 = n50.zzj().zzp();
            A5 a50 = n50.g_();
            a50.getClass();
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append("\nevent_filter {\n");
            if(e10.zzl()) {
                A5.x(stringBuilder0, 0, "filter_id", e10.zzb());
            }
            A5.x(stringBuilder0, 0, "event_name", a50.zzi().c(e10.zzf()));
            String s1 = A5.k(e10.zzh(), e10.zzi(), e10.zzj());
            if(!s1.isEmpty()) {
                A5.x(stringBuilder0, 0, "filter_type", s1);
            }
            if(e10.zzk()) {
                A5.w(stringBuilder0, 1, "event_count_filter", e10.zze());
            }
            if(e10.zza() > 0) {
                stringBuilder0.append("  filters {\n");
                for(Object object0: e10.zzg()) {
                    a50.v(stringBuilder0, 2, ((g1)object0));
                }
            }
            A5.o(1, stringBuilder0);
            stringBuilder0.append("}\n}\n");
            r10.zza("Filter definition", stringBuilder0.toString());
        }
        if(e10.zzl() && e10.zzb() <= 0x100) {
            boolean z4 = e10.zzh() || e10.zzi() || e10.zzj();
            if(z && !z4) {
                n50.zzj().zzp().zza("Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", v2, (e10.zzl() ? e10.zzb() : null));
                return true;
            }
            String s2 = o10.zzg();
            if(e10.zzk()) {
                Boolean boolean0 = d.a(v1, e10.zze());
                if(boolean0 == null) {
                    boolean1 = null;
                }
                else if(!boolean0.booleanValue()) {
                    boolean1 = Boolean.FALSE;
                }
                else {
                    hashSet0 = new HashSet();
                    iterator1 = e10.zzg().iterator();
                    goto label_52;
                }
            }
            else {
                hashSet0 = new HashSet();
                iterator1 = e10.zzg().iterator();
            label_52:
                while(iterator1.hasNext()) {
                    Object object1 = iterator1.next();
                    if(((g1)object1).zze().isEmpty()) {
                        n50.zzj().zzu().zza("null or empty param name in filter. event", n50.zzi().c(s2));
                        boolean1 = null;
                        goto label_135;
                    }
                    hashSet0.add(((g1)object1).zze());
                }
                f f0 = new f();
                for(Object object2: o10.zzh()) {
                    S1 s10 = (S1)object2;
                    if(!hashSet0.contains(s10.zzg())) {
                        continue;
                    }
                    if(s10.zzl()) {
                        f0.put(s10.zzg(), (s10.zzl() ? s10.zzd() : null));
                        continue;
                    }
                    if(s10.zzj()) {
                        f0.put(s10.zzg(), (s10.zzj() ? s10.zza() : null));
                        continue;
                    }
                    if(s10.zzn()) {
                        f0.put(s10.zzg(), s10.zzh());
                        continue;
                    }
                    n50.zzj().zzu().zza("Unknown value for param. event, param", n50.zzi().c(s2), n50.zzi().f(s10.zzg()));
                    boolean1 = null;
                    goto label_135;
                }
                for(Object object3: e10.zzg()) {
                    g1 g10 = (g1)object3;
                    boolean z5 = g10.zzg() && g10.zzf();
                    String s3 = g10.zze();
                    if(s3.isEmpty()) {
                        n50.zzj().zzu().zza("Event has empty param name. event", n50.zzi().c(s2));
                    }
                    else {
                        Object object4 = f0.get(s3);
                        if(object4 instanceof Long) {
                            if(!g10.zzh()) {
                                n50.zzj().zzu().zza("No number filter for long param. event, param", n50.zzi().c(s2), n50.zzi().f(s3));
                                boolean1 = null;
                                goto label_135;
                            }
                            Boolean boolean2 = d.a(((long)(((Long)object4))), g10.zzc());
                            if(boolean2 == null) {
                                boolean1 = null;
                                goto label_135;
                            }
                            if(boolean2.booleanValue() != z5) {
                                continue;
                            }
                            boolean1 = Boolean.FALSE;
                            goto label_135;
                        }
                        if(object4 instanceof Double) {
                            if(!g10.zzh()) {
                                n50.zzj().zzu().zza("No number filter for double param. event, param", n50.zzi().c(s2), n50.zzi().f(s3));
                                boolean1 = null;
                                goto label_135;
                            }
                            double f1 = (double)(((Double)object4));
                            i1 i10 = g10.zzc();
                            try {
                                Boolean boolean3 = null;
                                boolean3 = d.d(new BigDecimal(f1), i10, Math.ulp(f1));
                            }
                            catch(NumberFormatException unused_ex) {
                            }
                            if(boolean3 == null) {
                                boolean1 = null;
                                goto label_135;
                            }
                            if(boolean3.booleanValue() != z5) {
                                continue;
                            }
                            boolean1 = Boolean.FALSE;
                            goto label_135;
                        }
                        if(!(object4 instanceof String)) {
                            goto label_127;
                        }
                        if(g10.zzj()) {
                            boolean4 = d.c(((String)object4), g10.zzd(), n50.zzj());
                        }
                        else {
                            if(!g10.zzh()) {
                                n50.zzj().zzu().zza("No filter for String param. event, param", n50.zzi().c(s2), n50.zzi().f(s3));
                                boolean1 = null;
                                goto label_135;
                            }
                            String s4 = (String)object4;
                            if(!A5.E(s4)) {
                                n50.zzj().zzu().zza("Invalid param value for number filter. event, param", n50.zzi().c(s2), n50.zzi().f(s3));
                                boolean1 = null;
                                goto label_135;
                            }
                            i1 i11 = g10.zzc();
                            boolean4 = null;
                            if(A5.E(s4)) {
                                try {
                                    boolean4 = d.d(new BigDecimal(s4), i11, 0.0);
                                }
                                catch(NumberFormatException unused_ex) {
                                }
                            }
                        }
                        if(boolean4 == null) {
                            boolean1 = null;
                            goto label_135;
                        }
                        if(boolean4.booleanValue() != z5) {
                            continue;
                        }
                        boolean1 = Boolean.FALSE;
                        goto label_135;
                    }
                    boolean1 = null;
                    goto label_135;
                label_127:
                    if(object4 == null) {
                        n50.zzj().zzp().zza("Missing param for filter. event, param", n50.zzi().c(s2), n50.zzi().f(s3));
                        boolean1 = Boolean.FALSE;
                    }
                    else {
                        n50.zzj().zzu().zza("Unknown param type. event, param", n50.zzi().c(s2), n50.zzi().f(s3));
                        boolean1 = null;
                    }
                    goto label_135;
                }
                boolean1 = Boolean.TRUE;
            }
        label_135:
            R1 r11 = n50.zzj().zzp();
            String s5 = boolean1 == null ? "null" : boolean1;
            r11.zza("Event filter result", s5);
            if(boolean1 == null) {
                return false;
            }
            this.c = Boolean.TRUE;
            if(!boolean1.booleanValue()) {
                return true;
            }
            this.d = Boolean.TRUE;
            if(z4 && o10.zzk()) {
                Long long2 = o10.zzd();
                if(e10.zzi()) {
                    if(z2 && e10.zzk()) {
                        long2 = long0;
                    }
                    this.f = long2;
                    return true;
                }
                if(z2 && e10.zzk()) {
                    long2 = long1;
                }
                this.e = long2;
            }
            return true;
        }
        n50.zzj().zzu().zza("Invalid event filter ID. appId, id", P1.c(s), String.valueOf((e10.zzl() ? e10.zzb() : null)));
        return false;
    }

    public boolean f(Long long0, Long long1, f2 f20, boolean z) {
        boolean z1 = P5.zza();
        N5 n50 = this.h;
        boolean z2 = z1 && n50.zze().zzf(this.a, D.zzbf);
        k1 k10 = (k1)this.i;
        boolean z3 = k10.zzh();
        boolean z4 = k10.zzf() || k10.zzg() || z3;
        Integer integer0 = null;
        if(z && !z4) {
            R1 r10 = n50.zzj().zzp();
            Integer integer1 = this.b;
            if(k10.zzi()) {
                integer0 = k10.zza();
            }
            r10.zza("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", integer1, integer0);
            return true;
        }
        g1 g10 = k10.zzb();
        boolean z5 = g10.zzf();
        if(!f20.zzk()) {
            if(!f20.zzi()) {
                if(!f20.zzm()) {
                    n50.zzj().zzu().zza("User property has no value, property", n50.zzi().g(f20.zzg()));
                }
                else if(g10.zzj()) {
                    integer0 = d.b(d.c(f20.zzh(), g10.zzd(), n50.zzj()), z5);
                }
                else if(!g10.zzh()) {
                    n50.zzj().zzu().zza("No string or number filter defined. property", n50.zzi().g(f20.zzg()));
                }
                else if(A5.E(f20.zzh())) {
                    String s = f20.zzh();
                    i1 i11 = g10.zzc();
                    if(A5.E(s)) {
                        try {
                            integer0 = d.d(new BigDecimal(s), i11, 0.0);
                        }
                        catch(NumberFormatException unused_ex) {
                        }
                    }
                    integer0 = d.b(((Boolean)integer0), z5);
                }
                else {
                    n50.zzj().zzu().zza("Invalid user property value for Numeric number filter. property, value", n50.zzi().g(f20.zzg()), f20.zzh());
                }
            }
            else if(!g10.zzh()) {
                n50.zzj().zzu().zza("No number filter for double property. property", n50.zzi().g(f20.zzg()));
            }
            else {
                double f = f20.zza();
                i1 i10 = g10.zzc();
                try {
                    integer0 = d.d(new BigDecimal(f), i10, Math.ulp(f));
                }
                catch(NumberFormatException unused_ex) {
                }
                integer0 = d.b(((Boolean)integer0), z5);
            }
        }
        else if(!g10.zzh()) {
            n50.zzj().zzu().zza("No number filter for long property. property", n50.zzi().g(f20.zzg()));
        }
        else {
            integer0 = d.b(d.a(f20.zzc(), g10.zzc()), z5);
        }
        R1 r11 = n50.zzj().zzp();
        String s1 = integer0 == null ? "null" : integer0;
        r11.zza("Property filter result", s1);
        if(integer0 == null) {
            return false;
        }
        this.c = Boolean.TRUE;
        if(z3 && !((Boolean)integer0).booleanValue()) {
            return true;
        }
        if(!z || k10.zzf()) {
            this.d = integer0;
        }
        if(((Boolean)integer0).booleanValue() && z4 && f20.zzl()) {
            long v = long0 == null ? f20.zzd() : ((long)long0);
            if(z2 && k10.zzf() && !k10.zzg() && long1 != null) {
                v = (long)long1;
            }
            if(k10.zzg()) {
                this.f = v;
                return true;
            }
            this.e = v;
        }
        return true;
    }
}

