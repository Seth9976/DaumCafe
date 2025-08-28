package net.daum.android.cafe.activity.comment;

import Ib.Z;
import android.content.Context;
import java.util.function.Consumer;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.comment.menu.CommentMenu;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.util.H;
import sc.c;

public final class q implements Consumer {
    public final CommentsFragment b;
    public final Comment c;

    public q(CommentsFragment commentsFragment0, Comment comment0) {
        super();
        this.b = commentsFragment0;
        this.c = comment0;
    }

    @Override
    public final void accept(Object object0) {
        A.checkNotNullParameter(((CommentMenu)object0), "menu");
        CommentsFragment commentsFragment0 = this.b;
        commentsFragment0.getClass();
        Comment comment0 = this.c;
        switch(x.$EnumSwitchMapping$2[((CommentMenu)object0).ordinal()]) {
            case 1: {
                commentsFragment0.s(false);
                commentsFragment0.n().openReplyForm(comment0);
                return;
            }
            case 2: {
                String s = comment0.getContent();
                Z z0 = commentsFragment0.s;
                if(z0 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                    z0 = null;
                }
                Context context0 = z0.getRoot().getContext();
                A.checkNotNullExpressionValue(context0, "getContext(...)");
                H.copy(context0, s, Z0.comment_copy_message, Z0.comment_copy_message_empty);
                return;
            }
            case 3: {
                commentsFragment0.s(false);
                commentsFragment0.n().openEditForm(comment0);
                return;
            }
            case 4: {
                commentsFragment0.n().spam(comment0);
                return;
            }
            case 5: {
                commentsFragment0.n().delete(comment0);
                return;
            }
            case 6: {
                commentsFragment0.n().openProfile(comment0);
                return;
            }
            case 7: {
                Context context1 = commentsFragment0.requireContext();
                A.checkNotNullExpressionValue(context1, "requireContext(...)");
                c.showBlockDialog(context1, new d(commentsFragment0, comment0, 1));
                return;
            }
            case 8: {
                commentsFragment0.n().openSpamReport(comment0);
                return;
            }
            case 9: {
                commentsFragment0.n().openTipOff(comment0);
                return;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

