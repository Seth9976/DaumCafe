package net.daum.android.cafe.util;

import android.content.Context;
import n4.a;

public final class b {
    public static a a;

    public b() {
        super();
    }

    public static a getGoogleAdid() {
        return b.a;
    }

    public static String getId() {
        return b.isReady() ? b.a.getId() : "";
    }

    public static boolean getLimitAdTrackingEnabled() {
        return b.isReady() ? b.a.isLimitAdTrackingEnabled() : false;
    }

    public static void init(Context context0, Runnable runnable0) {
        new Thread(new net.daum.android.cafe.util.a(context0, runnable0)).start();
    }

    public static boolean isReady() {
        return b.a != null;
    }

    public static void setGoogleAdid(a a0) {
        b.a = a0;
    }
}

