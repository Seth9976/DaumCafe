package y4;

import A4.c;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.util.Log;
import s4.g;

public abstract class p {
    public static boolean isGooglePlayServicesUid(Context context0, int v) {
        if(!p.uidHasPackageName(context0, v, "com.google.android.gms")) {
            return false;
        }
        PackageManager packageManager0 = context0.getPackageManager();
        try {
            PackageInfo packageInfo0 = packageManager0.getPackageInfo("com.google.android.gms", 0x40);
            return g.getInstance(context0).isGooglePublicSignedPackage(packageInfo0);
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
            if(Log.isLoggable("UidVerifier", 3)) {
                Log.d("UidVerifier", "Package manager can\'t find google play services package, defaulting to false");
            }
            return false;
        }
    }

    @TargetApi(19)
    public static boolean uidHasPackageName(Context context0, int v, String s) {
        return c.packageManager(context0).zza(v, s);
    }
}

