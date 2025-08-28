package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences.Editor;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.u6;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import u4.s;

public final class d2 {
    public final String a;
    public final Bundle b;
    public Bundle c;
    public final b2 d;

    public d2(b2 b20, String s, Bundle bundle0) {
        this.d = b20;
        super();
        s.checkNotEmpty(s);
        this.a = s;
        this.b = new Bundle();
    }

    public final Bundle zza() {
        if(this.c == null) {
            b2 b20 = this.d;
            String s = b20.f().getString(this.a, null);
            if(s != null) {
                try {
                    Bundle bundle0 = new Bundle();
                    JSONArray jSONArray0 = new JSONArray(s);
                    for(int v = 0; true; ++v) {
                        if(v >= jSONArray0.length()) {
                            this.c = bundle0;
                            break;
                        }
                        try {
                            JSONObject jSONObject0 = jSONArray0.getJSONObject(v);
                            String s1 = jSONObject0.getString("n");
                            String s2 = jSONObject0.getString("t");
                            switch(s2) {
                                case "d": {
                                    bundle0.putDouble(s1, Double.parseDouble(jSONObject0.getString("v")));
                                    break;
                                }
                                case "ia": {
                                    if(u6.zza() && b20.zze().zza(D.zzcf)) {
                                        JSONArray jSONArray1 = new JSONArray(jSONObject0.getString("v"));
                                        int v1 = jSONArray1.length();
                                        int[] arr_v = new int[v1];
                                        for(int v2 = 0; v2 < v1; ++v2) {
                                            arr_v[v2] = jSONArray1.optInt(v2);
                                        }
                                        bundle0.putIntArray(s1, arr_v);
                                    }
                                    break;
                                }
                                case "l": {
                                    bundle0.putLong(s1, Long.parseLong(jSONObject0.getString("v")));
                                    break;
                                }
                                case "la": {
                                    if(u6.zza() && b20.zze().zza(D.zzcf)) {
                                        JSONArray jSONArray2 = new JSONArray(jSONObject0.getString("v"));
                                        int v3 = jSONArray2.length();
                                        long[] arr_v1 = new long[v3];
                                        for(int v4 = 0; v4 < v3; ++v4) {
                                            arr_v1[v4] = jSONArray2.optLong(v4);
                                        }
                                        bundle0.putLongArray(s1, arr_v1);
                                    }
                                    break;
                                }
                                case "s": {
                                    bundle0.putString(s1, jSONObject0.getString("v"));
                                    break;
                                }
                                default: {
                                    b20.zzj().zzg().zza("Unrecognized persisted bundle type. Type", s2);
                                }
                            }
                        }
                        catch(JSONException | NumberFormatException unused_ex) {
                            b20.zzj().zzg().zza("Error reading value from SharedPreferences. Value dropped");
                        }
                    }
                }
                catch(JSONException unused_ex) {
                    b20.zzj().zzg().zza("Error loading bundle from SharedPreferences. Values will be lost");
                }
            }
            if(this.c == null) {
                this.c = this.b;
            }
        }
        return this.c;
    }

    public final void zza(Bundle bundle0) {
        Iterator iterator1;
        JSONObject jSONObject0;
        Bundle bundle1 = bundle0 == null ? new Bundle() : bundle0;
        b2 b20 = this.d;
        SharedPreferences.Editor sharedPreferences$Editor0 = b20.f().edit();
        String s = this.a;
        if(bundle1.size() == 0) {
            sharedPreferences$Editor0.remove(s);
        }
        else {
            JSONArray jSONArray0 = new JSONArray();
            Iterator iterator0 = bundle1.keySet().iterator();
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                String s1 = (String)object0;
                Object object1 = bundle1.get(s1);
                if(object1 != null) {
                    try {
                        jSONObject0 = new JSONObject();
                        jSONObject0.put("n", s1);
                        if(u6.zza()) {
                            h h0 = b20.zze();
                            iterator1 = iterator0;
                            goto label_23;
                        }
                        else {
                            goto label_46;
                        }
                        goto label_47;
                    }
                    catch(JSONException jSONException0) {
                        try {
                            iterator1 = iterator0;
                            goto label_62;
                        label_23:
                            if(h0.zza(D.zzcf)) {
                                if(object1 instanceof String) {
                                    jSONObject0.put("v", String.valueOf(object1));
                                    jSONObject0.put("t", "s");
                                    jSONArray0.put(jSONObject0);
                                }
                                else if(object1 instanceof Long) {
                                    jSONObject0.put("v", String.valueOf(object1));
                                    jSONObject0.put("t", "l");
                                    jSONArray0.put(jSONObject0);
                                }
                                else if(object1 instanceof int[]) {
                                    jSONObject0.put("v", Arrays.toString(((int[])object1)));
                                    jSONObject0.put("t", "ia");
                                    jSONArray0.put(jSONObject0);
                                }
                                else if(object1 instanceof long[]) {
                                    jSONObject0.put("v", Arrays.toString(((long[])object1)));
                                    jSONObject0.put("t", "la");
                                    jSONArray0.put(jSONObject0);
                                }
                                else if(object1 instanceof Double) {
                                    jSONObject0.put("v", String.valueOf(object1));
                                    jSONObject0.put("t", "d");
                                    jSONArray0.put(jSONObject0);
                                }
                                else {
                                    b20.zzj().zzg().zza("Cannot serialize bundle value to SharedPreferences. Type", object1.getClass());
                                }
                                iterator0 = iterator1;
                                continue;
                            label_46:
                                iterator1 = iterator0;
                            }
                        label_47:
                            jSONObject0.put("v", String.valueOf(object1));
                            if(object1 instanceof String) {
                                jSONObject0.put("t", "s");
                            }
                            else {
                                if(object1 instanceof Long) {
                                    jSONObject0.put("t", "l");
                                    jSONArray0.put(jSONObject0);
                                }
                                else if(object1 instanceof Double) {
                                    jSONObject0.put("t", "d");
                                    jSONArray0.put(jSONObject0);
                                }
                                else {
                                    b20.zzj().zzg().zza("Cannot serialize bundle value to SharedPreferences. Type", object1.getClass());
                                }
                                iterator0 = iterator1;
                                continue;
                            }
                            jSONArray0.put(jSONObject0);
                            iterator0 = iterator1;
                            continue;
                        }
                        catch(JSONException jSONException0) {
                        }
                    }
                label_62:
                    b20.zzj().zzg().zza("Cannot serialize bundle value to SharedPreferences", jSONException0);
                    iterator0 = iterator1;
                }
            }
            sharedPreferences$Editor0.putString(s, jSONArray0.toString());
        }
        sharedPreferences$Editor0.apply();
        this.c = bundle1;
    }
}

