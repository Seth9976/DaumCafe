package net.daum.android.cafe.activity.articleview.article.common;

import java.util.HashMap;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.article.ArticleData;
import net.daum.android.cafe.model.bookmark.BookmarkExistResult;
import net.daum.android.cafe.model.interest.InterestArticleResult;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public interface a {
    void dismissDialog();

    void editCommentWriteForm(Comment arg1);

    void enableBookmarkButton(boolean arg1);

    void hideErrorLayout();

    void hideNavigationBarIfNoInformation();

    void hideTabBar();

    void highlightComment(int arg1);

    void openCommentWriteForm();

    void render(ArticleData arg1, boolean arg2, int arg3);

    void renderComments(ArticleData arg1, int arg2);

    void replyCommentWriteForm(Comment arg1);

    void requestGoCafeHome(boolean arg1);

    void resetWhenPageChange();

    void sendTiaraWhenLoadedArticle(Board arg1, Article arg2);

    void setBookmarkState(BookmarkExistResult arg1);

    void setResult(HashMap arg1);

    void showCommentsView();

    void showDialog();

    void showErrorDialog(int arg1);

    void showErrorLayout(ErrorLayoutType arg1, Board arg2);

    void showErrorToast(Exception arg1);

    void showTabBar();

    void showToast(int arg1);

    void switchInterestArticle(InterestArticleResult arg1);

    void switchInterestArticleFail(Exception arg1);

    void updateInterestArticleIcon(InterestArticleResult arg1);

    void updatePageInfoWhenLoadedArticle(Article arg1);
}

