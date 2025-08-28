package P8;

import U8.m;
import android.content.Context;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.Comment;

public final class g extends d {
    public static final int $stable;

    public g() {
        super();
    }

    @Override  // P8.d
    public void doAction(Context context0, Comment comment0, m m0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(comment0, "comment");
        A.checkNotNullParameter(m0, "listener");
        new xd.m(context0, 0, 2, null).setTitle(Z0.comment_delete_title).setPositiveButton(Z0.comment_delete_confirm, new f(m0, comment0, 0)).setNegativeButton(Z0.cancel, new Ab.f(13)).show();
    }
}

