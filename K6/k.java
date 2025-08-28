package k6;

import N4.m;
import android.app.ActivityManager.RunningAppProcessInfo;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import s0.h0;
import s0.q0;

public final class k {
    public final ExecutorService a;
    public final Context b;
    public final y c;

    public k(Context context0, y y0, ExecutorService executorService0) {
        super();
        this.a = executorService0;
        this.b = context0;
        this.c = y0;
    }

    public final boolean a() {
        Bundle bundle0;
        ApplicationInfo applicationInfo0;
        y y0 = this.c;
        if(y0.getBoolean("gcm.n.noui")) {
            return true;
        }
        Context context0 = this.b;
        if(!((KeyguardManager)context0.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            int v = Process.myPid();
            List list0 = ((ActivityManager)context0.getSystemService("activity")).getRunningAppProcesses();
            if(list0 != null) {
                for(Object object0: list0) {
                    ActivityManager.RunningAppProcessInfo activityManager$RunningAppProcessInfo0 = (ActivityManager.RunningAppProcessInfo)object0;
                    if(activityManager$RunningAppProcessInfo0.pid == v) {
                        if(activityManager$RunningAppProcessInfo0.importance != 100) {
                            break;
                        }
                        return false;
                    }
                    if(false) {
                        break;
                    }
                }
            }
        }
        v v1 = v.create(y0.getString("gcm.n.image"));
        if(v1 != null) {
            v1.start(this.a);
        }
        PackageManager packageManager0 = context0.getPackageManager();
        String s = context0.getPackageName();
        try {
            applicationInfo0 = packageManager0.getApplicationInfo(s, 0x80);
        }
        catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
            Log.w("FirebaseMessaging", "Couldn\'t get own application info: " + packageManager$NameNotFoundException0);
            bundle0 = Bundle.EMPTY;
            goto label_33;
        }
        if(applicationInfo0 == null) {
            bundle0 = Bundle.EMPTY;
        }
        else {
            bundle0 = applicationInfo0.metaData;
            if(bundle0 == null) {
                bundle0 = Bundle.EMPTY;
            }
        }
    label_33:
        g g0 = h.createNotificationInfo(context0, context0, y0, h.getOrCreateChannel(context0, y0.getNotificationChannelId(), bundle0), bundle0);
        q0 q00 = g0.notificationBuilder;
        if(v1 != null) {
            try {
                Bitmap bitmap0 = (Bitmap)m.await(v1.getTask(), 5L, TimeUnit.SECONDS);
                q00.setLargeIcon(bitmap0);
                q00.setStyle(new h0().bigPicture(bitmap0).bigLargeIcon(null));
            }
            catch(ExecutionException executionException0) {
                Log.w("FirebaseMessaging", "Failed to download image: " + executionException0.getCause());
            }
            catch(InterruptedException unused_ex) {
                Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                v1.close();
                Thread.currentThread().interrupt();
            }
            catch(TimeoutException unused_ex) {
                Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                v1.close();
            }
        }
        if(Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Showing notification");
        }
        NotificationManager notificationManager0 = (NotificationManager)context0.getSystemService("notification");
        Notification notification0 = g0.notificationBuilder.build();
        notificationManager0.notify(g0.tag, g0.id, notification0);
        return true;
    }
}

