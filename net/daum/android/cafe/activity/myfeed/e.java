package net.daum.android.cafe.activity.myfeed;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.util.setting.MyFeedTab;

public final class e {
    public e(s s0) {
        super();
    }

    public final Intent newIntent(Context context0, MyFeedTab myFeedTab0) {
        A.checkNotNullParameter(context0, "context");
        Intent intent0 = new Intent(context0, MyFeedActivity.class);
        intent0.putExtra("MY_FEED_START_TAB", (myFeedTab0 == null ? null : myFeedTab0.ordinal()));
        intent0.setFlags(0x4000000);
        return intent0;
    }

    public static Intent newIntent$default(e e0, Context context0, MyFeedTab myFeedTab0, int v, Object object0) {
        if((v & 2) != 0) {
            myFeedTab0 = null;
        }
        return e0.newIntent(context0, myFeedTab0);
    }

    public final Intent newIntentForMainTab(Context context0, MyFeedTab myFeedTab0) {
        A.checkNotNullParameter(context0, "context");
        Intent intent0 = this.newIntent(context0, myFeedTab0);
        intent0.addFlags(0x20000000);
        return intent0;
    }

    public static Intent newIntentForMainTab$default(e e0, Context context0, MyFeedTab myFeedTab0, int v, Object object0) {
        if((v & 2) != 0) {
            myFeedTab0 = null;
        }
        return e0.newIntentForMainTab(context0, myFeedTab0);
    }
}

