package v;

import android.app.KeyguardManager;
import android.content.Context;

public abstract class f0 {
    public static KeyguardManager a(Context context0) {
        return (KeyguardManager)context0.getSystemService(KeyguardManager.class);
    }

    public static boolean b(KeyguardManager keyguardManager0) {
        return keyguardManager0.isDeviceSecure();
    }
}

