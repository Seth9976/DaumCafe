package net.daum.android.cafe.model.article;

public class ArticlePageInfo {
    private String boardType;
    private String categoryId;
    private String categoryType;
    private ArticleMeta currentArticleMeta;
    private boolean hasNextArticle;
    private boolean hasPrevArticle;
    private ArticleMeta nextArticleMeta;
    private ArticleMeta prevArticleMeta;

    public ArticlePageInfo(ArticleMeta articleMeta0) {
        super();
        this.setCurrentArticleMetaAndCategory(articleMeta0);
    }

    public int getCount() {
        boolean z = this.hasPrevArticle;
        if(z && this.hasNextArticle) {
            return 3;
        }
        return z || this.hasNextArticle ? 2 : 1;
    }

    public ArticleMeta getCurrentArticleMeta() {
        this.currentArticleMeta.setCurrentBoardType(this.boardType);
        return this.currentArticleMeta;
    }

    public boolean getHasNextArticle() {
        return this.hasNextArticle;
    }

    public boolean getHasPrevArticle() {
        return this.hasPrevArticle;
    }

    public int getStartPage() {
        return this.hasPrevArticle;
    }

    public void init() {
        this.prevArticleMeta = null;
        this.nextArticleMeta = null;
        this.hasPrevArticle = false;
        this.hasNextArticle = false;
    }

    // 去混淆评级： 低(20)
    private boolean isContentPage(int v) {
        return !this.hasPrevArticle || v != 1 ? !this.hasPrevArticle && v == 0 : true;
    }

    public boolean isNoContentPage(int v) {
        return !this.isContentPage(v);
    }

    public void setCurrentArticleMeta(ArticleMeta articleMeta0) {
        this.setNewCurrentArticleMeta(articleMeta0);
    }

    public void setCurrentArticleMetaAndCategory(ArticleMeta articleMeta0) {
        this.currentArticleMeta = articleMeta0;
        this.categoryType = articleMeta0.getCategoryType();
        this.categoryId = articleMeta0.getCategoryId();
        this.boardType = articleMeta0.getCurrentBoardType();
    }

    public void setNewCurrentArticleMeta(ArticleMeta articleMeta0) {
        if(articleMeta0 == null) {
            return;
        }
        this.currentArticleMeta = articleMeta0;
        articleMeta0.setTypeInfo(this.categoryType, this.categoryId);
    }

    public void setNextArticleMeta(ArticleMeta articleMeta0) {
        this.nextArticleMeta = articleMeta0;
        this.hasNextArticle = articleMeta0 != null;
    }

    public void setNextToCurrent() {
        this.setNewCurrentArticleMeta(this.nextArticleMeta);
    }

    public void setPrevArticleMeta(ArticleMeta articleMeta0) {
        this.prevArticleMeta = articleMeta0;
        this.hasPrevArticle = articleMeta0 != null;
    }

    public void setPrevToCurrent() {
        this.setNewCurrentArticleMeta(this.prevArticleMeta);
    }
}

