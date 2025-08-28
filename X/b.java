package x;

import android.os.Bundle;

public final class b {
    public final Integer navigationBarColor;
    public final Integer navigationBarDividerColor;
    public final Integer secondaryToolbarColor;
    public final Integer toolbarColor;

    public b(Integer integer0, Integer integer1, Integer integer2, Integer integer3) {
        super();
        this.toolbarColor = integer0;
        this.secondaryToolbarColor = integer1;
        this.navigationBarColor = integer2;
        this.navigationBarDividerColor = integer3;
    }

    public static b a(Bundle bundle0) {
        if(bundle0 == null) {
            bundle0 = new Bundle(0);
        }
        return new b(((Integer)bundle0.get("android.support.customtabs.extra.TOOLBAR_COLOR")), ((Integer)bundle0.get("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR")), ((Integer)bundle0.get("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR")), ((Integer)bundle0.get("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR")));
    }

    public final Bundle b() {
        Bundle bundle0 = new Bundle();
        Integer integer0 = this.toolbarColor;
        if(integer0 != null) {
            bundle0.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", ((int)integer0));
        }
        Integer integer1 = this.secondaryToolbarColor;
        if(integer1 != null) {
            bundle0.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", ((int)integer1));
        }
        Integer integer2 = this.navigationBarColor;
        if(integer2 != null) {
            bundle0.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", ((int)integer2));
        }
        Integer integer3 = this.navigationBarDividerColor;
        if(integer3 != null) {
            bundle0.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", ((int)integer3));
        }
        return bundle0;
    }
}

