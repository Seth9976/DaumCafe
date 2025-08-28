package net.daum.android.cafe.activity.comment;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class x0 implements d {
    public final CommentsActivity a;

    public x0(CommentsActivity commentsActivity0) {
        super();
        this.a = commentsActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        CommentsActivity commentsActivity0 = this.a;
        if(!commentsActivity0.w) {
            commentsActivity0.w = true;
            ((k)(((c)commentsActivity0.generatedComponent()))).injectCommentsActivity(commentsActivity0);
        }
    }
}

