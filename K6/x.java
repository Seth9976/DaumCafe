package k6;

import A5.i;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.List;

public final class x {
    public final Context a;
    public String b;
    public String c;
    public int d;
    public int e;

    public x(Context context0) {
        super();
        this.e = 0;
        this.a = context0;
    }

    public final String a() {
        __monitor_enter(this);
        try {
            if(this.b == null) {
                this.e();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this.b;
    }

    public static String b(i i0) {
        String s = i0.getOptions().getGcmSenderId();
        if(s != null) {
            return s;
        }
        String s1 = i0.getOptions().getApplicationId();
        if(!s1.startsWith("1:")) {
            return s1;
        }
        String[] arr_s = s1.split(":");
        if(arr_s.length < 2) {
            return null;
        }
        String s2 = arr_s[1];
        return s2.isEmpty() ? null : s2;
    }

    public final PackageInfo c(String s) {
        try {
            return this.a.getPackageManager().getPackageInfo(s, 0);
        }
        catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
            Log.w("FirebaseMessaging", "Failed to find package " + packageManager$NameNotFoundException0);
            return null;
        }
    }

    public final boolean d() {
        int v;
        __monitor_enter(this);
        try {
            v = this.e;
            if(v == 0) {
                PackageManager packageManager0 = this.a.getPackageManager();
                if(packageManager0.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") != -1) {
                    Intent intent0 = new Intent("com.google.iid.TOKEN_REQUEST");
                    intent0.setPackage("com.google.android.gms");
                    List list0 = packageManager0.queryBroadcastReceivers(intent0, 0);
                    if(list0 != null && list0.size() > 0) {
                        this.e = 2;
                        goto label_10;
                    }
                    goto label_12;
                }
                goto label_16;
            }
            goto label_23;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_10:
        __monitor_exit(this);
        return true;
        try {
        label_12:
            Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
            this.e = 2;
            v = this.e;
            goto label_23;
        label_16:
            Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return false;
    label_23:
        __monitor_exit(this);
        return v != 0;
    }

    public final void e() {
        __monitor_enter(this);
        try {
            PackageInfo packageInfo0 = this.c(this.a.getPackageName());
            if(packageInfo0 != null) {
                this.b = Integer.toString(packageInfo0.versionCode);
                this.c = packageInfo0.versionName;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

