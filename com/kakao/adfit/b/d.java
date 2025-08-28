package com.kakao.adfit.b;

import com.kakao.adfit.a.f;
import kotlin.jvm.internal.A;
import kotlin.text.T;
import org.json.JSONObject;

public abstract class d {
    public static final a a(JSONObject jSONObject0) {
        A.checkNotNullParameter(jSONObject0, "<this>");
        String s = jSONObject0.optString("type", null);
        if(s != null) {
            if(!A.areEqual(s, "banner")) {
                s = null;
            }
            if(s != null) {
                String s1 = jSONObject0.optString("mimeType", null);
                if(s1 != null) {
                    if(!A.areEqual(s1, "text/html")) {
                        s1 = null;
                    }
                    if(s1 != null) {
                        String s2 = jSONObject0.optString("content", null);
                        if(s2 != null) {
                            if(T.isBlank(s2)) {
                                s2 = null;
                            }
                            if(s2 != null) {
                                com.kakao.adfit.b.a.d a$d0 = d.b(jSONObject0);
                                return a$d0 == null ? null : new a(s2, a$d0, f.a(jSONObject0));
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    private static final com.kakao.adfit.b.a.d b(JSONObject jSONObject0) {
        com.kakao.adfit.b.a.d a$d0 = d.d(jSONObject0);
        return a$d0 == null ? d.c(jSONObject0) : a$d0;
    }

    private static final b c(JSONObject jSONObject0) {
        int v = jSONObject0.optInt("width");
        Integer integer0 = v > 0 ? v : null;
        if(integer0 != null) {
            int v1 = jSONObject0.optInt("height");
            Integer integer1 = v1 > 0 ? v1 : null;
            return integer1 == null ? null : new b(((int)integer0), ((int)integer1));
        }
        return null;
    }

    private static final c d(JSONObject jSONObject0) {
        int v = jSONObject0.optInt("wratio");
        Integer integer0 = v > 0 ? v : null;
        if(integer0 != null) {
            int v1 = (int)integer0;
            int v2 = jSONObject0.optInt("hratio");
            Integer integer1 = v2 > 0 ? v2 : null;
            if(integer1 != null) {
                int v3 = jSONObject0.optInt("wmin");
                Integer integer2 = v3 > 0 ? v3 : null;
                return integer2 == null ? null : new c(v1, ((int)integer1), ((int)integer2));
            }
        }
        return null;
    }
}

