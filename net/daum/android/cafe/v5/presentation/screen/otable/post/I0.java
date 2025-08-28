package net.daum.android.cafe.v5.presentation.screen.otable.post;

import java.util.List;
import net.daum.android.cafe.external.tiara.m;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;

public interface i0 {
    void downloadAttach(String arg1);

    void openAdBanner(String arg1);

    void openAddShot();

    void openArticleImage(List arg1, int arg2);

    void openComment(String arg1);

    void openCommentImage(OtablePostComment arg1, int arg2);

    void openCommentList(String arg1);

    void openPost(String arg1, String arg2, OpenPostItemType arg3);

    void openProfile(String arg1);

    void openSearchByShot(String arg1);

    void recommendComment(String arg1, boolean arg2);

    void recommendPost(String arg1, boolean arg2);

    void refreshComments();

    void requireAuth();

    void requireRealName();

    void showCommentMenu(OtablePostComment arg1);

    void showReplyComment(String arg1);

    void trackTiara(m arg1);

    void unRecommendPost(String arg1, boolean arg2);

    void unblock(String arg1);

    void writeComment();
}

