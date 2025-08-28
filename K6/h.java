package k6;

import android.annotation.TargetApi;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.content.res.Resources.NotFoundException;
import android.content.res.Resources;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;
import s0.i0;
import s0.q0;

public abstract class h {
    public static final String FCM_FALLBACK_NOTIFICATION_CHANNEL = "fcm_fallback_notification_channel";
    public static final String FCM_FALLBACK_NOTIFICATION_CHANNEL_LABEL = "fcm_fallback_notification_channel_label";
    public static final String METADATA_DEFAULT_CHANNEL_ID = "com.google.firebase.messaging.default_notification_channel_id";
    public static final String METADATA_DEFAULT_COLOR = "com.google.firebase.messaging.default_notification_color";
    public static final String METADATA_DEFAULT_ICON = "com.google.firebase.messaging.default_notification_icon";
    public static final AtomicInteger a;

    static {
        h.a = new AtomicInteger(((int)SystemClock.elapsedRealtime()));
    }

    public static g createNotificationInfo(Context context0, Context context1, y y0, String s, Bundle bundle0) {
        Integer integer1;
        PendingIntent pendingIntent1;
        PendingIntent pendingIntent0;
        Intent intent0;
        Uri uri0;
        int v;
        String s1 = context1.getPackageName();
        Resources resources0 = context1.getResources();
        PackageManager packageManager0 = context1.getPackageManager();
        q0 q00 = new q0(context1, s);
        String s2 = y0.getPossiblyLocalizedString(resources0, s1, "gcm.n.title");
        if(!TextUtils.isEmpty(s2)) {
            q00.setContentTitle(s2);
        }
        String s3 = y0.getPossiblyLocalizedString(resources0, s1, "gcm.n.body");
        if(!TextUtils.isEmpty(s3)) {
            q00.setContentText(s3);
            q00.setStyle(new i0().bigText(s3));
        }
        String s4 = y0.getString("gcm.n.icon");
        if(TextUtils.isEmpty(s4)) {
        label_18:
            int v1 = bundle0.getInt("com.google.firebase.messaging.default_notification_icon", 0);
            if(v1 == 0) {
                try {
                    v1 = packageManager0.getApplicationInfo(s1, 0).icon;
                }
                catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
                    Log.w("FirebaseMessaging", "Couldn\'t get own application info: " + packageManager$NameNotFoundException0);
                }
            }
            if(v1 == 0) {
                v1 = 0x1080093;
            }
            v = v1;
        }
        else {
            v = resources0.getIdentifier(s4, "drawable", s1);
            if(v == 0) {
                v = resources0.getIdentifier(s4, "mipmap", s1);
                if(v == 0) {
                    Log.w("FirebaseMessaging", "Icon resource " + s4 + " not found. Notification will use default icon.");
                    goto label_18;
                }
            }
        }
        q00.setSmallIcon(v);
        String s5 = y0.getSoundResourceName();
        Integer integer0 = null;
        if(TextUtils.isEmpty(s5)) {
            uri0 = null;
        }
        else {
            uri0 = "default".equals(s5) || resources0.getIdentifier(s5, "raw", s1) == 0 ? RingtoneManager.getDefaultUri(2) : Uri.parse(("android.resource://" + s1 + "/raw/" + s5));
        }
        if(uri0 != null) {
            q00.setSound(uri0);
        }
        String s6 = y0.getString("gcm.n.click_action");
        if(TextUtils.isEmpty(s6)) {
            Uri uri1 = y0.getLink();
            if(uri1 == null) {
                intent0 = packageManager0.getLaunchIntentForPackage(s1);
                if(intent0 == null) {
                    Log.w("FirebaseMessaging", "No activity found to launch app");
                }
            }
            else {
                intent0 = new Intent("android.intent.action.VIEW");
                intent0.setPackage(s1);
                intent0.setData(uri1);
            }
        }
        else {
            intent0 = new Intent(s6);
            intent0.setPackage(s1);
            intent0.setFlags(0x10000000);
        }
        AtomicInteger atomicInteger0 = h.a;
        if(intent0 == null) {
            pendingIntent0 = null;
        }
        else {
            intent0.addFlags(0x4000000);
            intent0.putExtras(y0.paramsWithReservedKeysRemoved());
            if(y0.getBoolean("google.c.a.e")) {
                intent0.putExtra("gcm.n.analytics_data", y0.paramsForAnalyticsIntent());
            }
            pendingIntent0 = PendingIntent.getActivity(context0, atomicInteger0.incrementAndGet(), intent0, 0x44000000);
        }
        q00.setContentIntent(pendingIntent0);
        if(y0.getBoolean("google.c.a.e")) {
            Intent intent1 = new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(y0.paramsForAnalyticsIntent());
            pendingIntent1 = PendingIntent.getBroadcast(context0, atomicInteger0.incrementAndGet(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(context1.getPackageName()).putExtra("wrapped_intent", intent1), 0x44000000);
        }
        else {
            pendingIntent1 = null;
        }
        if(pendingIntent1 != null) {
            q00.setDeleteIntent(pendingIntent1);
        }
        String s7 = y0.getString("gcm.n.color");
        if(TextUtils.isEmpty(s7)) {
        label_73:
            int v2 = bundle0.getInt("com.google.firebase.messaging.default_notification_color", 0);
            if(v2 == 0) {
                integer1 = null;
            }
            else {
                try {
                    integer1 = u0.h.getColor(context1, v2);
                }
                catch(Resources.NotFoundException unused_ex) {
                    Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
                    integer1 = null;
                }
            }
        }
        else {
            try {
                integer1 = Color.parseColor(s7);
            }
            catch(IllegalArgumentException unused_ex) {
                Log.w("FirebaseMessaging", "Color is invalid: " + s7 + ". Notification will use default color.");
                goto label_73;
            }
        }
        if(integer1 != null) {
            q00.setColor(((int)integer1));
        }
        q00.setAutoCancel(!y0.getBoolean("gcm.n.sticky"));
        q00.setLocalOnly(y0.getBoolean("gcm.n.local_only"));
        String s8 = y0.getString("gcm.n.ticker");
        if(s8 != null) {
            q00.setTicker(s8);
        }
        Integer integer2 = y0.getInteger("gcm.n.notification_priority");
        if(integer2 == null) {
            integer2 = null;
        }
        else if(((int)integer2) < -2 || ((int)integer2) > 2) {
            Log.w("FirebaseMessaging", "notificationPriority is invalid " + integer2 + ". Skipping setting notificationPriority.");
            integer2 = null;
        }
        if(integer2 != null) {
            q00.setPriority(((int)integer2));
        }
        Integer integer3 = y0.getInteger("gcm.n.visibility");
        if(integer3 == null) {
            integer3 = null;
        }
        else if(((int)integer3) < -1 || ((int)integer3) > 1) {
            Log.w("NotificationParams", "visibility is invalid: " + integer3 + ". Skipping setting visibility.");
            integer3 = null;
        }
        if(integer3 != null) {
            q00.setVisibility(((int)integer3));
        }
        Integer integer4 = y0.getInteger("gcm.n.notification_count");
        if(integer4 != null) {
            if(((int)integer4) < 0) {
                Log.w("FirebaseMessaging", "notificationCount is invalid: " + integer4 + ". Skipping setting notificationCount.");
            }
            else {
                integer0 = integer4;
            }
        }
        if(integer0 != null) {
            q00.setNumber(((int)integer0));
        }
        Long long0 = y0.getLong("gcm.n.event_time");
        if(long0 != null) {
            q00.setShowWhen(true);
            q00.setWhen(((long)long0));
        }
        long[] arr_v = y0.getVibrateTimings();
        if(arr_v != null) {
            q00.setVibrate(arr_v);
        }
        int[] arr_v1 = y0.a();
        if(arr_v1 != null) {
            q00.setLights(arr_v1[0], arr_v1[1], arr_v1[2]);
        }
        boolean z = y0.getBoolean("gcm.n.default_sound");
        if(y0.getBoolean("gcm.n.default_vibrate_timings")) {
            z |= 2;
        }
        if(y0.getBoolean("gcm.n.default_light_settings")) {
            z |= 4;
        }
        q00.setDefaults(((int)z));
        String s9 = y0.getString("gcm.n.tag");
        if(TextUtils.isEmpty(s9)) {
            s9 = "FCM-Notification:" + SystemClock.uptimeMillis();
        }
        return new g(q00, s9);
    }

    @TargetApi(26)
    public static String getOrCreateChannel(Context context0, String s, Bundle bundle0) {
        String s2;
        try {
            if(context0.getPackageManager().getApplicationInfo(context0.getPackageName(), 0).targetSdkVersion < 26) {
                return null;
            }
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
            return null;
        }
        NotificationManager notificationManager0 = (NotificationManager)context0.getSystemService(NotificationManager.class);
        if(!TextUtils.isEmpty(s)) {
            if(notificationManager0.getNotificationChannel(s) != null) {
                return s;
            }
            Log.w("FirebaseMessaging", "Notification Channel requested (" + s + ") has not been created by the app. Manifest configuration, or default, value will be used.");
        }
        String s1 = bundle0.getString("com.google.firebase.messaging.default_notification_channel_id");
        if(TextUtils.isEmpty(s1)) {
            Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
        }
        else {
            if(notificationManager0.getNotificationChannel(s1) != null) {
                return s1;
            }
            Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
        }
        if(notificationManager0.getNotificationChannel("fcm_fallback_notification_channel") == null) {
            int v = context0.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", context0.getPackageName());
            if(v == 0) {
                Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                s2 = "Misc";
            }
            else {
                s2 = context0.getString(v);
            }
            notificationManager0.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", s2, 3));
        }
        return "fcm_fallback_notification_channel";
    }
}

