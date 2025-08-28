package t0;

import android.os.IInterface;

public interface f extends IInterface {
    public static final String DESCRIPTOR;

    static {
        f.DESCRIPTOR = "androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService";
    }

    void isPermissionRevocationEnabledForApp(c arg1);
}

