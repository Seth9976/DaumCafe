package com.kakao.adfit.a;

import kotlin.jvm.internal.A;
import org.json.JSONObject;

public abstract class o {
    public static final n a(JSONObject jSONObject0) {
        A.checkNotNullParameter(jSONObject0, "<this>");
        return new n(jSONObject0);
    }

    public static final n a(JSONObject jSONObject0, String s) {
        A.checkNotNullParameter(jSONObject0, "<this>");
        A.checkNotNullParameter(s, "key");
        JSONObject jSONObject1 = jSONObject0.optJSONObject(s);
        if(jSONObject1 != null) {
            A.checkNotNullExpressionValue(jSONObject1, "optJSONObject(key)");
            return o.a(jSONObject1);
        }
        return null;
    }
}

