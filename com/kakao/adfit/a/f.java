package com.kakao.adfit.a;

import kotlin.jvm.internal.A;
import org.json.JSONArray;
import org.json.JSONObject;

public abstract class f {
    public static final e a() {
        return new e();
    }

    public static final e a(JSONObject jSONObject0) {
        A.checkNotNullParameter(jSONObject0, "<this>");
        JSONArray jSONArray0 = jSONObject0.optJSONArray("events");
        return jSONArray0 == null ? f.a() : new e(jSONArray0);
    }
}

