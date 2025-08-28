package s0;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Build.VERSION;

public abstract class v {
    public static final int MODE_ALLOWED = 0;
    public static final int MODE_DEFAULT = 3;
    public static final int MODE_ERRORED = 2;
    public static final int MODE_IGNORED = 1;

    public static int checkOrNoteProxyOp(Context context0, int v, String s, String s1) {
        if(Build.VERSION.SDK_INT >= 29) {
            AppOpsManager appOpsManager0 = u.c(context0);
            int v1 = u.a(appOpsManager0, s, Binder.getCallingUid(), s1);
            return v1 == 0 ? u.a(appOpsManager0, s, v, u.b(context0)) : v1;
        }
        return v.noteProxyOpNoThrow(context0, s, s1);
    }

    public static int noteOp(Context context0, String s, int v, String s1) {
        return ((AppOpsManager)context0.getSystemService("appops")).noteOp(s, v, s1);
    }

    public static int noteOpNoThrow(Context context0, String s, int v, String s1) {
        return ((AppOpsManager)context0.getSystemService("appops")).noteOpNoThrow(s, v, s1);
    }

    public static int noteProxyOp(Context context0, String s, String s1) {
        return t.b(((AppOpsManager)t.a(context0, AppOpsManager.class)), s, s1);
    }

    public static int noteProxyOpNoThrow(Context context0, String s, String s1) {
        return t.c(((AppOpsManager)t.a(context0, AppOpsManager.class)), s, s1);
    }

    public static String permissionToOp(String s) {
        return t.d(s);
    }
}

