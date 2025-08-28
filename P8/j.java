package P8;

import U8.m;
import android.content.Context;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Comment;

public final class j extends d {
    public static final int $stable;

    public j() {
        super();
    }

    @Override  // P8.d
    public void doAction(Context context0, Comment comment0, m m0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(comment0, "comment");
        A.checkNotNullParameter(m0, "listener");
        m0.clickCommentReplyForm(comment0);
    }
}

