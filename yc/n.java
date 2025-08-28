package yc;

import android.content.Context;
import android.net.Uri;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.homemain.HomeMainActivity;
import net.daum.android.cafe.activity.homemain.m;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public final class n extends B {
    public static final int $stable = 8;

    public n(Uri uri0) {
        A.checkNotNullParameter(uri0, "uri");
        super(uri0);
    }

    @Override  // yc.B
    public MainTab getStartTab() {
        return MainTab.MY_NOTICE;
    }

    @Override  // yc.B
    public void startActivityByScheme(Context context0) {
        A.checkNotNullParameter(context0, "context");
        context0.startActivity(m.newIntentForUserSelectedTab$default(HomeMainActivity.Companion, context0, MainTab.MY_NOTICE, null, null, 12, null));
    }
}

