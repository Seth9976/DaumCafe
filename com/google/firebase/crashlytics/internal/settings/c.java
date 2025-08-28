package com.google.firebase.crashlytics.internal.settings;

import I5.g;
import O5.a;
import O5.b;
import android.text.TextUtils;
import com.google.firebase.crashlytics.internal.common.W;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONObject;

public final class c implements m {
    public final String a;
    public final b b;
    public final g c;

    public c(String s, b b0) {
        g g0 = g.getLogger();
        super();
        if(s == null) {
            throw new IllegalArgumentException("url must not be null.");
        }
        this.c = g0;
        this.b = b0;
        this.a = s;
    }

    public static void a(a a0, l l0) {
        c.b(a0, "X-CRASHLYTICS-GOOGLE-APP-ID", l0.googleAppId);
        c.b(a0, "X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        c.b(a0, "X-CRASHLYTICS-API-CLIENT-VERSION", "18.6.2");
        c.b(a0, "Accept", "application/json");
        c.b(a0, "X-CRASHLYTICS-DEVICE-MODEL", l0.deviceModel);
        c.b(a0, "X-CRASHLYTICS-OS-BUILD-VERSION", l0.osBuildVersion);
        c.b(a0, "X-CRASHLYTICS-OS-DISPLAY-VERSION", l0.osDisplayVersion);
        c.b(a0, "X-CRASHLYTICS-INSTALLATION-ID", ((W)l0.installIdProvider).getInstallIds().getCrashlyticsInstallId());
    }

    public static void b(a a0, String s, String s1) {
        if(s1 != null) {
            a0.header(s, s1);
        }
    }

    public static HashMap c(l l0) {
        HashMap hashMap0 = new HashMap();
        hashMap0.put("build_version", l0.buildVersion);
        hashMap0.put("display_version", l0.displayVersion);
        hashMap0.put("source", Integer.toString(l0.source));
        String s = l0.instanceId;
        if(!TextUtils.isEmpty(s)) {
            hashMap0.put("instance", s);
        }
        return hashMap0;
    }

    public final JSONObject d(O5.c c0) {
        String s1;
        int v = c0.code();
        g g0 = this.c;
        g0.v("Settings response code was: " + v);
        String s = this.a;
        if(v != 200 && v != 201 && v != 202 && v != 203) {
            g0.e("Settings request failed; (status: " + v + ") from " + s);
            return null;
        }
        try {
            s1 = c0.body();
            return new JSONObject(s1);
        }
        catch(Exception exception0) {
            g0.w("Failed to parse settings JSON from " + s, exception0);
            g0.w("Settings response " + s1);
            return null;
        }
    }

    @Override  // com.google.firebase.crashlytics.internal.settings.m
    public JSONObject invoke(l l0, boolean z) {
        String s = this.a;
        g g0 = this.c;
        if(z) {
            try {
                HashMap hashMap0 = c.c(l0);
                a a0 = this.b.buildHttpGetRequest(s, hashMap0).header("User-Agent", "Crashlytics Android SDK/18.6.2").header("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                c.a(a0, l0);
                g0.d("Requesting settings from " + s);
                g0.v("Settings query params were: " + hashMap0);
                return this.d(a0.execute());
            }
            catch(IOException iOException0) {
                g0.e("Settings request failed.", iOException0);
                return null;
            }
        }
        throw new RuntimeException("An invalid data collection token was used.");
    }
}

