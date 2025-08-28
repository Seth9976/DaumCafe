package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.util.Log;
import androidx.privacysandbox.ads.adservices.adid.b;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.Executor;
import jeb.synthetic.TWR;

public abstract class g {
    public static final int DIAGNOSTIC_CURRENT_PROFILE_DOES_NOT_EXIST = 2;
    public static final int DIAGNOSTIC_CURRENT_PROFILE_EXISTS = 1;
    public static final int DIAGNOSTIC_PROFILE_IS_COMPRESSED = 5;
    public static final int DIAGNOSTIC_REF_PROFILE_DOES_NOT_EXIST = 4;
    public static final int DIAGNOSTIC_REF_PROFILE_EXISTS = 3;
    public static final int RESULT_ALREADY_INSTALLED = 2;
    public static final int RESULT_BASELINE_PROFILE_NOT_FOUND = 6;
    public static final int RESULT_BENCHMARK_OPERATION_FAILURE = 15;
    public static final int RESULT_BENCHMARK_OPERATION_SUCCESS = 14;
    public static final int RESULT_BENCHMARK_OPERATION_UNKNOWN = 16;
    public static final int RESULT_DELETE_SKIP_FILE_SUCCESS = 11;
    public static final int RESULT_DESIRED_FORMAT_UNSUPPORTED = 5;
    public static final int RESULT_INSTALL_SKIP_FILE_SUCCESS = 10;
    public static final int RESULT_INSTALL_SUCCESS = 1;
    public static final int RESULT_IO_EXCEPTION = 7;
    public static final int RESULT_META_FILE_REQUIRED_BUT_NOT_FOUND = 9;
    public static final int RESULT_NOT_WRITABLE = 4;
    public static final int RESULT_PARSE_EXCEPTION = 8;
    public static final int RESULT_SAVE_PROFILE_SIGNALLED = 12;
    public static final int RESULT_SAVE_PROFILE_SKIPPED = 13;
    public static final int RESULT_UNSUPPORTED_ART_VERSION = 3;
    public static final d a;
    public static final e b;

    static {
        g.a = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
        g.b = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static void a(PackageInfo packageInfo0, File file0) {
        File file1 = new File(file0, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
        try {
            DataOutputStream dataOutputStream0 = new DataOutputStream(new FileOutputStream(file1));
            try {
                dataOutputStream0.writeLong(packageInfo0.lastUpdateTime);
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(dataOutputStream0, throwable0);
                throw throwable0;
            }
            dataOutputStream0.close();
        }
        catch(IOException unused_ex) {
        }
    }

    public static void b(Context context0, Executor executor0, f f0, boolean z) {
        boolean z3;
        DataInputStream dataInputStream0;
        PackageInfo packageInfo0;
        Context context1 = context0.getApplicationContext();
        String s = context1.getPackageName();
        ApplicationInfo applicationInfo0 = context1.getApplicationInfo();
        AssetManager assetManager0 = context1.getAssets();
        String s1 = new File(applicationInfo0.sourceDir).getName();
        PackageManager packageManager0 = context0.getPackageManager();
        boolean z1 = false;
        try {
            packageInfo0 = packageManager0.getPackageInfo(s, 0);
        }
        catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
            f0.onResultReceived(7, packageManager$NameNotFoundException0);
            o.c(context0, false);
            return;
        }
        File file0 = context0.getFilesDir();
        if(!z) {
            File file1 = new File(file0, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
            boolean z2 = false;
            if(file1.exists()) {
                try {
                    dataInputStream0 = new DataInputStream(new FileInputStream(file1));
                }
                catch(IOException unused_ex) {
                    goto label_28;
                }
                try {
                    long v = dataInputStream0.readLong();
                    goto label_24;
                }
                catch(Throwable throwable0) {
                    try {
                        TWR.safeClose$NT(dataInputStream0, throwable0);
                        throw throwable0;
                    label_24:
                        dataInputStream0.close();
                        if(v == packageInfo0.lastUpdateTime) {
                            goto label_26;
                        }
                    }
                    catch(IOException unused_ex) {
                    }
                    goto label_28;
                }
            label_26:
                z2 = true;
                f0.onResultReceived(2, null);
            }
        label_28:
            if(z2) {
                Log.d("ProfileInstaller", "Skipping profile installation for " + context0.getPackageName());
                o.c(context0, false);
                return;
            }
        }
        Log.d("ProfileInstaller", "Installing profile for " + context0.getPackageName());
        a a0 = new a(assetManager0, executor0, f0, s1, "dexopt/baseline.prof", "dexopt/baseline.profm", new File(new File("/data/misc/profiles/cur/0", s), "primary.prof"));
        if(a0.deviceAllowsProfileInstallerAotWrites()) {
            z3 = a0.read().transcodeIfNeeded().write();
            if(z3) {
                g.a(packageInfo0, file0);
            }
        }
        else {
            z3 = false;
        }
        if(z3 && z) {
            z1 = true;
        }
        o.c(context0, z1);
    }

    public static void writeProfile(Context context0) {
        g.writeProfile(context0, new b(0), g.a);
    }

    public static void writeProfile(Context context0, Executor executor0, f f0) {
        g.b(context0, executor0, f0, false);
    }
}

