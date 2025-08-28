package P8;

import android.content.Context;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.Comment;

public final class m extends d {
    public static final int $stable;

    public m() {
        super();
    }

    @Override  // P8.d
    public void doAction(Context context0, Comment comment0, U8.m m0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(comment0, "comment");
        A.checkNotNullParameter(m0, "listener");
        new xd.m(context0, 0, 2, null).setTitle(Z0.comment_spam_dialog_title).setMessage(Z0.comment_spam_dialog_desc).setPositiveButton(Z0.AlertDialog_select_button_spam, new f(m0, comment0, 1)).setNegativeButton(Z0.cancel, new Ab.f(14)).show();
    }
}

