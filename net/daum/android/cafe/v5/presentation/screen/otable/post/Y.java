package net.daum.android.cafe.v5.presentation.screen.otable.post;

import U7.a;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentWriterViewDelegator;

public final class y implements a {
    public final int b;
    public final OtablePostComment c;
    public final OtablePostFragment d;

    public y(OtablePostComment otablePostComment0, OtablePostFragment otablePostFragment0) {
        this.b = 1;
        super();
        this.c = otablePostComment0;
        this.d = otablePostFragment0;
    }

    public y(OtablePostFragment otablePostFragment0, OtablePostComment otablePostComment0) {
        this.b = 0;
        super();
        this.d = otablePostFragment0;
        this.c = otablePostComment0;
    }

    @Override  // U7.a
    public final Object invoke() {
        OtablePostFragment otablePostFragment0 = this.d;
        OtablePostComment otablePostComment0 = this.c;
        if(this.b != 0) {
            if(otablePostComment0 == null) {
                ((OtableCommentWriterViewDelegator)otablePostFragment0.w.getValue()).showCommentWriteView();
                return L.INSTANCE;
            }
            OtableCommentWriterViewDelegator.showCommentReplyView$default(((OtableCommentWriterViewDelegator)otablePostFragment0.w.getValue()), otablePostComment0, null, 2, null);
            return L.INSTANCE;
        }
        otablePostFragment0.o().checkCommentInputClosedAndAlert(new y(otablePostComment0, otablePostFragment0));
        return L.INSTANCE;
    }
}

