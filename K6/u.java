package k6;

import A5.i;
import Bd.g;
import N4.j;
import N4.m;
import android.content.pm.PackageInfo;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import c6.c;
import com.google.firebase.heartbeatinfo.HeartBeatInfo.HeartBeat;
import com.google.firebase.installations.a;
import d6.f;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;
import r4.b;

public final class u {
    public final i a;
    public final x b;
    public final b c;
    public final c d;
    public final c e;
    public final f f;

    public u(i i0, x x0, c c0, c c1, f f0) {
        b b0 = new b(i0.getApplicationContext());
        super();
        this.a = i0;
        this.b = x0;
        this.c = b0;
        this.d = c0;
        this.e = c1;
        this.f = f0;
    }

    public final j a(j j0) {
        return j0.continueWith(new androidx.privacysandbox.ads.adservices.adid.b(0), new g(this, 26));
    }

    public final void b(String s, String s1, Bundle bundle0) {
        String s3;
        bundle0.putString("scope", s1);
        bundle0.putString("sender", s);
        bundle0.putString("subtype", s);
        bundle0.putString("gmp_app_id", this.a.getOptions().getApplicationId());
        x x0 = this.b;
        __monitor_enter(x0);
        try {
            if(x0.d == 0) {
                PackageInfo packageInfo0 = x0.c("com.google.android.gms");
                if(packageInfo0 != null) {
                    x0.d = packageInfo0.versionCode;
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(x0);
            throw throwable0;
        }
        __monitor_exit(x0);
        bundle0.putString("gmsv", Integer.toString(x0.d));
        bundle0.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle0.putString("app_ver", this.b.a());
        x x1 = this.b;
        __monitor_enter(x1);
        try {
            if(x1.c == null) {
                x1.e();
            }
        }
        catch(Throwable throwable1) {
            __monitor_exit(x1);
            throw throwable1;
        }
        __monitor_exit(x1);
        bundle0.putString("app_ver_name", x1.c);
        String s2 = this.a.getName();
        try {
            s3 = "[HASH-ERROR]";
            s3 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(s2.getBytes()), 11);
        }
        catch(NoSuchAlgorithmException unused_ex) {
        }
        bundle0.putString("firebase-app-name-hash", s3);
        try {
            String s4 = ((d6.j)m.await(((a)this.f).getToken(false))).getToken();
            if(TextUtils.isEmpty(s4)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            }
            else {
                bundle0.putString("Goog-Firebase-Installations-Auth", s4);
            }
        }
        catch(ExecutionException | InterruptedException executionException0) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", executionException0);
        }
        bundle0.putString("appid", ((String)m.await(((a)this.f).getId())));
        bundle0.putString("cliv", "fcm-23.4.1");
        a6.g g0 = (a6.g)this.e.get();
        n6.i i0 = (n6.i)this.d.get();
        if(g0 != null && i0 != null) {
            HeartBeatInfo.HeartBeat heartBeatInfo$HeartBeat0 = ((a6.c)g0).getHeartBeatCode("fire-iid");
            if(heartBeatInfo$HeartBeat0 != HeartBeatInfo.HeartBeat.NONE) {
                bundle0.putString("Firebase-Client-Log-Type", Integer.toString(heartBeatInfo$HeartBeat0.getCode()));
                bundle0.putString("Firebase-Client", ((n6.b)i0).getUserAgent());
            }
        }
    }

    public final j c(String s, String s1, Bundle bundle0) {
        try {
            this.b(s, s1, bundle0);
            return this.c.send(bundle0);
        }
        catch(InterruptedException interruptedException0) {
            return m.forException(interruptedException0);
        }
        catch(ExecutionException interruptedException0) {
            return m.forException(interruptedException0);
        }
    }
}

