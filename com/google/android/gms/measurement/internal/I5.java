package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.HashMap;
import u4.s;

public final class i5 {
    public final HashMap a;
    public static final String[] b;

    static {
        i5.b = new String[]{"TcfDataEnabled", "GoogleConsent", "gdprApplies", "EnableAdvertiserConsentMode", "PolicyVersion", "PurposeConsents", "CmpSdkID"};
    }

    public i5(HashMap hashMap0) {
        super();
        HashMap hashMap1 = new HashMap();
        this.a = hashMap1;
        hashMap1.putAll(hashMap0);
    }

    public final String a() {
        StringBuilder stringBuilder0 = new StringBuilder();
        String[] arr_s = i5.b;
        for(int v = 0; v < 7; ++v) {
            String s = arr_s[v];
            HashMap hashMap0 = this.a;
            if(hashMap0.containsKey(s)) {
                if(stringBuilder0.length() > 0) {
                    stringBuilder0.append(";");
                }
                stringBuilder0.append(s);
                stringBuilder0.append("=");
                stringBuilder0.append(((String)hashMap0.get(s)));
            }
        }
        return stringBuilder0.toString();
    }

    public final int b() {
        try {
            String s = (String)this.a.get("PolicyVersion");
            return TextUtils.isEmpty(s) ? -1 : Integer.parseInt(s);
        }
        catch(NumberFormatException unused_ex) {
        }
        return -1;
    }

    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof i5 ? this.a().equalsIgnoreCase(((i5)object0).a()) : false;
    }

    @Override
    public final int hashCode() {
        return this.a().hashCode();
    }

    @Override
    public final String toString() {
        return this.a();
    }

    public static i5 zza(SharedPreferences sharedPreferences0, boolean z) {
        int v3;
        String s1;
        int v2;
        int v1;
        int v;
        String s;
        HashMap hashMap0 = new HashMap();
        hashMap0.put("TcfDataEnabled", (z ? "1" : "0"));
        try {
            s = "\u0000";
            s = sharedPreferences0.getString("IABTCF_VendorConsents", "\u0000");
        }
        catch(ClassCastException unused_ex) {
        }
        if(!"\u0000".equals(s) && s.length() > 0x2F2) {
            hashMap0.put("GoogleConsent", String.valueOf(s.charAt(0x2F2)));
        }
        try {
            v = -1;
            v = sharedPreferences0.getInt("IABTCF_gdprApplies", -1);
        }
        catch(ClassCastException unused_ex) {
        }
        if(v != -1) {
            hashMap0.put("gdprApplies", String.valueOf(v));
        }
        try {
            v1 = -1;
            v1 = sharedPreferences0.getInt("IABTCF_EnableAdvertiserConsentMode", -1);
        }
        catch(ClassCastException unused_ex) {
        }
        if(v1 != -1) {
            hashMap0.put("EnableAdvertiserConsentMode", String.valueOf(v1));
        }
        try {
            v2 = -1;
            v2 = sharedPreferences0.getInt("IABTCF_PolicyVersion", -1);
        }
        catch(ClassCastException unused_ex) {
        }
        if(v2 != -1) {
            hashMap0.put("PolicyVersion", String.valueOf(v2));
        }
        try {
            s1 = "\u0000";
            s1 = sharedPreferences0.getString("IABTCF_PurposeConsents", "\u0000");
        }
        catch(ClassCastException unused_ex) {
        }
        if(!"\u0000".equals(s1)) {
            hashMap0.put("PurposeConsents", s1);
        }
        try {
            v3 = -1;
            v3 = sharedPreferences0.getInt("IABTCF_CmpSdkID", -1);
        }
        catch(ClassCastException unused_ex) {
        }
        if(v3 != -1) {
            hashMap0.put("CmpSdkID", String.valueOf(v3));
        }
        return new i5(hashMap0);
    }

    public static String zza(String s, boolean z) {
        if(z && s.length() > 4) {
            char[] arr_c = s.toCharArray();
            int v;
            for(v = 1; true; ++v) {
                if(v >= 0x40) {
                    v = 0;
                    break;
                }
                if(arr_c[4] == "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(v)) {
                    break;
                }
            }
            arr_c[4] = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(1 | v);
            return String.valueOf(arr_c);
        }
        return s;
    }

    public final Bundle zza() {
        HashMap hashMap0 = this.a;
        if("1".equals(hashMap0.get("TcfDataEnabled")) && "1".equals(hashMap0.get("GoogleConsent")) && "1".equals(hashMap0.get("gdprApplies")) && "1".equals(hashMap0.get("EnableAdvertiserConsentMode"))) {
            int v = this.b();
            if(v < 0) {
                return Bundle.EMPTY;
            }
            String s = (String)hashMap0.get("PurposeConsents");
            if(TextUtils.isEmpty(s)) {
                return Bundle.EMPTY;
            }
            Bundle bundle0 = new Bundle();
            String s1 = "denied";
            if(s.length() > 0) {
                bundle0.putString(zzif.zza.zza.zze, (s.charAt(0) == 49 ? "granted" : "denied"));
            }
            if(s.length() > 3) {
                bundle0.putString(zzif.zza.zzd.zze, (s.charAt(2) != 49 || s.charAt(3) != 49 ? "denied" : "granted"));
            }
            if(s.length() > 6 && v >= 4) {
                String s2 = zzif.zza.zzc.zze;
                if(s.charAt(0) == 49 && s.charAt(6) == 49) {
                    s1 = "granted";
                }
                bundle0.putString(s2, s1);
            }
            return bundle0;
        }
        return Bundle.EMPTY;
    }

    public final String zzb() {
        HashMap hashMap0 = this.a;
        StringBuilder stringBuilder0 = new StringBuilder("1");
        int v = -1;
        try {
            String s = (String)hashMap0.get("CmpSdkID");
            if(!TextUtils.isEmpty(s)) {
                v = Integer.parseInt(s);
            }
        }
        catch(NumberFormatException unused_ex) {
        }
        if(v < 0 || v > 0xFFF) {
            stringBuilder0.append("00");
        }
        else {
            stringBuilder0.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(v >> 6 & 0x3F));
            stringBuilder0.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(v & 0x3F));
        }
        int v1 = this.b();
        if(v1 < 0 || v1 > 0x3F) {
            stringBuilder0.append("0");
        }
        else {
            stringBuilder0.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(v1));
        }
        s.checkArgument(true);
        int v2 = "1".equals(hashMap0.get("gdprApplies")) ? 2 : 0;
        if("1".equals(hashMap0.get("TcfDataEnabled"))) {
            v2 |= 4;
        }
        if("1".equals(hashMap0.get("EnableAdvertiserConsentMode"))) {
            v2 |= 8;
        }
        stringBuilder0.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(v2));
        return stringBuilder0.toString();
    }
}

