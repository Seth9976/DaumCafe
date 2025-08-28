package Jd;

import Ib.u3;
import android.view.LayoutInflater;
import android.view.View;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;
import net.daum.android.cafe.v5.presentation.screen.otable.post.q;

public final class k {
    public k(s s0) {
        super();
    }

    public final m create(View view0, OtablePostComment otablePostComment0, q q0, l l0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(otablePostComment0, "postComment");
        A.checkNotNullParameter(q0, "authParam");
        A.checkNotNullParameter(l0, "listener");
        u3 u30 = u3.inflate(LayoutInflater.from(view0.getContext()));
        boolean z = q0.isTableCreator() && !q0.isMyComment();
        switch(j.$EnumSwitchMapping$0[q0.getCommentWriterSuspended().ordinal()]) {
            case 1: {
                ViewKt.setVisibleOrGone(u30.unsuspendProfileButton, z);
                ViewKt.setGone(u30.suspendProfileButton);
                break;
            }
            case 2: {
                ViewKt.setVisibleOrGone(u30.suspendProfileButton, z);
                ViewKt.setGone(u30.unsuspendProfileButton);
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        ViewKt.setVisibleOrGone(u30.reportButton, !q0.isMyComment());
        ViewKt.setVisibleOrGone(u30.blockButton, ((boolean)(true ^ q0.isMyComment())));
        ViewKt.setVisibleOrGone(u30.editButton, q0.isMyComment());
        ViewKt.setVisibleOrGone(u30.deleteButton, q0.isMyComment());
        A.checkNotNullExpressionValue(u30, "apply(...)");
        return new m(u30, view0, otablePostComment0, l0, null);
    }
}

