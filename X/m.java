package x;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.SparseArray;
import u0.h;

public final class m {
    public static final int COLOR_SCHEME_DARK = 2;
    public static final int COLOR_SCHEME_LIGHT = 1;
    public static final int COLOR_SCHEME_SYSTEM = 0;
    public static final String EXTRA_ACTION_BUTTON_BUNDLE = "android.support.customtabs.extra.ACTION_BUTTON_BUNDLE";
    public static final String EXTRA_CLOSE_BUTTON_ICON = "android.support.customtabs.extra.CLOSE_BUTTON_ICON";
    public static final String EXTRA_COLOR_SCHEME = "androidx.browser.customtabs.extra.COLOR_SCHEME";
    public static final String EXTRA_COLOR_SCHEME_PARAMS = "androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS";
    @Deprecated
    public static final String EXTRA_DEFAULT_SHARE_MENU_ITEM = "android.support.customtabs.extra.SHARE_MENU_ITEM";
    public static final String EXTRA_ENABLE_INSTANT_APPS = "android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS";
    public static final String EXTRA_ENABLE_URLBAR_HIDING = "android.support.customtabs.extra.ENABLE_URLBAR_HIDING";
    public static final String EXTRA_EXIT_ANIMATION_BUNDLE = "android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE";
    public static final String EXTRA_MENU_ITEMS = "android.support.customtabs.extra.MENU_ITEMS";
    public static final String EXTRA_NAVIGATION_BAR_COLOR = "androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR";
    public static final String EXTRA_NAVIGATION_BAR_DIVIDER_COLOR = "androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR";
    public static final String EXTRA_REMOTEVIEWS = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS";
    public static final String EXTRA_REMOTEVIEWS_CLICKED_ID = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS_CLICKED_ID";
    public static final String EXTRA_REMOTEVIEWS_PENDINGINTENT = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS_PENDINGINTENT";
    public static final String EXTRA_REMOTEVIEWS_VIEW_IDS = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS_VIEW_IDS";
    public static final String EXTRA_SECONDARY_TOOLBAR_COLOR = "android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR";
    public static final String EXTRA_SESSION = "android.support.customtabs.extra.SESSION";
    public static final String EXTRA_SESSION_ID = "android.support.customtabs.extra.SESSION_ID";
    public static final String EXTRA_SHARE_STATE = "androidx.browser.customtabs.extra.SHARE_STATE";
    public static final String EXTRA_TINT_ACTION_BUTTON = "android.support.customtabs.extra.TINT_ACTION_BUTTON";
    public static final String EXTRA_TITLE_VISIBILITY_STATE = "android.support.customtabs.extra.TITLE_VISIBILITY";
    public static final String EXTRA_TOOLBAR_COLOR = "android.support.customtabs.extra.TOOLBAR_COLOR";
    public static final String EXTRA_TOOLBAR_ITEMS = "android.support.customtabs.extra.TOOLBAR_ITEMS";
    public static final String KEY_DESCRIPTION = "android.support.customtabs.customaction.DESCRIPTION";
    public static final String KEY_ICON = "android.support.customtabs.customaction.ICON";
    public static final String KEY_ID = "android.support.customtabs.customaction.ID";
    public static final String KEY_MENU_ITEM_TITLE = "android.support.customtabs.customaction.MENU_ITEM_TITLE";
    public static final String KEY_PENDING_INTENT = "android.support.customtabs.customaction.PENDING_INTENT";
    public static final int NO_TITLE = 0;
    public static final int SHARE_STATE_DEFAULT = 0;
    public static final int SHARE_STATE_OFF = 2;
    public static final int SHARE_STATE_ON = 1;
    public static final int SHOW_PAGE_TITLE = 1;
    public static final int TOOLBAR_ACTION_BUTTON_ID;
    public final Intent intent;
    public final Bundle startAnimationBundle;

    public m(Intent intent0, Bundle bundle0) {
        super();
        this.intent = intent0;
        this.startAnimationBundle = bundle0;
    }

    public static b getColorSchemeParams(Intent intent0, int v) {
        if(v < 0 || v > 2 || v == 0) {
            throw new IllegalArgumentException("Invalid colorScheme: " + v);
        }
        Bundle bundle0 = intent0.getExtras();
        if(bundle0 == null) {
            return b.a(null);
        }
        b b0 = b.a(bundle0);
        SparseArray sparseArray0 = bundle0.getSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS");
        if(sparseArray0 != null) {
            Bundle bundle1 = (Bundle)sparseArray0.get(v);
            if(bundle1 != null) {
                b b1 = b.a(bundle1);
                return new b((b1.toolbarColor == null ? b0.toolbarColor : b1.toolbarColor), (b1.secondaryToolbarColor == null ? b0.secondaryToolbarColor : b1.secondaryToolbarColor), (b1.navigationBarColor == null ? b0.navigationBarColor : b1.navigationBarColor), (b1.navigationBarDividerColor == null ? b0.navigationBarDividerColor : b1.navigationBarDividerColor));
            }
        }
        return b0;
    }

    public static int getMaxToolbarItems() {
        return 5;
    }

    public void launchUrl(Context context0, Uri uri0) {
        this.intent.setData(uri0);
        h.startActivity(context0, this.intent, this.startAnimationBundle);
    }

    public static Intent setAlwaysUseBrowserUI(Intent intent0) {
        if(intent0 == null) {
            intent0 = new Intent("android.intent.action.VIEW");
        }
        intent0.addFlags(0x10000000);
        intent0.putExtra("android.support.customtabs.extra.user_opt_out", true);
        return intent0;
    }

    public static boolean shouldAlwaysUseBrowserUI(Intent intent0) {
        return intent0.getBooleanExtra("android.support.customtabs.extra.user_opt_out", false) && (intent0.getFlags() & 0x10000000) != 0;
    }
}

