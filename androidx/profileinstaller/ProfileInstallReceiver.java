package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Process;
import androidx.privacysandbox.ads.adservices.adid.b;
import java.io.File;

public class ProfileInstallReceiver extends BroadcastReceiver {
    public static final String ACTION_BENCHMARK_OPERATION = "androidx.profileinstaller.action.BENCHMARK_OPERATION";
    public static final String ACTION_INSTALL_PROFILE = "androidx.profileinstaller.action.INSTALL_PROFILE";
    public static final String ACTION_SAVE_PROFILE = "androidx.profileinstaller.action.SAVE_PROFILE";
    public static final String ACTION_SKIP_FILE = "androidx.profileinstaller.action.SKIP_FILE";

    public ProfileInstallReceiver() {
        super();
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
        PackageInfo packageInfo0;
        if(intent0 == null) {
            return;
        }
        String s = intent0.getAction();
        if("androidx.profileinstaller.action.INSTALL_PROFILE".equals(s)) {
            g.b(context0, new b(0), new c(this), true);
            return;
        }
        if("androidx.profileinstaller.action.SKIP_FILE".equals(s)) {
            Bundle bundle0 = intent0.getExtras();
            if(bundle0 != null) {
                String s1 = bundle0.getString("EXTRA_SKIP_FILE_OPERATION");
                if("WRITE_SKIP_FILE".equals(s1)) {
                    c c0 = new c(this);
                    String s2 = context0.getApplicationContext().getPackageName();
                    PackageManager packageManager0 = context0.getPackageManager();
                    try {
                        packageInfo0 = packageManager0.getPackageInfo(s2, 0);
                    }
                    catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
                        c0.onResultReceived(7, packageManager$NameNotFoundException0);
                        return;
                    }
                    g.a(packageInfo0, context0.getFilesDir());
                    c0.onResultReceived(10, null);
                    return;
                }
                if("DELETE_SKIP_FILE".equals(s1)) {
                    c c1 = new c(this);
                    new File(context0.getFilesDir(), "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
                    c1.onResultReceived(11, null);
                }
            }
        }
        else {
            if("androidx.profileinstaller.action.SAVE_PROFILE".equals(s)) {
                c c2 = new c(this);
                Process.sendSignal(Process.myPid(), 10);
                c2.onResultReceived(12, null);
                return;
            }
            if("androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(s)) {
                Bundle bundle1 = intent0.getExtras();
                if(bundle1 != null) {
                    String s3 = bundle1.getString("EXTRA_BENCHMARK_OPERATION");
                    c c3 = new c(this);
                    if("DROP_SHADER_CACHE".equals(s3)) {
                        if(k.c((Build.VERSION.SDK_INT < 34 ? context0.createDeviceProtectedStorageContext().getCodeCacheDir() : context0.createDeviceProtectedStorageContext().getCacheDir()))) {
                            c3.onResultReceived(14, null);
                            return;
                        }
                        c3.onResultReceived(15, null);
                        return;
                    }
                    c3.onResultReceived(16, null);
                }
            }
        }
    }
}

