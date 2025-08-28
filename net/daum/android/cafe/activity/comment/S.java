package net.daum.android.cafe.activity.comment;

import U7.p;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.comment.adapter.CommentsAdapter.ItemType;

public final class s implements p {
    public final CommentsFragment b;

    public s(CommentsFragment commentsFragment0) {
        super();
        this.b = commentsFragment0;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        A.checkNotNullParameter(((z1)object1), "viewHolder");
        int v = this.b.x.findRelativeAdapterPositionIn(this.b.u, ((z1)object1), ((int)(((Integer)object0))));
        return v < 0 || !this.b.getCommentsDividerHelper().checkDrawLineDivider(this.b.u, v, CommentsAdapter.ItemType.READ_UP_TO_HERE.ordinal()) ? false : true;
    }
}

