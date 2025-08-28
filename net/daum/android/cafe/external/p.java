package net.daum.android.cafe.external;

import android.net.Uri;
import kotlin.jvm.internal.A;

public final class p extends q {
    public static final int $stable;
    public static final p INSTANCE;

    static {
        Uri uri0 = Uri.parse("market://details?id=com.kakao.talk");
        A.checkNotNullExpressionValue(uri0, "parse(...)");
        p.INSTANCE = new p(uri0, null);  // 初始化器: Lnet/daum/android/cafe/external/q;-><init>(Landroid/net/Uri;Lkotlin/jvm/internal/s;)V
        p.$stable = 8;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof p;
    }

    @Override
    public int hashCode() {
        return 0x8D73BCEE;
    }

    @Override
    public String toString() {
        return "Store";
    }
}

