package k6;

import N4.k;
import Q9.h;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import com.google.firebase.messaging.FirebaseMessaging;
import y4.m;

public final class q implements Runnable {
    public final int b;
    public final FirebaseMessaging c;

    public q(FirebaseMessaging firebaseMessaging0, int v) {
        this.b = v;
        this.c = firebaseMessaging0;
        super();
    }

    @Override
    public final void run() {
        boolean z;
        FirebaseMessaging firebaseMessaging0 = this.c;
        if(this.b != 0) {
            Context context0 = firebaseMessaging0.b;
            Context context1 = context0.getApplicationContext();
            if(context1 == null) {
                context1 = context0;
            }
            if(!context1.getSharedPreferences("com.google.firebase.messaging", 0).getBoolean("proxy_notification_initialized", false)) {
                try {
                    Context context2 = context0.getApplicationContext();
                    PackageManager packageManager0 = context2.getPackageManager();
                    if(packageManager0 == null) {
                    label_14:
                        z = true;
                    }
                    else {
                        ApplicationInfo applicationInfo0 = packageManager0.getApplicationInfo(context2.getPackageName(), 0x80);
                        if(applicationInfo0 != null && (applicationInfo0.metaData != null && applicationInfo0.metaData.containsKey("firebase_messaging_notification_delegation_enabled"))) {
                            z = applicationInfo0.metaData.getBoolean("firebase_messaging_notification_delegation_enabled");
                            goto label_15;
                        }
                        goto label_14;
                    }
                }
                catch(PackageManager.NameNotFoundException unused_ex) {
                    goto label_14;
                }
            label_15:
                if(!m.isAtLeastQ()) {
                    N4.m.forResult(null);
                    return;
                }
                k k0 = new k();
                new h(context0, z, k0, 2).run();
                k0.getTask();
            }
            return;
        }
        if(firebaseMessaging0.isAutoInitEnabled()) {
            firebaseMessaging0.f();
        }
    }
}

