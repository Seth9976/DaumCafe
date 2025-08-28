package U8;

import android.webkit.WebView;
import net.daum.android.cafe.model.article.ArticleData;

public interface n {
    static void access$updateViewMode$jd(n n0, boolean z) {
        n0.super.updateViewMode(z);
    }

    void clearContentView(int arg1);

    WebView getWebView();

    void highlightComment(int arg1);

    void render(ArticleData arg1, boolean arg2, int arg3);

    void renderComments(ArticleData arg1, int arg2);

    void setData(ArticleData arg1);

    void updateInterestArticleState(String arg1);

    default void updateViewMode(boolean z) {
    }
}

