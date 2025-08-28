package v;

import android.content.pm.PackageManager;

public abstract class g0 {
    public static boolean a(PackageManager packageManager0) {
        return packageManager0.hasSystemFeature("android.hardware.fingerprint");
    }
}

