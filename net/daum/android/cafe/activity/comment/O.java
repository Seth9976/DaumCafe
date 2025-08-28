package net.daum.android.cafe.activity.comment;

import U7.a;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.Y0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.model.Comments;
import net.daum.android.cafe.model.article.CommentEntityMeta;
import net.daum.android.cafe.model.article.CommentEntityMetaType;
import net.daum.android.cafe.model.commentwrite.CommentInputData;

public final class o implements Runnable {
    public final int b;
    public final Object c;
    public final Object d;

    public o(int v, Object object0, Object object1) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        super();
    }

    @Override
    public final void run() {
        Object object0 = this.d;
        Object object1 = this.c;
        switch(this.b) {
            case 0: {
                CafeBaseFragment.runSafely$default(((CommentsFragment)object1), 0L, new CommentsFragment.showComments.1.1(((a)object0), null), 1, null);
                return;
            }
            case 1: {
                ((RecyclerView)object1).setItemAnimator(((Y0)object0));
                return;
            }
            default: {
                ((CommentsFragment)object1).o().create(new CommentInputData(CommentEntityMeta.fromComments(((Comments)object0), CommentEntityMetaType.WRITE)));
            }
        }
    }
}

