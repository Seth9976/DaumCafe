package net.daum.android.cafe.activity.cafe.search;

import net.daum.android.cafe.model.Article;

public interface f {
    void checkHeaderViewExpandForce();

    void closeSearchFragment();

    void displayErrorLayout(boolean arg1);

    void displayStateSearchResult(boolean arg1);

    void expandHeaderView();

    void requestGoArticle(Article arg1);

    void requestGoComment(Article arg1);

    void requestGoCommentFromArticle(Article arg1);

    void requestGoKeywordNotice();

    void requestResultViewInnerSearch();

    void requestSearch(String arg1);

    void selectSearchQuery(String arg1);

    void showDetailedSearchTooltip();

    void updateResultViewBottomPadding();
}

