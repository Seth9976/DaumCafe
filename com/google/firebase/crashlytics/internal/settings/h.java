package com.google.firebase.crashlytics.internal.settings;

import I5.g;
import N4.j;
import N4.m;
import android.content.Context;
import com.google.firebase.crashlytics.internal.common.DeliveryMechanism;
import com.google.firebase.crashlytics.internal.common.P;
import com.google.firebase.crashlytics.internal.common.W;
import com.google.firebase.crashlytics.internal.common.c0;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

public final class h implements k {
    public final Context a;
    public final l b;
    public final i c;
    public final c0 d;
    public final a e;
    public final c f;
    public final P g;
    public final AtomicReference h;
    public final AtomicReference i;

    public h(Context context0, l l0, c0 c00, i i0, a a0, c c0, P p0) {
        super();
        AtomicReference atomicReference0 = new AtomicReference();
        this.h = atomicReference0;
        this.i = new AtomicReference(new N4.k());
        this.a = context0;
        this.b = l0;
        this.d = c00;
        this.c = i0;
        this.e = a0;
        this.f = c0;
        this.g = p0;
        atomicReference0.set(b.a(c00));
    }

    public final f a(SettingsCacheBehavior settingsCacheBehavior0) {
        f f1;
        f f0 = null;
        try {
            if(!SettingsCacheBehavior.SKIP_CACHE_LOOKUP.equals(settingsCacheBehavior0)) {
                JSONObject jSONObject0 = this.e.readCachedSettings();
                if(jSONObject0 == null) {
                    g.getLogger().d("No cached settings data found.");
                    return null;
                }
                f1 = this.c.parseSettingsJson(jSONObject0);
                if(f1 == null) {
                    g.getLogger().e("Failed to parse cached settings data.", null);
                    return null;
                }
                g.getLogger().d("Loaded cached settings: " + jSONObject0.toString());
                if(!SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION.equals(settingsCacheBehavior0) && f1.isExpired(this.d.getCurrentTimeMillis())) {
                    g.getLogger().v("Cached settings have expired.");
                    return null;
                }
                goto label_16;
            }
        }
        catch(Exception exception0) {
            g.getLogger().e("Failed to get cached settings", exception0);
        }
        return f0;
        try {
        label_16:
            g.getLogger().v("Returning cached settings.");
            return f1;
        }
        catch(Exception exception0) {
            f0 = f1;
        }
        g.getLogger().e("Failed to get cached settings", exception0);
        return f0;
    }

    public static h create(Context context0, String s, W w0, O5.b b0, String s1, String s2, P5.c c0, P p0) {
        String s3 = w0.getInstallerPackageName();
        c0 c00 = new c0();
        i i0 = new i(c00);
        a a0 = new a(c0);
        c c1 = new c("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/" + s + "/settings", b0);
        return new h(context0, new l(s, w0.getModelName(), w0.getOsBuildVersionString(), w0.getOsDisplayVersionString(), w0, com.google.firebase.crashlytics.internal.common.i.createInstanceIdFrom(new String[]{com.google.firebase.crashlytics.internal.common.i.getMappingFileId(context0), s, s2, s1}), s2, s1, DeliveryMechanism.determineFrom(s3).getId()), c00, i0, a0, c1, p0);
    }

    @Override  // com.google.firebase.crashlytics.internal.settings.k
    public j getSettingsAsync() {
        return ((N4.k)this.i.get()).getTask();
    }

    @Override  // com.google.firebase.crashlytics.internal.settings.k
    public f getSettingsSync() {
        return (f)this.h.get();
    }

    public j loadSettingsData(SettingsCacheBehavior settingsCacheBehavior0, Executor executor0) {
        boolean z = com.google.firebase.crashlytics.internal.common.i.getSharedPrefs(this.a).getString("existing_instance_identifier", "").equals(this.b.instanceId);
        AtomicReference atomicReference0 = this.i;
        AtomicReference atomicReference1 = this.h;
        if(z) {
            f f0 = this.a(settingsCacheBehavior0);
            if(f0 != null) {
                atomicReference1.set(f0);
                ((N4.k)atomicReference0.get()).trySetResult(f0);
                return m.forResult(null);
            }
        }
        f f1 = this.a(SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION);
        if(f1 != null) {
            atomicReference1.set(f1);
            ((N4.k)atomicReference0.get()).trySetResult(f1);
        }
        return this.g.waitForDataCollectionPermission(executor0).onSuccessTask(executor0, new com.google.firebase.crashlytics.internal.settings.g(this));
    }

    public j loadSettingsData(Executor executor0) {
        return this.loadSettingsData(SettingsCacheBehavior.USE_CACHE, executor0);
    }
}

