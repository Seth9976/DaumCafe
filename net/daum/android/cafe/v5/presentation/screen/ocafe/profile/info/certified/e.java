package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class e {
    public e(s s0) {
        super();
    }

    public final Intent newIntent(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return new Intent(context0, OcafeProfileCertifiedActivity.class);
    }
}

