package net.daum.android.cafe.v5.presentation.screen.ocafe.create;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.presentation.model.OtableCreationLimitPolicy;

public final class h {
    public h(s s0) {
        super();
    }

    public final Intent newIntent(Context context0, OtableCreationLimitPolicy otableCreationLimitPolicy0, boolean z) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(otableCreationLimitPolicy0, "otableCreationLimitPolicy");
        Intent intent0 = new Intent(context0, OcafeCreateOtableActivity.class);
        intent0.putExtra("OTABLE_CREATION_LIMIT_POLICY", otableCreationLimitPolicy0);
        intent0.putExtra("OTABLE_TYPE_PUBLIC_FIXED", z);
        return intent0;
    }

    public static Intent newIntent$default(h h0, Context context0, OtableCreationLimitPolicy otableCreationLimitPolicy0, boolean z, int v, Object object0) {
        if((v & 4) != 0) {
            z = false;
        }
        return h0.newIntent(context0, otableCreationLimitPolicy0, z);
    }
}

