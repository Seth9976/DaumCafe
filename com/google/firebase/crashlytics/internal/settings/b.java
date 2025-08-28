package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.O;
import com.google.firebase.crashlytics.internal.common.c0;
import org.json.JSONObject;

public final class b implements j {
    public static f a(O o0) {
        return new f(((c0)o0).getCurrentTimeMillis() + 3600000L, new e(8, 4), new d(true, false, false), 0, 3600, 10.0, 1.2, 60);
    }

    @Override  // com.google.firebase.crashlytics.internal.settings.j
    public f buildFromJson(O o0, JSONObject jSONObject0) {
        return b.a(o0);
    }
}

