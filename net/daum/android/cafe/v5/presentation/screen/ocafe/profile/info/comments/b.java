package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.CommentStatusModel;
import net.daum.android.cafe.v5.presentation.base.a;

public final class b implements a {
    public b(s s0) {
        super();
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.a
    public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
        return this.from(((CommentStatusModel)a0));
    }

    public CommentStatus from(CommentStatusModel commentStatusModel0) {
        A.checkNotNullParameter(commentStatusModel0, "model");
        switch(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.a.$EnumSwitchMapping$0[commentStatusModel0.ordinal()]) {
            case 1: {
                return CommentStatus.NORMAL;
            }
            case 2: {
                return CommentStatus.TEMPORARY_RESTRICTED;
            }
            case 3: {
                return CommentStatus.ADMIN_DELETED;
            }
            case 4: {
                return CommentStatus.DELETED;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

