package net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;

public final class o extends m {
    public static final int $stable;
    public final String f;

    public o(String s, boolean z) {
        A.checkNotNullParameter(s, "profileId");
        super(s, Z0.OtableCommentsActivity_blind_reason_by_blocked_user, Z0.OtableCommentsActivity_blind_delete, z);
        this.f = s;
    }

    public final String getProfileId() {
        return this.f;
    }
}

