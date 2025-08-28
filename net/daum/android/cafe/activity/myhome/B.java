package net.daum.android.cafe.activity.myhome;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class b {
    public b(s s0) {
        super();
    }

    public final String getTAG() {
        return EditMyBoardActivity.v;
    }

    public final Intent newIntent(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return new Intent(context0, EditMyBoardActivity.class);
    }
}

