package com.google.android.gms.internal.measurement;

import androidx.compose.animation.j0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class t implements r, Iterable {
    public final String b;

    public t(String s) {
        super();
        if(s == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.b = s;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof t ? this.b.equals(((t)object0).b) : false;
    }

    @Override
    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public final Iterator iterator() {
        return new v(this);
    }

    @Override
    public final String toString() {
        return j0.r(new StringBuilder("\""), this.b, "\"");
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final r zza(String s, V2 v20, List list0) {
        int v6;
        int v1;
        int v;
        if(!"charAt".equals(s) && !"concat".equals(s) && !"hasOwnProperty".equals(s) && !"indexOf".equals(s) && !"lastIndexOf".equals(s) && !"match".equals(s) && !"replace".equals(s) && !"search".equals(s) && !"slice".equals(s) && !"split".equals(s) && !"substring".equals(s) && !"toLowerCase".equals(s) && !"toLocaleLowerCase".equals(s) && !"toString".equals(s) && !"toUpperCase".equals(s) && !"toLocaleUpperCase".equals(s) && !"trim".equals(s)) {
            throw new IllegalArgumentException(s + " is not a String function");
        }
        s.getClass();
        String s1 = this.b;
        switch(s.hashCode()) {
            case 0x95535C81: {
                v = s.equals("hasOwnProperty") ? 0 : -1;
                break;
            }
            case -1776922004: {
                v = s.equals("toString") ? 1 : -1;
                break;
            }
            case 0xA8AECC9C: {
                v = s.equals("toLocaleLowerCase") ? 2 : -1;
                break;
            }
            case 0xAED71E29: {
                v = s.equals("charAt") ? 3 : -1;
                break;
            }
            case 0xAF3F7714: {
                if(s.equals("concat")) {
                    v1 = 4;
                    v = v1;
                }
                else {
                    v = -1;
                }
                break;
            }
            case 0xBC31DD96: {
                if(s.equals("toLowerCase")) {
                    v1 = 5;
                    v = v1;
                }
                else {
                    v = -1;
                }
                break;
            }
            case 0xC9FA65A8: {
                if(s.equals("search")) {
                    v1 = 6;
                    v = v1;
                }
                else {
                    v = -1;
                }
                break;
            }
            case -726908483: {
                if(s.equals("toLocaleUpperCase")) {
                    v1 = 7;
                    v = v1;
                }
                else {
                    v = -1;
                }
                break;
            }
            case 0xE42256D3: {
                if(s.equals("lastIndexOf")) {
                    v1 = 8;
                    v = v1;
                }
                else {
                    v = -1;
                }
                break;
            }
            case 0xE82F52B7: {
                if(s.equals("toUpperCase")) {
                    v1 = 9;
                    v = v1;
                }
                else {
                    v = -1;
                }
                break;
            }
            case 0x367422: {
                if(s.equals("trim")) {
                    v1 = 10;
                    v = v1;
                }
                else {
                    v = -1;
                }
                break;
            }
            case 103668165: {
                if(s.equals("match")) {
                    v1 = 11;
                    v = v1;
                }
                else {
                    v = -1;
                }
                break;
            }
            case 109526418: {
                if(s.equals("slice")) {
                    v1 = 12;
                    v = v1;
                }
                else {
                    v = -1;
                }
                break;
            }
            case 109648666: {
                if(s.equals("split")) {
                    v1 = 13;
                    v = v1;
                }
                else {
                    v = -1;
                }
                break;
            }
            case 0x1F9F6E51: {
                v = s.equals("substring") ? 14 : -1;
                break;
            }
            case 1094496948: {
                v = s.equals("replace") ? 15 : -1;
                break;
            }
            case 0x73D44649: {
                v = s.equals("indexOf") ? 16 : -1;
                break;
            }
            default: {
                v = -1;
                break;
            }
        }
        switch(v) {
            case 0: {
                w2.zza("hasOwnProperty", 1, list0);
                r r0 = v20.zza(((r)list0.get(0)));
                if("length".equals(r0.zzf())) {
                    return r.zzh;
                }
                double f = (double)r0.zze();
                return f != Math.floor(f) || ((int)f) < 0 || ((int)f) >= s1.length() ? r.zzi : r.zzh;
            }
            case 1: {
                w2.zza("toString", 0, list0);
                return this;
            }
            case 2: {
                w2.zza("toLocaleLowerCase", 0, list0);
                return new t(s1.toLowerCase());
            }
            case 3: {
                w2.zzc("charAt", 1, list0);
                int v2 = list0.isEmpty() ? 0 : ((int)w2.zza(((double)v20.zza(((r)list0.get(0))).zze())));
                return v2 >= 0 && v2 < s1.length() ? new t(String.valueOf(s1.charAt(v2))) : r.zzj;
            }
            case 4: {
                if(list0.isEmpty()) {
                    return this;
                }
                StringBuilder stringBuilder0 = new StringBuilder(s1);
                for(int v3 = 0; v3 < list0.size(); ++v3) {
                    stringBuilder0.append(v20.zza(((r)list0.get(v3))).zzf());
                }
                return new t(stringBuilder0.toString());
            }
            case 5: {
                w2.zza("toLowerCase", 0, list0);
                return new t(s1.toLowerCase(Locale.ENGLISH));
            }
            case 6: {
                w2.zzc("search", 1, list0);
                Matcher matcher0 = Pattern.compile((list0.isEmpty() ? r.zzc.zzf() : v20.zza(((r)list0.get(0))).zzf())).matcher(s1);
                return matcher0.find() ? new j(((double)matcher0.start())) : new j(-1.0);
            }
            case 7: {
                w2.zza("toLocaleUpperCase", 0, list0);
                return new t(s1.toUpperCase());
            }
            case 8: {
                w2.zzc("lastIndexOf", 2, list0);
                String s2 = list0.size() > 0 ? v20.zza(((r)list0.get(0))).zzf() : r.zzc.zzf();
                double f1 = list0.size() >= 2 ? ((double)v20.zza(((r)list0.get(1))).zze()) : NaN;
                return Double.isNaN(f1) ? new j(((double)s1.lastIndexOf(s2, 0x7FFFFFFF))) : new j(((double)s1.lastIndexOf(s2, ((int)w2.zza(f1)))));
            }
            case 9: {
                w2.zza("toUpperCase", 0, list0);
                return new t(s1.toUpperCase(Locale.ENGLISH));
            }
            case 10: {
                w2.zza("toUpperCase", 0, list0);
                return new t(s1.trim());
            }
            case 11: {
                w2.zzc("match", 1, list0);
                Matcher matcher1 = Pattern.compile((list0.size() > 0 ? v20.zza(((r)list0.get(0))).zzf() : "")).matcher(s1);
                return matcher1.find() ? new g(new r[]{new t(matcher1.group())}) : r.zzd;
            }
            case 12: {
                w2.zzc("slice", 2, list0);
                double f2 = w2.zza((list0.isEmpty() ? 0.0 : ((double)v20.zza(((r)list0.get(0))).zze())));
                double f3 = f2 < 0.0 ? Math.max(((double)s1.length()) + f2, 0.0) : Math.min(f2, s1.length());
                double f4 = w2.zza((list0.size() <= 1 ? ((double)s1.length()) : ((double)v20.zza(((r)list0.get(1))).zze())));
                return f4 < 0.0 ? new t(s1.substring(((int)f3), Math.max(0, ((int)Math.max(((double)s1.length()) + f4, 0.0)) - ((int)f3)) + ((int)f3))) : new t(s1.substring(((int)f3), Math.max(0, ((int)Math.min(f4, s1.length())) - ((int)f3)) + ((int)f3)));
            }
            case 13: {
                w2.zzc("split", 2, list0);
                if(s1.length() == 0) {
                    return new g(new r[]{this});
                }
                ArrayList arrayList0 = new ArrayList();
                if(list0.isEmpty()) {
                    arrayList0.add(this);
                    return new g(arrayList0);
                }
                String s3 = v20.zza(((r)list0.get(0))).zzf();
                long v4 = list0.size() <= 1 ? 0x7FFFFFFFL : w2.zzc(((double)v20.zza(((r)list0.get(1))).zze()));
                if(v4 == 0L) {
                    return new g();
                }
                String[] arr_s = s1.split(Pattern.quote(s3), ((int)v4) + 1);
                int v5 = arr_s.length;
                if(!s3.isEmpty() || arr_s.length <= 0) {
                    v6 = 0;
                }
                else {
                    v6 = arr_s[0].isEmpty();
                    if(arr_s[arr_s.length - 1].isEmpty()) {
                        v5 = arr_s.length - 1;
                    }
                }
                if(((long)arr_s.length) > v4) {
                    --v5;
                }
                while(v6 < v5) {
                    arrayList0.add(new t(arr_s[v6]));
                    ++v6;
                }
                return new g(arrayList0);
            }
            case 14: {
                w2.zzc("substring", 2, list0);
                int v7 = Math.min(Math.max((list0.isEmpty() ? 0 : ((int)w2.zza(((double)v20.zza(((r)list0.get(0))).zze())))), 0), s1.length());
                int v8 = Math.min(Math.max((list0.size() <= 1 ? s1.length() : ((int)w2.zza(((double)v20.zza(((r)list0.get(1))).zze())))), 0), s1.length());
                return new t(s1.substring(Math.min(v7, v8), Math.max(v7, v8)));
            }
            case 15: {
                w2.zzc("replace", 2, list0);
                r r1 = r.zzc;
                String s4 = r1.zzf();
                if(!list0.isEmpty()) {
                    s4 = v20.zza(((r)list0.get(0))).zzf();
                    if(list0.size() > 1) {
                        r1 = v20.zza(((r)list0.get(1)));
                    }
                }
                int v9 = s1.indexOf(s4);
                if(v9 < 0) {
                    return this;
                }
                if(r1 instanceof m) {
                    r1 = ((m)r1).zza(v20, Arrays.asList(new r[]{new t(s4), new j(((double)v9)), this}));
                }
                return new t(j0.p(s1.substring(0, v9), r1.zzf(), s1.substring(s4.length() + v9)));
            }
            case 16: {
                w2.zzc("indexOf", 2, list0);
                String s5 = list0.size() > 0 ? v20.zza(((r)list0.get(0))).zzf() : r.zzc.zzf();
                return list0.size() >= 2 ? new j(((double)s1.indexOf(s5, ((int)w2.zza(((double)v20.zza(((r)list0.get(1))).zze())))))) : new j(((double)s1.indexOf(s5, ((int)w2.zza(0.0)))));
            }
            default: {
                throw new IllegalArgumentException("Command not supported");
            }
        }
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final r zzc() {
        return new t(this.b);
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final Boolean zzd() {
        return Boolean.valueOf(!this.b.isEmpty());
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final Double zze() {
        String s = this.b;
        if(s.isEmpty()) {
            return 0.0;
        }
        try {
            return Double.valueOf(s);
        }
        catch(NumberFormatException unused_ex) {
            return NaN;
        }
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final String zzf() {
        return this.b;
    }

    @Override  // com.google.android.gms.internal.measurement.r
    public final Iterator zzh() {
        return new w(this);
    }
}

