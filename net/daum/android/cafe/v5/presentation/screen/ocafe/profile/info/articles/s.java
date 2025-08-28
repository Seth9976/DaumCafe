package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.model.PostStatusModel;
import net.daum.android.cafe.v5.presentation.base.a;

public final class s implements a {
    public s(kotlin.jvm.internal.s s0) {
        super();
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.a
    public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
        return this.from(((PostStatusModel)a0));
    }

    public PostStatus from(PostStatusModel postStatusModel0) {
        A.checkNotNullParameter(postStatusModel0, "model");
        switch(r.$EnumSwitchMapping$0[postStatusModel0.ordinal()]) {
            case 1: {
                return PostStatus.NORMAL;
            }
            case 2: {
                return PostStatus.TEMPORARY_RESTRICTED;
            }
            case 3: {
                return PostStatus.ADMIN_DELETED;
            }
            case 4: {
                return PostStatus.DELETED;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

