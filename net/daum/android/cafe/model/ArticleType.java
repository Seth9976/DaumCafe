package net.daum.android.cafe.model;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ArticleType extends Enum {
    private static final ArticleType[] $VALUES;
    public static final enum ArticleType FAV_ARTCLE;
    public static final enum ArticleType INTEREST_FEED;
    public static final enum ArticleType INTEREST_FEED_MEMO;
    public static final enum ArticleType MEMO;
    public static final enum ArticleType NORMAL;
    public static final enum ArticleType NORMAL_FROM_SCRAP;
    public static final enum ArticleType SCHEME;
    public static final enum ArticleType SEARCH_ARTICLE;

    private static ArticleType[] $values() [...] // Inlined contents

    static {
        ArticleType.FAV_ARTCLE = new ArticleType("FAV_ARTCLE", 0);
        ArticleType.NORMAL = new ArticleType("NORMAL", 1);
        ArticleType.SCHEME = new ArticleType("SCHEME", 2);
        ArticleType.MEMO = new ArticleType("MEMO", 3);
        ArticleType.SEARCH_ARTICLE = new ArticleType("SEARCH_ARTICLE", 4);
        ArticleType.INTEREST_FEED = new ArticleType("INTEREST_FEED", 5);
        ArticleType.INTEREST_FEED_MEMO = new ArticleType("INTEREST_FEED_MEMO", 6);
        ArticleType.NORMAL_FROM_SCRAP = new ArticleType("NORMAL_FROM_SCRAP", 7);
        ArticleType.$VALUES = new ArticleType[]{ArticleType.FAV_ARTCLE, ArticleType.NORMAL, ArticleType.SCHEME, ArticleType.MEMO, ArticleType.SEARCH_ARTICLE, ArticleType.INTEREST_FEED, ArticleType.INTEREST_FEED_MEMO, ArticleType.NORMAL_FROM_SCRAP};
    }

    private ArticleType(String s, int v) {
        super(s, v);
    }

    public boolean isExternalArticle() {
        return this == ArticleType.FAV_ARTCLE || this == ArticleType.SEARCH_ARTICLE;
    }

    public boolean isFavArticle() {
        return this == ArticleType.FAV_ARTCLE;
    }

    // 去混淆评级： 低(20)
    public boolean isInterestFeed() {
        return this.isInterestFeedArticle() || this.isInterestFeedMemo();
    }

    public boolean isInterestFeedArticle() {
        return this == ArticleType.INTEREST_FEED;
    }

    public boolean isInterestFeedMemo() {
        return this == ArticleType.INTEREST_FEED_MEMO;
    }

    public boolean isMemo() {
        return this == ArticleType.MEMO;
    }

    public boolean isNormal() {
        return this == ArticleType.NORMAL;
    }

    public boolean isScheme() {
        return this == ArticleType.SCHEME;
    }

    public static ArticleType valueOf(String s) {
        return (ArticleType)Enum.valueOf(ArticleType.class, s);
    }

    public static ArticleType[] values() {
        return (ArticleType[])ArticleType.$VALUES.clone();
    }
}

