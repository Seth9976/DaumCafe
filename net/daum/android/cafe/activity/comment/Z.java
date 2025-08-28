package net.daum.android.cafe.activity.comment;

import Q9.a;
import androidx.fragment.app.O;
import com.kakao.emoticon.model.EmoticonViewParam;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Comment;

public final class z implements a {
    public final CommentsFragment a;

    public z(CommentsFragment commentsFragment0) {
        super();
        this.a = commentsFragment0;
    }

    @Override  // Q9.a
    public void foldKeyboard() {
        CommentsFragment.access$foldKeyboard(this.a);
    }

    @Override  // Q9.a
    public void onClickAttachImage(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        this.a.n().openCommentImageViewer(comment0);
    }

    @Override  // Q9.a
    public void onClickAttachMovie(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        this.a.n().openAttachMovie(comment0);
    }

    @Override  // Q9.a
    public void onClickMenu(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        this.a.n().showMenu(comment0);
    }

    @Override  // Q9.a
    public void onClickProfile(Comment comment0) {
        A.checkNotNullParameter(comment0, "comment");
        this.a.n().openProfile(comment0);
    }

    @Override  // Q9.a
    public void showEmoticonInfo(EmoticonViewParam emoticonViewParam0) {
        A.checkNotNullParameter(emoticonViewParam0, "parameter");
        O o0 = this.a.requireActivity();
        A.checkNotNullExpressionValue(o0, "requireActivity(...)");
        V9.a.INSTANCE.showEmoticonInfoDialog(o0, emoticonViewParam0);
    }
}

