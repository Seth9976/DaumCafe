package net.daum.android.cafe.util;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.List;

public abstract class u {
    public static Intent getPackageMarketDetailIntent(Context context0, String s) {
        Intent intent0 = new Intent("android.intent.action.VIEW", Uri.parse(("market://details?id=" + s)));
        intent0.addFlags(0x80000);
        return u.isIntentAvailable(context0, intent0) ? intent0 : new Intent("android.intent.action.VIEW", Uri.parse(("https://play.google.com/store/apps/details?id=" + s))).addFlags(0x80000);
    }

    public static boolean isIntentAvailable(Context context0, Intent intent0) {
        List list0 = context0.getPackageManager().queryIntentActivities(intent0, 0x10000);
        return list0 == null ? false : !list0.isEmpty();
    }
}

