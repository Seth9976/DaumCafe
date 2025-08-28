package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build.VERSION;
import androidx.concurrent.futures.n;
import com.google.common.util.concurrent.l1;
import java.io.File;
import java.io.IOException;
import jeb.synthetic.TWR;

public abstract class o {
    public static final n a;
    public static final Object b;
    public static androidx.profileinstaller.n c;

    static {
        o.a = n.create();
        o.b = new Object();
        o.c = null;
    }

    public static long a(Context context0) {
        PackageManager packageManager0 = context0.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT < 33 ? packageManager0.getPackageInfo(context0.getPackageName(), 0).lastUpdateTime : l.a(packageManager0, context0).lastUpdateTime;
    }

    public static androidx.profileinstaller.n b(boolean z, boolean z1, boolean z2, int v) {
        androidx.profileinstaller.n n0 = new androidx.profileinstaller.n(z, z1, z2, v);
        o.c = n0;
        o.a.set(n0);
        return o.c;
    }

    public static androidx.profileinstaller.n c(Context context0, boolean z) {
        m m0;
        File file2;
        long v3;
        long v2;
        boolean z2;
        boolean z1;
        AssetFileDescriptor assetFileDescriptor0;
        int v;
        if(!z) {
            androidx.profileinstaller.n n0 = o.c;
            if(n0 != null) {
                return n0;
            }
        }
        Object object0 = o.b;
        __monitor_enter(object0);
        try {
            if(!z) {
                goto label_7;
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            goto label_70;
        }
    label_7:
        androidx.profileinstaller.n n1 = o.c;
        if(n1 != null) {
            __monitor_exit(object0);
            return n1;
        }
        try {
        label_11:
            v = 0;
            assetFileDescriptor0 = context0.getAssets().openFd("dexopt/baseline.prof");
        }
        catch(IOException unused_ex) {
            goto label_23;
        }
        catch(Throwable throwable0) {
            goto label_70;
        }
        try {
            if(assetFileDescriptor0.getLength() > 0L) {
                goto label_18;
            }
            else {
                goto label_20;
            }
            goto label_21;
        }
        catch(Throwable throwable1) {
            try {
                TWR.safeClose$NT(assetFileDescriptor0, throwable1);
                throw throwable1;
            label_18:
                z1 = true;
                goto label_21;
            label_20:
                z1 = false;
            label_21:
                assetFileDescriptor0.close();
                goto label_24;
            }
            catch(IOException unused_ex) {
            }
            catch(Throwable throwable0) {
                goto label_70;
            }
        }
    label_23:
        z1 = false;
    label_24:
        if(Build.VERSION.SDK_INT != 30) {
            try {
                File file0 = new File(new File("/data/misc/profiles/ref/", context0.getPackageName()), "primary.prof");
                long v1 = file0.length();
                z2 = file0.exists() && v1 > 0L;
                File file1 = new File(new File("/data/misc/profiles/cur/0/", context0.getPackageName()), "primary.prof");
                v2 = file1.length();
                if(!file1.exists() || v2 <= 0L) {
                    goto label_33;
                }
                else {
                    goto label_31;
                }
                goto label_34;
            }
            catch(Throwable throwable0) {
                goto label_70;
            }
        label_31:
            boolean z3 = true;
            goto label_34;
        label_33:
            z3 = false;
            try {
            label_34:
                v3 = o.a(context0);
                goto label_38;
            }
            catch(PackageManager.NameNotFoundException unused_ex) {
                __monitor_exit(object0);
                return o.b(z2, z3, z1, 0x10000);
                try {
                label_38:
                    file2 = new File(context0.getFilesDir(), "profileInstalled");
                    if(file2.exists()) {
                        try {
                            m0 = m.a(file2);
                            goto label_46;
                        }
                        catch(IOException unused_ex) {
                        }
                        goto label_44;
                    }
                    else {
                        m0 = null;
                    }
                    goto label_46;
                }
                catch(Throwable throwable0) {
                    goto label_70;
                }
            label_44:
                __monitor_exit(object0);
                return o.b(z2, z3, z1, 0x20000);
                try {
                label_46:
                    if(m0 == null || m0.c != v3) {
                    label_51:
                        if(!z1) {
                            v = 0x50000;
                        }
                        else if(z2) {
                            v = 1;
                        }
                        else if(z3) {
                            v = 2;
                        }
                    }
                    else {
                        int v4 = m0.b;
                        if(v4 != 2) {
                            v = v4;
                            goto label_59;
                        }
                        goto label_51;
                    }
                label_59:
                    if(z && z3 && v != 1) {
                        v = 2;
                    }
                    if(m0 != null && m0.b == 2 && v == 1 && v1 < m0.d) {
                        v = 3;
                    }
                    m m1 = new m(1, v, v3, v2);
                    if(m0 == null || !m0.equals(m1)) {
                        try {
                            m1.b(file2);
                        }
                        catch(IOException unused_ex) {
                            v = 0x30000;
                        }
                    }
                }
                catch(Throwable throwable0) {
                    goto label_70;
                }
            }
            catch(Throwable throwable0) {
            label_70:
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            return o.b(z2, z3, z1, v);
        }
        __monitor_exit(object0);
        return o.b(false, false, z1, 0x40000);
    }

    public static l1 getCompilationStatusAsync() {
        return o.a;
    }

    public static androidx.profileinstaller.n writeProfileVerification(Context context0) {
        return o.c(context0, false);
    }
}

