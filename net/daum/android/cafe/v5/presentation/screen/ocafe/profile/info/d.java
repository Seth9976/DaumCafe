package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.OcafeProfileLookupModel;

public final class d {
    public d(s s0) {
        super();
    }

    public final Intent newIntent(Context context0, String s, Long long0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "profileId");
        Intent intent0 = new Intent(context0, OcafeProfileActivity.class);
        intent0.putExtra("PROFILE_LOOKUP", new OcafeProfileLookupModel(s, long0));
        return intent0;
    }

    public static Intent newIntent$default(d d0, Context context0, String s, Long long0, int v, Object object0) {
        if((v & 4) != 0) {
            long0 = null;
        }
        return d0.newIntent(context0, s, long0);
    }
}

