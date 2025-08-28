package Q1;

import A6.a;
import android.content.ComponentName;
import android.content.pm.PackageManager.ComponentInfoFlags;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;

public abstract class u {
    public static ServiceInfo a(PackageManager packageManager0, ComponentName componentName0, PackageManager.ComponentInfoFlags packageManager$ComponentInfoFlags0) {
        return a.g(packageManager0, componentName0, packageManager$ComponentInfoFlags0);
    }

    public static PackageManager.ComponentInfoFlags b(long v) {
        return a.d(v);
    }
}

