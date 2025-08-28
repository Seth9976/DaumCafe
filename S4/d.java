package s4;

import A4.c;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager.NameNotFoundException;
import android.text.TextUtils;
import com.google.android.gms.internal.common.i;
import u4.l0;
import y4.j;

public class d {
    public static final String GOOGLE_PLAY_SERVICES_PACKAGE = "com.google.android.gms";
    public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE = 0;
    public static final String GOOGLE_PLAY_STORE_PACKAGE = "com.android.vending";
    public static final d a;

    static {
        d.GOOGLE_PLAY_SERVICES_VERSION_CODE = f.GOOGLE_PLAY_SERVICES_VERSION_CODE;
        d.a = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public void cancelAvailabilityErrorNotifications(Context context0) {
        f.cancelAvailabilityErrorNotifications(context0);
    }

    public int getApkVersion(Context context0) {
        return f.getApkVersion(context0);
    }

    public int getClientVersion(Context context0) {
        return f.getClientVersion(context0);
    }

    @Deprecated
    public Intent getErrorResolutionIntent(int v) {
        return this.getErrorResolutionIntent(null, v, null);
    }

    public Intent getErrorResolutionIntent(Context context0, int v, String s) {
        switch(v) {
            case 1: 
            case 2: {
                if(context0 != null && j.isWearableWithoutPlayStore(context0)) {
                    return l0.zza();
                }
                StringBuilder stringBuilder0 = new StringBuilder("gcore_");
                stringBuilder0.append(d.GOOGLE_PLAY_SERVICES_VERSION_CODE);
                stringBuilder0.append("-");
                if(!TextUtils.isEmpty(s)) {
                    stringBuilder0.append(s);
                }
                stringBuilder0.append("-");
                if(context0 != null) {
                    stringBuilder0.append(context0.getPackageName());
                }
                stringBuilder0.append("-");
                if(context0 != null) {
                    try {
                        stringBuilder0.append(c.packageManager(context0).getPackageInfo(context0.getPackageName(), 0).versionCode);
                    }
                    catch(PackageManager.NameNotFoundException unused_ex) {
                    }
                }
                return l0.zzb("com.google.android.gms", stringBuilder0.toString());
            }
            case 3: {
                return l0.zzc("com.google.android.gms");
            }
            default: {
                return null;
            }
        }
    }

    public PendingIntent getErrorResolutionPendingIntent(Context context0, int v, int v1) {
        return this.getErrorResolutionPendingIntent(context0, v, v1, null);
    }

    public PendingIntent getErrorResolutionPendingIntent(Context context0, int v, int v1, String s) {
        Intent intent0 = this.getErrorResolutionIntent(context0, v, s);
        return intent0 == null ? null : PendingIntent.getActivity(context0, v1, intent0, i.zza | 0x8000000);
    }

    public String getErrorString(int v) {
        return f.getErrorString(v);
    }

    public static d getInstance() {
        return d.a;
    }

    public int isGooglePlayServicesAvailable(Context context0) {
        return this.isGooglePlayServicesAvailable(context0, d.GOOGLE_PLAY_SERVICES_VERSION_CODE);
    }

    public int isGooglePlayServicesAvailable(Context context0, int v) {
        int v1 = f.isGooglePlayServicesAvailable(context0, v);
        return f.isPlayServicesPossiblyUpdating(context0, v1) ? 18 : v1;
    }

    public boolean isPlayServicesPossiblyUpdating(Context context0, int v) {
        return f.isPlayServicesPossiblyUpdating(context0, v);
    }

    public boolean isPlayStorePossiblyUpdating(Context context0, int v) {
        return f.isPlayStorePossiblyUpdating(context0, v);
    }

    public boolean isUninstalledAppPossiblyUpdating(Context context0, String s) {
        return f.a(context0, s);
    }

    public boolean isUserResolvableError(int v) {
        return f.isUserRecoverableError(v);
    }

    public void verifyGooglePlayServicesIsAvailable(Context context0, int v) {
        f.ensurePlayServicesAvailable(context0, v);
    }
}

