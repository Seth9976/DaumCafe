package s0;

import android.app.AppOpsManager;
import android.content.Context;

public abstract class u {
    public static int a(AppOpsManager appOpsManager0, String s, int v, String s1) {
        return appOpsManager0 == null ? 1 : appOpsManager0.checkOpNoThrow(s, v, s1);
    }

    public static String b(Context context0) {
        return context0.getOpPackageName();
    }

    public static AppOpsManager c(Context context0) {
        return (AppOpsManager)context0.getSystemService(AppOpsManager.class);
    }
}

