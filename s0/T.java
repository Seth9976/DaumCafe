package s0;

import android.app.AppOpsManager;
import android.content.Context;

public abstract class t {
    public static Object a(Context context0, Class class0) {
        return context0.getSystemService(class0);
    }

    public static int b(AppOpsManager appOpsManager0, String s, String s1) {
        return appOpsManager0.noteProxyOp(s, s1);
    }

    public static int c(AppOpsManager appOpsManager0, String s, String s1) {
        return appOpsManager0.noteProxyOpNoThrow(s, s1);
    }

    public static String d(String s) {
        return AppOpsManager.permissionToOp(s);
    }
}

