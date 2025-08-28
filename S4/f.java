package s4;

import A4.c;
import android.annotation.TargetApi;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller.SessionInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.UserManager;
import android.util.Log;
import androidx.compose.ui.contentcapture.a;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException;
import com.google.android.gms.common.GooglePlayServicesMissingManifestValueException;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import u4.V;
import u4.s;
import y4.e;
import y4.j;
import y4.p;
import y4.r;

public abstract class f {
    public static final String GOOGLE_PLAY_GAMES_PACKAGE = "com.google.android.play.games";
    @Deprecated
    public static final String GOOGLE_PLAY_SERVICES_PACKAGE = "com.google.android.gms";
    @Deprecated
    public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE = 12451000;
    public static final String GOOGLE_PLAY_STORE_PACKAGE = "com.android.vending";
    public static final AtomicBoolean a = null;
    public static boolean b = false;
    public static boolean c = false;
    public static final AtomicBoolean d;

    static {
        f.a = new AtomicBoolean();
        f.d = new AtomicBoolean();
    }

    public static boolean a(Context context0, String s) {
        boolean z = s.equals("com.google.android.gms");
        try {
            List list0 = context0.getPackageManager().getPackageInstaller().getAllSessions();
        }
        catch(Exception unused_ex) {
            return false;
        }
        for(Object object0: list0) {
            if(s.equals(((PackageInstaller.SessionInfo)object0).getAppPackageName())) {
                return true;
            }
            if(false) {
                break;
            }
        }
        PackageManager packageManager0 = context0.getPackageManager();
        try {
            ApplicationInfo applicationInfo0 = packageManager0.getApplicationInfo(s, 0x2000);
            if(z) {
                return applicationInfo0.enabled;
            }
            if(applicationInfo0.enabled && !f.isRestrictedUserProfile(context0)) {
                return true;
            }
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
        }
        return false;
    }

    @Deprecated
    public static void cancelAvailabilityErrorNotifications(Context context0) {
        if(f.a.getAndSet(true)) {
            return;
        }
        try {
            NotificationManager notificationManager0 = (NotificationManager)context0.getSystemService("notification");
            if(notificationManager0 != null) {
                notificationManager0.cancel(10436);
            }
        }
        catch(SecurityException unused_ex) {
        }
    }

    public static void enableUsingApkIndependentContext() {
        f.d.set(true);
    }

    @Deprecated
    public static void ensurePlayServicesAvailable(Context context0, int v) {
        int v1 = d.getInstance().isGooglePlayServicesAvailable(context0, v);
        if(v1 != 0) {
            Intent intent0 = d.getInstance().getErrorResolutionIntent(context0, v1, "e");
            Log.e("GooglePlayServicesUtil", "GooglePlayServices not available due to error " + v1);
            if(intent0 != null) {
                throw new GooglePlayServicesRepairableException(v1, "Google Play Services not available", intent0);
            }
            throw new GooglePlayServicesNotAvailableException(v1);
        }
        return;
    }

    @Deprecated
    public static int getApkVersion(Context context0) {
        try {
            return context0.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
            Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            return 0;
        }
    }

    @Deprecated
    public static int getClientVersion(Context context0) {
        s.checkState(true);
        return e.getClientVersion(context0, context0.getPackageName());
    }

    @Deprecated
    public static PendingIntent getErrorPendingIntent(int v, Context context0, int v1) {
        return d.getInstance().getErrorResolutionPendingIntent(context0, v, v1);
    }

    @Deprecated
    public static String getErrorString(int v) {
        return ConnectionResult.a(v);
    }

    @Deprecated
    public static Intent getGooglePlayServicesAvailabilityRecoveryIntent(int v) {
        return d.getInstance().getErrorResolutionIntent(null, v, null);
    }

    public static Context getRemoteContext(Context context0) {
        try {
            return context0.createPackageContext("com.google.android.gms", 3);
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
            return null;
        }
    }

    public static Resources getRemoteResource(Context context0) {
        try {
            return context0.getPackageManager().getResourcesForApplication("com.google.android.gms");
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
            return null;
        }
    }

    public static boolean honorsDebugCertificates(Context context0) {
        if(!f.c) {
            try {
                try {
                    PackageInfo packageInfo0 = c.packageManager(context0).getPackageInfo("com.google.android.gms", 0x40);
                    g.getInstance(context0);
                    f.b = packageInfo0 == null || g.zzb(packageInfo0, false) || !g.zzb(packageInfo0, true) ? false : true;
                    f.c = true;
                    return f.b || !j.isUserBuild();
                }
                catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
                }
                Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", packageManager$NameNotFoundException0);
            }
            catch(Throwable throwable0) {
                f.c = true;
                throw throwable0;
            }
            f.c = true;
            return f.b || !j.isUserBuild();
        }
        return f.b || !j.isUserBuild();
    }

    @Deprecated
    public static int isGooglePlayServicesAvailable(Context context0) {
        return f.isGooglePlayServicesAvailable(context0, f.GOOGLE_PLAY_SERVICES_VERSION_CODE);
    }

    @Deprecated
    public static int isGooglePlayServicesAvailable(Context context0, int v) {
        PackageInfo packageInfo1;
        PackageInfo packageInfo0;
        try {
            context0.getResources().getString(h.common_google_play_services_unknown_issue);
        }
        catch(Throwable unused_ex) {
            Log.e("GooglePlayServicesUtil", "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included.");
        }
        if(!"com.google.android.gms".equals(context0.getPackageName()) && !f.d.get()) {
            int v1 = V.zza(context0);
            if(v1 == 0) {
                throw new GooglePlayServicesMissingManifestValueException();
            }
            if(v1 != f.GOOGLE_PLAY_SERVICES_VERSION_CODE) {
                throw new GooglePlayServicesIncorrectManifestValueException(v1);
            }
        }
        boolean z = !j.isWearableWithoutPlayStore(context0) && !j.zzb(context0);
        s.checkArgument(v >= 0);
        String s = context0.getPackageName();
        PackageManager packageManager0 = context0.getPackageManager();
        if(z) {
            try {
                packageInfo0 = packageManager0.getPackageInfo("com.android.vending", 0x2040);
            }
            catch(PackageManager.NameNotFoundException unused_ex) {
                Log.w("GooglePlayServicesUtil", s + " requires the Google Play Store, but it is missing.");
                return 9;
            }
        }
        else {
            packageInfo0 = null;
        }
        try {
            packageInfo1 = packageManager0.getPackageInfo("com.google.android.gms", 0x40);
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
            Log.w("GooglePlayServicesUtil", s + " requires Google Play services, but they are missing.");
            return 1;
        }
        g.getInstance(context0);
        if(!g.zzb(packageInfo1, true)) {
            Log.w("GooglePlayServicesUtil", s + " requires Google Play services, but their signature is invalid.");
            return 9;
        }
        if(z) {
            s.checkNotNull(packageInfo0);
            if(!g.zzb(packageInfo0, true)) {
                Log.w("GooglePlayServicesUtil", s + " requires Google Play Store, but its signature is invalid.");
                return 9;
            }
        }
        if(z && packageInfo0 != null && !packageInfo0.signatures[0].equals(packageInfo1.signatures[0])) {
            Log.w("GooglePlayServicesUtil", s + " requires Google Play Store, but its signature doesn\'t match that of Google Play services.");
            return 9;
        }
        if(r.zza(packageInfo1.versionCode) < r.zza(v)) {
            int v2 = packageInfo1.versionCode;
            StringBuilder stringBuilder0 = a.v("Google Play services out of date for ", v, s, ".  Requires ", " but found ");
            stringBuilder0.append(v2);
            Log.w("GooglePlayServicesUtil", stringBuilder0.toString());
            return 2;
        }
        ApplicationInfo applicationInfo0 = packageInfo1.applicationInfo;
        if(applicationInfo0 == null) {
            try {
                return packageManager0.getApplicationInfo("com.google.android.gms", 0).enabled ? 0 : 3;
            }
            catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
                Log.wtf("GooglePlayServicesUtil", s + " requires Google Play services, but they\'re missing when getting application info.", packageManager$NameNotFoundException0);
                return 1;
            }
        }
        return applicationInfo0.enabled ? 0 : 3;
    }

    @Deprecated
    public static boolean isGooglePlayServicesUid(Context context0, int v) {
        return p.isGooglePlayServicesUid(context0, v);
    }

    @Deprecated
    public static boolean isPlayServicesPossiblyUpdating(Context context0, int v) {
        switch(v) {
            case 1: {
                return f.a(context0, "com.google.android.gms");
            }
            case 18: {
                return true;
            }
            default: {
                return false;
            }
        }
    }

    @Deprecated
    public static boolean isPlayStorePossiblyUpdating(Context context0, int v) {
        return v == 9 ? f.a(context0, "com.android.vending") : false;
    }

    @TargetApi(18)
    public static boolean isRestrictedUserProfile(Context context0) {
        Object object0 = context0.getSystemService("user");
        s.checkNotNull(object0);
        Bundle bundle0 = ((UserManager)object0).getApplicationRestrictions(context0.getPackageName());
        return bundle0 != null && "true".equals(bundle0.getString("restricted_profile"));
    }

    @Deprecated
    public static boolean isSidewinderDevice(Context context0) {
        return j.isSidewinder(context0);
    }

    @Deprecated
    public static boolean isUserRecoverableError(int v) {
        return v == 1 || v == 2 || v == 3 || v == 9;
    }

    @TargetApi(19)
    @Deprecated
    public static boolean uidHasPackageName(Context context0, int v, String s) {
        return p.uidHasPackageName(context0, v, s);
    }
}

