package net.daum.android.cafe.activity.comment;

import Dd.a;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.c;
import java.io.Serializable;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.model.Comments;
import net.daum.android.cafe.model.commentwrite.CommentInputData;
import net.daum.android.cafe.widget.cafelayout.navigationbar.g;

public final class j implements a, c, g {
    public final int b;
    public final CommentsFragment c;

    public j(CommentsFragment commentsFragment0, int v) {
        this.b = v;
        this.c = commentsFragment0;
        super();
    }

    @Override  // androidx.activity.result.c
    public void onActivityResult(Object object0) {
        CommentsFragment commentsFragment0 = this.c;
        if(this.b != 1) {
            A.checkNotNullParameter(((ActivityResult)object0), "it");
            commentsFragment0.n().refreshAll();
            return;
        }
        Comments comments0 = null;
        A.checkNotNullParameter(((ActivityResult)object0), "it");
        Intent intent0 = ((ActivityResult)object0).getData();
        commentsFragment0.getClass();
        if(((ActivityResult)object0).getResultCode() == -1) {
            Bundle bundle0 = intent0 == null ? null : intent0.getExtras();
            Integer integer0 = bundle0 == null ? null : bundle0.getInt("TARGET_ID");
            Serializable serializable0 = bundle0 == null ? null : bundle0.getSerializable("COMMENTS");
            if(serializable0 instanceof Comments) {
                comments0 = (Comments)serializable0;
            }
            if(integer0 != null && comments0 != null) {
                commentsFragment0.n().toTargetIdWithComments(((int)integer0), comments0);
            }
        }
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.g
    public void onClickTitle(View view0) {
        A.checkNotNullParameter(view0, "it");
        this.c.n().toggleInterested();
        CafeBaseFragment.clickCode$default(this.c, Layer.comment_noti_btn, null, null, null, 14, null);
    }

    @Override  // Dd.a
    public void success(int v, CommentInputData commentInputData0, boolean z) {
        A.checkNotNullParameter(commentInputData0, "inputData");
        this.c.n().refreshAfterWriteSuccess(v, commentInputData0, z);
        this.c.p();
    }
}

