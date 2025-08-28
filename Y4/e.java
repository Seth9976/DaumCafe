package y4;

import A4.c;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;

public abstract class e {
    public static int getClientVersion(Context context0, String s) {
        PackageInfo packageInfo0 = e.getPackageInfo(context0, s);
        if(packageInfo0 != null) {
            ApplicationInfo applicationInfo0 = packageInfo0.applicationInfo;
            if(applicationInfo0 != null) {
                return applicationInfo0.metaData == null ? -1 : applicationInfo0.metaData.getInt("com.google.android.gms.version", -1);
            }
        }
        return -1;
    }

    public static PackageInfo getPackageInfo(Context context0, String s) {
        try {
            return c.packageManager(context0).getPackageInfo(s, 0x80);
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
            return null;
        }
    }

    public static boolean isPackageSide() [...] // Inlined contents
}

