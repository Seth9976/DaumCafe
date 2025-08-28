package net.daum.android.cafe.download;

import android.content.ContentResolver;
import net.daum.android.cafe.MainApplication;

public final class l {
    public static final int $stable;
    public static final k Companion;
    public static final ContentResolver a;

    static {
        l.Companion = new k(null);
        l.a = MainApplication.Companion.getInstance().getContentResolver();
    }

    public l() {
        super();
    }

    public static final ContentResolver access$getContentResolver$cp() {
        return l.a;
    }
}

