package net.daum.android.cafe.activity.comment;

import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.model.Comment;

public final class d implements Runnable {
    public final int b;
    public final CommentsFragment c;
    public final Comment d;

    public d(CommentsFragment commentsFragment0, Comment comment0, int v) {
        this.b = v;
        this.c = commentsFragment0;
        this.d = comment0;
        super();
    }

    @Override
    public final void run() {
        Comment comment0 = this.d;
        if(this.b != 0) {
            this.c.n().submitBlock(comment0);
            CafeBaseFragment.clickCode$default(this.c, Layer.block_btn, null, null, null, 14, null);
            return;
        }
        this.c.n().submitUnblock(comment0);
        CafeBaseFragment.clickCode$default(this.c, Layer.unblock_btn, null, null, null, 14, null);
    }
}

