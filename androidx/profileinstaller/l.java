package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.PackageInfoFlags;
import android.content.pm.PackageManager;

public abstract class l {
    public static PackageInfo a(PackageManager packageManager0, Context context0) {
        return packageManager0.getPackageInfo(context0.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
    }
}

