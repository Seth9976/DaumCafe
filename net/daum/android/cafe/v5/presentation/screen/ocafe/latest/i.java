package net.daum.android.cafe.v5.presentation.screen.ocafe.latest;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class i {
    public i(s s0) {
        super();
    }

    public final Intent newIntent(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return new Intent(context0, OcafeLatestPostActivity.class);
    }
}

