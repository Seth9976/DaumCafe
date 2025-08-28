package u0;

import K0.a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build.VERSION;
import android.util.Log;
import androidx.concurrent.futures.h;
import androidx.concurrent.futures.n;
import androidx.core.os.w;
import com.google.common.util.concurrent.l1;
import gb.m;
import java.util.concurrent.Executors;

public abstract class r {
    @SuppressLint({"ActionValue"})
    public static final String ACTION_PERMISSION_REVOCATION_SETTINGS = "android.intent.action.AUTO_REVOKE_PERMISSIONS";
    public static final String LOG_TAG = "PackageManagerCompat";

    // 去混淆评级： 中等(80)
    public static boolean areUnusedAppRestrictionsAvailable(PackageManager packageManager0) {
        return Build.VERSION.SDK_INT >= 30 || Build.VERSION.SDK_INT < 30 && r.getPermissionRevocationVerifierApp(packageManager0) != null;
    }

    public static String getPermissionRevocationVerifierApp(PackageManager packageManager0) {
        String s = null;
        for(Object object0: packageManager0.queryIntentActivities(new Intent("android.intent.action.AUTO_REVOKE_PERMISSIONS").setData(Uri.fromParts("package", "com.example", null)), 0)) {
            String s1 = ((ResolveInfo)object0).activityInfo.packageName;
            if(packageManager0.checkPermission("android.permission.PACKAGE_VERIFICATION_AGENT", s1) == 0) {
                if(s != null) {
                    return s;
                }
                s = s1;
            }
        }
        return s;
    }

    public static l1 getUnusedAppRestrictionsStatus(Context context0) {
        l1 l10 = n.create();
        if(!w.isUserUnlocked(context0)) {
            ((n)l10).set(0);
            Log.e("PackageManagerCompat", "User is in locked direct boot mode");
            return l10;
        }
        if(!r.areUnusedAppRestrictionsAvailable(context0.getPackageManager())) {
            ((n)l10).set(1);
            return l10;
        }
        int v = context0.getApplicationInfo().targetSdkVersion;
        if(v < 30) {
            ((n)l10).set(0);
            Log.e("PackageManagerCompat", "Target SDK version below API 30");
            return l10;
        }
        int v1 = Build.VERSION.SDK_INT;
        int v2 = 2;
        int v3 = 4;
        if(v1 >= 0x1F) {
            if(a.a(context0)) {
                if(v >= 0x1F) {
                    v3 = 5;
                }
                ((n)l10).set(v3);
                return l10;
            }
            ((n)l10).set(2);
            return l10;
        }
        if(v1 == 30) {
            if(a.a(context0)) {
                v2 = 4;
            }
            ((n)l10).set(v2);
            return l10;
        }
        u u0 = new u(context0);
        ((h)l10).addListener(new m(u0, 21), Executors.newSingleThreadExecutor());
        u0.connectAndFetchResult(((n)l10));
        return l10;
    }
}

