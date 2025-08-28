package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.O;
import com.google.firebase.crashlytics.internal.common.c0;
import org.json.JSONObject;

public final class n implements j {
    @Override  // com.google.firebase.crashlytics.internal.settings.j
    public f buildFromJson(O o0, JSONObject jSONObject0) {
        int v = jSONObject0.optInt("settings_version", 0);
        int v1 = jSONObject0.optInt("cache_duration", 3600);
        double f = jSONObject0.optDouble("on_demand_upload_rate_per_minute", 10.0);
        double f1 = jSONObject0.optDouble("on_demand_backoff_base", 1.2);
        int v2 = jSONObject0.optInt("on_demand_backoff_step_duration_seconds", 60);
        e e0 = jSONObject0.has("session") ? new e(jSONObject0.getJSONObject("session").optInt("max_custom_exception_events", 8), 4) : new e(new JSONObject().optInt("max_custom_exception_events", 8), 4);
        JSONObject jSONObject1 = jSONObject0.getJSONObject("features");
        d d0 = new d(jSONObject1.optBoolean("collect_reports", true), jSONObject1.optBoolean("collect_anrs", false), jSONObject1.optBoolean("collect_build_ids", false));
        return jSONObject0.has("expires_at") ? new f(jSONObject0.optLong("expires_at"), e0, d0, v, v1, f, f1, v2) : new f(((long)v1) * 1000L + ((c0)o0).getCurrentTimeMillis(), e0, d0, v, v1, f, f1, v2);
    }
}

