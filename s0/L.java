package s0;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.DragEvent;
import android.view.View;
import androidx.compose.animation.j0;
import androidx.core.view.x;
import java.util.Arrays;
import java.util.HashSet;
import u0.h;
import u0.o;

public abstract class l extends h {
    public static void finishAffinity(Activity activity0) {
        activity0.finishAffinity();
    }

    public static void finishAfterTransition(Activity activity0) {
        a.a(activity0);
    }

    public static i getPermissionCompatDelegate() {
        return null;
    }

    public static Uri getReferrer(Activity activity0) {
        return b.a(activity0);
    }

    @Deprecated
    public static boolean invalidateOptionsMenu(Activity activity0) {
        activity0.invalidateOptionsMenu();
        return true;
    }

    public static boolean isLaunchedFromBubble(Activity activity0) {
        int v = Build.VERSION.SDK_INT;
        if(v >= 0x1F) {
            return f.a(activity0);
        }
        switch(v) {
            case 29: {
                return activity0.getWindowManager().getDefaultDisplay() != null && activity0.getWindowManager().getDefaultDisplay().getDisplayId() != 0;
            }
            case 30: {
                return e.a(activity0) != null && e.a(activity0).getDisplayId() != 0;
            }
            default: {
                return false;
            }
        }
    }

    public static void postponeEnterTransition(Activity activity0) {
        a.b(activity0);
    }

    public static void recreate(Activity activity0) {
        activity0.recreate();
    }

    public static x requestDragAndDropPermissions(Activity activity0, DragEvent dragEvent0) {
        return x.request(activity0, dragEvent0);
    }

    public static void requestPermissions(Activity activity0, String[] arr_s, int v) {
        HashSet hashSet0 = new HashSet();
        for(int v2 = 0; v2 < arr_s.length; ++v2) {
            if(TextUtils.isEmpty(arr_s[v2])) {
                throw new IllegalArgumentException(j0.r(new StringBuilder("Permission request for permissions "), Arrays.toString(arr_s), " must not contain null or empty values"));
            }
            if(Build.VERSION.SDK_INT < 33 && TextUtils.equals(arr_s[v2], "android.permission.POST_NOTIFICATIONS")) {
                hashSet0.add(v2);
            }
        }
        int v3 = hashSet0.size();
        String[] arr_s1 = v3 <= 0 ? arr_s : new String[arr_s.length - v3];
        if(v3 > 0) {
            if(v3 == arr_s.length) {
                return;
            }
            int v4 = 0;
            for(int v1 = 0; v1 < arr_s.length; ++v1) {
                if(!hashSet0.contains(v1)) {
                    arr_s1[v4] = arr_s[v1];
                    ++v4;
                }
            }
        }
        if(activity0 instanceof j) {
            ((j)activity0).validateRequestPermissionsRequestCode(v);
        }
        c.b(activity0, arr_s, v);
    }

    public static View requireViewById(Activity activity0, int v) {
        return (View)d.a(activity0, v);
    }

    public static void setEnterSharedElementCallback(Activity activity0, z1 z10) {
        a.c(activity0, (z10 == null ? null : new k(z10)));
    }

    public static void setExitSharedElementCallback(Activity activity0, z1 z10) {
        a.d(activity0, (z10 == null ? null : new k(z10)));
    }

    public static void setLocusContext(Activity activity0, o o0, Bundle bundle0) {
        if(Build.VERSION.SDK_INT >= 30) {
            e.b(activity0, o0, bundle0);
        }
    }

    public static void setPermissionCompatDelegate(i i0) {
    }

    public static boolean shouldShowRequestPermissionRationale(Activity activity0, String s) {
        int v = Build.VERSION.SDK_INT;
        if(v < 33 && TextUtils.equals("android.permission.POST_NOTIFICATIONS", s)) {
            return false;
        }
        if(v >= 0x20) {
            return g.a(activity0, s);
        }
        return v == 0x1F ? f.b(activity0, s) : c.c(activity0, s);
    }

    public static void startActivityForResult(Activity activity0, Intent intent0, int v, Bundle bundle0) {
        activity0.startActivityForResult(intent0, v, bundle0);
    }

    public static void startIntentSenderForResult(Activity activity0, IntentSender intentSender0, int v, Intent intent0, int v1, int v2, int v3, Bundle bundle0) {
        activity0.startIntentSenderForResult(intentSender0, v, intent0, v1, v2, v3, bundle0);
    }

    public static void startPostponedEnterTransition(Activity activity0) {
        a.e(activity0);
    }
}

