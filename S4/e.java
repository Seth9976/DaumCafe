package s4;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.content.res.Resources;
import androidx.fragment.app.J;
import u4.F;

public abstract class e extends f {
    public static final String GMS_ERROR_DIALOG = "GooglePlayServicesErrorDialog";
    @Deprecated
    public static final String GOOGLE_PLAY_SERVICES_PACKAGE = "com.google.android.gms";
    @Deprecated
    public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE = 0;
    public static final String GOOGLE_PLAY_STORE_PACKAGE = "com.android.vending";

    static {
        e.GOOGLE_PLAY_SERVICES_VERSION_CODE = f.GOOGLE_PLAY_SERVICES_VERSION_CODE;
    }

    @Deprecated
    public static Dialog getErrorDialog(int v, Activity activity0, int v1) {
        return e.getErrorDialog(v, activity0, v1, null);
    }

    @Deprecated
    public static Dialog getErrorDialog(int v, Activity activity0, int v1, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        if(f.isPlayServicesPossiblyUpdating(activity0, v)) {
            v = 18;
        }
        return c.getInstance().getErrorDialog(activity0, v, v1, dialogInterface$OnCancelListener0);
    }

    @Override  // s4.f
    @Deprecated
    public static PendingIntent getErrorPendingIntent(int v, Context context0, int v1) {
        return f.getErrorPendingIntent(v, context0, v1);
    }

    @Override  // s4.f
    @Deprecated
    public static String getErrorString(int v) {
        return f.getErrorString(v);
    }

    @Override  // s4.f
    public static Context getRemoteContext(Context context0) {
        return f.getRemoteContext(context0);
    }

    @Override  // s4.f
    public static Resources getRemoteResource(Context context0) {
        return f.getRemoteResource(context0);
    }

    @Override  // s4.f
    @Deprecated
    public static int isGooglePlayServicesAvailable(Context context0) {
        return f.isGooglePlayServicesAvailable(context0);
    }

    @Override  // s4.f
    @Deprecated
    public static int isGooglePlayServicesAvailable(Context context0, int v) {
        return f.isGooglePlayServicesAvailable(context0, v);
    }

    @Override  // s4.f
    @Deprecated
    public static boolean isUserRecoverableError(int v) {
        return f.isUserRecoverableError(v);
    }

    @Deprecated
    public static boolean showErrorDialogFragment(int v, Activity activity0, int v1) {
        return e.showErrorDialogFragment(v, activity0, v1, null);
    }

    @Deprecated
    public static boolean showErrorDialogFragment(int v, Activity activity0, int v1, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        return e.showErrorDialogFragment(v, activity0, null, v1, dialogInterface$OnCancelListener0);
    }

    public static boolean showErrorDialogFragment(int v, Activity activity0, J j0, int v1, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        if(f.isPlayServicesPossiblyUpdating(activity0, v)) {
            v = 18;
        }
        c c0 = c.getInstance();
        if(j0 == null) {
            return c0.showErrorDialogFragment(activity0, v, v1, dialogInterface$OnCancelListener0);
        }
        F f0 = F.zac(j0, c.getInstance().getErrorResolutionIntent(activity0, v, "d"), v1);
        c0.getClass();
        AlertDialog alertDialog0 = c.a(activity0, v, f0, dialogInterface$OnCancelListener0);
        if(alertDialog0 == null) {
            return false;
        }
        c.b(activity0, alertDialog0, "GooglePlayServicesErrorDialog", dialogInterface$OnCancelListener0);
        return true;
    }

    @Deprecated
    public static void showErrorNotification(int v, Context context0) {
        c c0 = c.getInstance();
        if(!f.isPlayServicesPossiblyUpdating(context0, v) && !f.isPlayStorePossiblyUpdating(context0, v)) {
            c0.showErrorNotification(context0, v);
            return;
        }
        c0.getClass();
        new l(c0, context0).sendEmptyMessageDelayed(1, 120000L);
    }
}

