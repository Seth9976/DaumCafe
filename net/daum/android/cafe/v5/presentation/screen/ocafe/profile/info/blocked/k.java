package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.BlockedUserModel;
import net.daum.android.cafe.v5.presentation.base.a;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;
import net.daum.android.cafe.v5.presentation.model.ProfileType;

public final class k implements a {
    public k(s s0) {
        super();
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.a
    public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
        return this.from(((BlockedUserModel)a0));
    }

    public l from(BlockedUserModel blockedUserModel0) {
        A.checkNotNullParameter(blockedUserModel0, "model");
        return new l(blockedUserModel0.getProfileId(), blockedUserModel0.getNickname(), new OcafeImage(blockedUserModel0.getImageUrl()), ProfileType.Companion.from(blockedUserModel0.getType()));
    }
}

