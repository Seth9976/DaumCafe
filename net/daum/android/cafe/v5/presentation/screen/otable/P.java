package net.daum.android.cafe.v5.presentation.screen.otable;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.presentation.model.LatestPost;
import net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewType;

public final class p {
    public p(s s0) {
        super();
    }

    public final Intent newIntentForComments(Context context0, long v, String s, String s1) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "postId");
        Intent intent0 = new Intent(context0, OtableActivity.class);
        intent0.putExtra("fragment_type", new OtableFragmentType.Comments(v, s, s1));
        return intent0;
    }

    public static Intent newIntentForComments$default(p p0, Context context0, long v, String s, String s1, int v1, Object object0) {
        if((v1 & 8) != 0) {
            s1 = null;
        }
        return p0.newIntentForComments(context0, v, s, s1);
    }

    public final Intent newIntentForHome(Context context0, long v) {
        A.checkNotNullParameter(context0, "context");
        Intent intent0 = new Intent(context0, OtableActivity.class);
        intent0.putExtra("fragment_type", new OtableFragmentType.Home(v));
        return intent0;
    }

    public final Intent newIntentForPost(Context context0, long v, String s, OtablePostViewType otablePostViewType0, String s1) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(otablePostViewType0, "viewType");
        A.checkNotNullParameter(s1, "searchCtx");
        Intent intent0 = new Intent(context0, OtableActivity.class);
        intent0.putExtra("fragment_type", new OtableFragmentType.Post(v, s, otablePostViewType0, s1));
        return intent0;
    }

    public static Intent newIntentForPost$default(p p0, Context context0, long v, String s, OtablePostViewType otablePostViewType0, String s1, int v1, Object object0) {
        if((v1 & 8) != 0) {
            otablePostViewType0 = OtablePostViewType.NORMAL;
        }
        if((v1 & 16) != 0) {
            s1 = "";
        }
        return p0.newIntentForPost(context0, v, s, otablePostViewType0, s1);
    }

    public final boolean startActivityByLatestPost(Context context0, LatestPost latestPost0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(latestPost0, "post");
        if(latestPost0.getCommentCount() > 0) {
            context0.startActivity(p.newIntentForComments$default(this, context0, latestPost0.getTableId(), latestPost0.getPostId(), null, 8, null));
            return true;
        }
        context0.startActivity(p.newIntentForPost$default(this, context0, latestPost0.getTableId(), latestPost0.getPostId(), null, null, 24, null));
        return false;
    }
}

