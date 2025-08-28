package net.daum.android.cafe.activity.homemain;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.util.setting.MyCafeTab;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public final class m {
    public m(s s0) {
        super();
    }

    public final n intent(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return new n(context0);
    }

    public final Intent newIntentForScheme(Context context0, Uri uri0) {
        A.checkNotNullParameter(context0, "context");
        Intent intent0 = this.intent(context0).get();
        intent0.putExtra("START_TYPE", new HomeMainStartType.Scheme(uri0));
        intent0.setFlags(0x34008000);
        return intent0;
    }

    public final Intent newIntentForShortcut(Context context0, String s, int v) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "grpCode");
        Intent intent0 = this.intent(context0).get();
        intent0.putExtra("START_TYPE", new HomeMainStartType.Shortcut(s));
        intent0.setFlags(v);
        return intent0;
    }

    public final Intent newIntentForUserSelectedTab(Context context0, MainTab mainTab0, MyCafeTab myCafeTab0, Uri uri0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(mainTab0, "mainTab");
        Intent intent0 = this.intent(context0).get();
        intent0.putExtra("START_TYPE", new HomeMainStartType.UserSelectedTab(mainTab0, myCafeTab0, uri0));
        return intent0;
    }

    public static Intent newIntentForUserSelectedTab$default(m m0, Context context0, MainTab mainTab0, MyCafeTab myCafeTab0, Uri uri0, int v, Object object0) {
        if((v & 4) != 0) {
            myCafeTab0 = null;
        }
        if((v & 8) != 0) {
            uri0 = null;
        }
        return m0.newIntentForUserSelectedTab(context0, mainTab0, myCafeTab0, uri0);
    }
}

