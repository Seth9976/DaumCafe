package P8;

import U8.m;
import android.content.Context;
import net.daum.android.cafe.activity.comment.menu.CommentMenu;
import net.daum.android.cafe.model.Comment;

public abstract class d {
    public static final int $stable;
    public static final c Companion;

    static {
        d.Companion = new c(null);
    }

    public d() {
        super();
    }

    public abstract void doAction(Context arg1, Comment arg2, m arg3);

    public static final d newItem(CommentMenu commentMenu0) {
        return d.Companion.newItem(commentMenu0);
    }
}

