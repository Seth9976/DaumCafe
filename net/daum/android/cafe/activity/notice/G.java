package net.daum.android.cafe.activity.notice;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class g {
    public g(s s0) {
        super();
    }

    public final Intent newIntent(Context context0, MyNoticeTab myNoticeTab0) {
        A.checkNotNullParameter(context0, "context");
        Intent intent0 = new Intent(context0, MyNoticeActivity.class);
        intent0.putExtra("NOTICE_TAB", myNoticeTab0);
        intent0.setFlags(0x4000000);
        return intent0;
    }

    public static Intent newIntent$default(g g0, Context context0, MyNoticeTab myNoticeTab0, int v, Object object0) {
        if((v & 2) != 0) {
            myNoticeTab0 = null;
        }
        return g0.newIntent(context0, myNoticeTab0);
    }

    public final Intent newIntentForMainTab(Context context0, MyNoticeTab myNoticeTab0) {
        A.checkNotNullParameter(context0, "context");
        Intent intent0 = this.newIntent(context0, myNoticeTab0);
        intent0.addFlags(0x20000000);
        return intent0;
    }

    public static Intent newIntentForMainTab$default(g g0, Context context0, MyNoticeTab myNoticeTab0, int v, Object object0) {
        if((v & 2) != 0) {
            myNoticeTab0 = null;
        }
        return g0.newIntentForMainTab(context0, myNoticeTab0);
    }
}

