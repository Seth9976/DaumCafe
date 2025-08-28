package net.daum.android.cafe.model.interest;

import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.model.RequestResult;

public class InterestArticleListResult extends RequestResult {
    private static final int DEFAULT_INTEREST_ARTICLE_COUNT = -1;
    private static final int DEFAULT_INTEREST_ARTICLE_LOAD_COUNT = 20;
    private List articleList;
    private int cafeArticleCount;
    private int totalArticleCount;

    public InterestArticleListResult() {
        super();
        this.totalArticleCount = -1;
        this.cafeArticleCount = -1;
    }

    public List getArticleList() {
        if(this.articleList == null) {
            this.articleList = new ArrayList(0);
        }
        return this.articleList;
    }

    public int getCafeArticleCount() {
        return this.cafeArticleCount;
    }

    public int getTotalArticleCount() {
        return this.totalArticleCount;
    }

    public boolean hasMore() {
        return this.getArticleList().size() >= 20;
    }

    public boolean isEmpty() {
        return this.getArticleList().isEmpty();
    }

    public boolean isValidCafeArticleCount() {
        return this.cafeArticleCount != -1;
    }

    public boolean isValidTotalArticleCount() {
        return this.totalArticleCount != -1;
    }
}

