package u0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Parcelable;
import androidx.core.util.l;
import java.io.Serializable;
import java.util.ArrayList;

public abstract class m {
    @SuppressLint({"ActionValue"})
    public static final String ACTION_CREATE_REMINDER = "android.intent.action.CREATE_REMINDER";
    public static final String CATEGORY_LEANBACK_LAUNCHER = "android.intent.category.LEANBACK_LAUNCHER";
    public static final String EXTRA_HTML_TEXT = "android.intent.extra.HTML_TEXT";
    public static final String EXTRA_START_PLAYBACK = "android.intent.extra.START_PLAYBACK";
    @SuppressLint({"ActionValue"})
    public static final String EXTRA_TIME = "android.intent.extra.TIME";

    public static Intent createManageUnusedAppRestrictionsIntent(Context context0, String s) {
        if(!r.areUnusedAppRestrictionsAvailable(context0.getPackageManager())) {
            throw new UnsupportedOperationException("Unused App Restriction features are not available on this device");
        }
        int v = Build.VERSION.SDK_INT;
        if(v >= 0x1F) {
            return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").setData(Uri.fromParts("package", s, null));
        }
        Intent intent0 = new Intent("android.intent.action.AUTO_REVOKE_PERMISSIONS").setData(Uri.fromParts("package", s, null));
        return v < 30 ? intent0.setPackage(((String)l.checkNotNull(r.getPermissionRevocationVerifierApp(context0.getPackageManager())))) : intent0;
    }

    @SuppressLint({"ArrayReturn", "NullableCollection"})
    public static Parcelable[] getParcelableArrayExtra(Intent intent0, String s, Class class0) {
        return Build.VERSION.SDK_INT < 34 ? intent0.getParcelableArrayExtra(s) : ((Parcelable[])u0.l.a(intent0, s, class0));
    }

    @SuppressLint({"ConcreteCollection", "NullableCollection"})
    public static ArrayList getParcelableArrayListExtra(Intent intent0, String s, Class class0) {
        return Build.VERSION.SDK_INT < 34 ? intent0.getParcelableArrayListExtra(s) : u0.l.b(intent0, s, class0);
    }

    public static Object getParcelableExtra(Intent intent0, String s, Class class0) {
        if(Build.VERSION.SDK_INT >= 34) {
            return u0.l.c(intent0, s, class0);
        }
        Object object0 = intent0.getParcelableExtra(s);
        return class0.isInstance(object0) ? object0 : null;
    }

    public static Serializable getSerializableExtra(Intent intent0, String s, Class class0) {
        if(Build.VERSION.SDK_INT >= 34) {
            return u0.l.d(intent0, s, class0);
        }
        Serializable serializable0 = intent0.getSerializableExtra(s);
        return class0.isInstance(serializable0) ? serializable0 : null;
    }

    public static Intent makeMainSelectorActivity(String s, String s1) {
        return Intent.makeMainSelectorActivity(s, s1);
    }
}

