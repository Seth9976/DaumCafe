package net.daum.android.cafe.v5.presentation.screen.ocafe.explore;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class e {
    public e(s s0) {
        super();
    }

    public final Intent newIntent(Context context0, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        Intent intent0 = new Intent(context0, OcafeTableExploreActivity.class);
        intent0.putExtra("category_id", integer0);
        return intent0;
    }

    public static Intent newIntent$default(e e0, Context context0, Integer integer0, int v, Object object0) {
        if((v & 2) != 0) {
            integer0 = null;
        }
        return e0.newIntent(context0, integer0);
    }
}

