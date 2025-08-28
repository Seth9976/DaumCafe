package net.daum.android.cafe.v5.presentation.screen.ocafe.profile;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.model.ProfileType;

public final class e {
    public e(s s0) {
        super();
    }

    public final Intent newIntentForCreate(Context context0, ProfileType profileType0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(profileType0, "profileType");
        Intent intent0 = new Intent(context0, OcafeProfileCreateOrEditActivity.class);
        intent0.putExtra("EXTRA_TYPE", Type.Create);
        intent0.putExtra("EXTRA_PROFILE_TYPE", profileType0);
        return intent0;
    }

    public final Intent newIntentForEdit(Context context0, OcafeProfile ocafeProfile0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(ocafeProfile0, "profile");
        Intent intent0 = new Intent(context0, OcafeProfileCreateOrEditActivity.class);
        intent0.putExtra("EXTRA_TYPE", Type.Edit);
        intent0.putExtra("EXTRA_PROFILE", ocafeProfile0);
        return intent0;
    }
}

