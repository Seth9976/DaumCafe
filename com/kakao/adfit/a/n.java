package com.kakao.adfit.a;

import kotlin.jvm.internal.A;
import kotlin.text.M;
import org.json.JSONObject;

public final class n {
    private final JSONObject a;
    private JSONObject b;

    public n(JSONObject jSONObject0) {
        A.checkNotNullParameter(jSONObject0, "source");
        super();
        this.a = jSONObject0.optJSONObject("viewable");
        this.b = jSONObject0.optJSONObject("ext");
    }

    public final Long a() {
        JSONObject jSONObject0 = this.b;
        if(jSONObject0 != null) {
            String s = jSONObject0.optString("expiredTime", null);
            if(s != null) {
                Long long0 = M.toLongOrNull(s);
                return long0 == null ? null : ((long)(((long)long0) * 1000L));
            }
        }
        return null;
    }

    public final Long b() {
        JSONObject jSONObject0 = this.b;
        if(jSONObject0 != null) {
            String s = jSONObject0.optString("refreshInterval", null);
            if(s != null) {
                Long long0 = M.toLongOrNull(s);
                return long0 == null ? null : ((long)(((long)long0) * 1000L));
            }
        }
        return null;
    }

    public final Long c() {
        JSONObject jSONObject0 = this.b;
        if(jSONObject0 != null) {
            String s = jSONObject0.optString("reqInterval", null);
            if(s != null) {
                Long long0 = M.toLongOrNull(s);
                return long0 == null ? null : ((long)(((long)long0) * 1000L));
            }
        }
        return null;
    }

    public final Long d() {
        JSONObject jSONObject0 = this.b;
        if(jSONObject0 != null) {
            String s = jSONObject0.optString("reservedTime", null);
            if(s != null) {
                Long long0 = M.toLongOrNull(s);
                return long0 == null ? null : ((long)(((long)long0) * 1000L));
            }
        }
        return null;
    }

    public final Float e() {
        JSONObject jSONObject0 = this.a;
        if(jSONObject0 != null) {
            String s = jSONObject0.optString("area", null);
            if(s != null) {
                Integer integer0 = M.toIntOrNull(s);
                return integer0 == null ? null : ((float)(((float)Math.min(integer0.intValue(), 100)) / 100.0f));
            }
        }
        return null;
    }

    public final Long f() {
        JSONObject jSONObject0 = this.a;
        if(jSONObject0 != null) {
            String s = jSONObject0.optString("time", null);
            if(s != null) {
                Long long0 = M.toLongOrNull(s);
                return long0 == null ? null : Math.max(long0.longValue(), 500L);
            }
        }
        return null;
    }

    public final Long g() {
        JSONObject jSONObject0 = this.b;
        if(jSONObject0 != null) {
            String s = jSONObject0.optString("waitingTime", null);
            return s == null ? null : M.toLongOrNull(s);
        }
        return null;
    }

    public final String h() {
        return this.b == null ? null : this.b.optString("xrayUrl", null);
    }
}

