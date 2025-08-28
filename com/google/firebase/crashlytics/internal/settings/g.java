package com.google.firebase.crashlytics.internal.settings;

import N4.i;
import N4.j;
import N4.k;
import N4.m;
import android.content.SharedPreferences.Editor;
import org.json.JSONObject;

public final class g implements i {
    public final h b;

    public g(h h0) {
        super();
        this.b = h0;
    }

    @Override  // N4.i
    public j then(Object object0) {
        return this.then(((Void)object0));
    }

    public j then(Void void0) {
        h h0 = this.b;
        l l0 = h0.b;
        JSONObject jSONObject0 = h0.f.invoke(l0, true);
        if(jSONObject0 != null) {
            f f0 = h0.c.parseSettingsJson(jSONObject0);
            h0.e.writeCachedSettings(f0.expiresAtMillis, jSONObject0);
            I5.g.getLogger().d("Loaded settings: " + jSONObject0.toString());
            SharedPreferences.Editor sharedPreferences$Editor0 = com.google.firebase.crashlytics.internal.common.i.getSharedPrefs(h0.a).edit();
            sharedPreferences$Editor0.putString("existing_instance_identifier", l0.instanceId);
            sharedPreferences$Editor0.apply();
            h0.h.set(f0);
            ((k)h0.i.get()).trySetResult(f0);
        }
        return m.forResult(null);
    }
}

