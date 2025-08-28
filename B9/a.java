package b9;

import net.daum.android.cafe.model.Article;

public interface a {
    void getBoardList();

    void initMoreListListener();

    void loadManagementArticles();

    void loadMoreManagementArticles();

    void moveArticle(String arg1);

    void setMoveArticle(Article arg1);
}

