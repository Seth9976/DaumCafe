package com.google.firebase.crashlytics.internal.settings;

import I5.g;
import com.google.firebase.crashlytics.internal.common.c0;
import org.json.JSONObject;

public final class i {
    public final c0 a;

    public i(c0 c00) {
        super();
        this.a = c00;
    }

    public f parseSettingsJson(JSONObject jSONObject0) {
        int v = jSONObject0.getInt("settings_version");
        if(v != 3) {
            g.getLogger().e("Could not determine SettingsJsonTransform for settings version " + v + ". Using default settings values.");
            return new b().buildFromJson(this.a, jSONObject0);  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        return new n().buildFromJson(this.a, jSONObject0);  // 初始化器: Ljava/lang/Object;-><init>()V
    }
}

