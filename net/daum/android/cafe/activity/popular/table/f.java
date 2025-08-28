package net.daum.android.cafe.activity.popular.table;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class f {
    public f(s s0) {
        super();
    }

    public final Intent newIntent(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return new Intent(context0, PopularTableActivity.class);
    }
}

