package r4;

import A4.c;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.List;

public final class w {
    public final Context a;
    public int b;
    public int c;

    public w(Context context0) {
        super();
        this.c = 0;
        this.a = context0;
    }

    public final int zza() {
        PackageInfo packageInfo0;
        __monitor_enter(this);
        try {
            if(this.b == 0) {
                try {
                    packageInfo0 = c.packageManager(this.a).getPackageInfo("com.google.android.gms", 0);
                }
                catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
                    Log.w("Metadata", "Failed to find package " + packageManager$NameNotFoundException0.toString());
                    packageInfo0 = null;
                }
                if(packageInfo0 != null) {
                    this.b = packageInfo0.versionCode;
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this.b;
    }

    public final int zzb() {
        int v;
        __monitor_enter(this);
        try {
            v = this.c;
            if(v == 0) {
                PackageManager packageManager0 = this.a.getPackageManager();
                if(c.packageManager(this.a).checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") != -1) {
                    Intent intent0 = new Intent("com.google.iid.TOKEN_REQUEST");
                    intent0.setPackage("com.google.android.gms");
                    List list0 = packageManager0.queryBroadcastReceivers(intent0, 0);
                    if(list0 != null && !list0.isEmpty()) {
                        this.c = 2;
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
        return 2;
        try {
        label_12:
            Log.w("Metadata", "Failed to resolve IID implementation package, falling back");
            this.c = 2;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return 2;
        try {
        label_16:
            Log.e("Metadata", "Google Play services missing or without correct permission.");
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return 0;
    label_23:
        __monitor_exit(this);
        return v;
    }
}

