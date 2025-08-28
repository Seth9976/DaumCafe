package U8;

import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.block.Block;

public interface l {
    void blockMemberFromArticleSuccess(String arg1, Block arg2);

    void hideCommentWriterBeforeNaviAction();

    boolean isBookmarked();

    void onDeleteArticleSuccess(String arg1);

    void onSpamProcessSuccessed(Article arg1);

    void refreshMovedArticle(Article arg1, Article arg2);

    void setBookmarkArticleStatus(boolean arg1);

    void setBookmarkExistAfterAddBookmark(int arg1, boolean arg2);

    void showCommentList();

    void showCommentWriteView();

    void showPopupMenu();

    void updateViewMode();
}

