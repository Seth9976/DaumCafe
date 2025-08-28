package P8;

import U8.m;
import android.content.Context;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.util.H;

public final class e extends d {
    public static final int $stable;

    public e() {
        super();
    }

    @Override  // P8.d
    public void doAction(Context context0, Comment comment0, m m0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(comment0, "comment");
        A.checkNotNullParameter(m0, "listener");
        H.copy(context0, comment0.getContent(), Z0.comment_copy_message, Z0.comment_copy_message_empty);
    }
}

