package net.daum.android.cafe.activity.cafe;

import gb.f;
import net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewFragment;
import net.daum.android.cafe.activity.cafe.articlelist.ArticleListFragment;
import net.daum.android.cafe.activity.cafe.home.base.CafeHomeFragment;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class CafeFragmentType extends Enum {
    private static final CafeFragmentType[] $VALUES;
    public static final enum CafeFragmentType ARTICLE;
    public static final enum CafeFragmentType ARTICLE_FROM_SCHEME;
    public static final enum CafeFragmentType ARTICLE_FROM_SCRAP;
    public static final enum CafeFragmentType BOARD;
    public static final enum CafeFragmentType CAFE_HOME;
    public static final enum CafeFragmentType COMMENTS_FROM_SCHEME;
    public static final enum CafeFragmentType FOLDER_FROM_SCHEME;
    public static final enum CafeFragmentType HOTPLACE_NOTI_SETTING;
    public static final enum CafeFragmentType INTEREST_FEED_ARTICLE;
    public static final enum CafeFragmentType INTEREST_FEED_MEMO;
    public static final enum CafeFragmentType JOIN_FROM_SCHEME;
    public static final enum CafeFragmentType KEYWORD_NOTI_SETTING;
    public static final enum CafeFragmentType MEMO;
    public static final enum CafeFragmentType MEMO_FROM_MY_FEED;
    public static final enum CafeFragmentType NOTI_SETTING;
    public static final enum CafeFragmentType PROFILE_ARTICLE;
    public static final enum CafeFragmentType WRITE_FROM_SCHEME;

    private static CafeFragmentType[] $values() [...] // Inlined contents

    static {
        CafeFragmentType.ARTICLE = new CafeFragmentType("ARTICLE", 0);
        CafeFragmentType.BOARD = new CafeFragmentType("BOARD", 1);
        CafeFragmentType.CAFE_HOME = new CafeFragmentType("CAFE_HOME", 2);
        CafeFragmentType.PROFILE_ARTICLE = new CafeFragmentType("PROFILE_ARTICLE", 3);
        CafeFragmentType.MEMO = new CafeFragmentType("MEMO", 4);
        CafeFragmentType.ARTICLE_FROM_SCRAP = new CafeFragmentType("ARTICLE_FROM_SCRAP", 5);
        CafeFragmentType.MEMO_FROM_MY_FEED = new CafeFragmentType("MEMO_FROM_MY_FEED", 6);
        CafeFragmentType.FOLDER_FROM_SCHEME = new CafeFragmentType("FOLDER_FROM_SCHEME", 7);
        CafeFragmentType.ARTICLE_FROM_SCHEME = new CafeFragmentType("ARTICLE_FROM_SCHEME", 8);
        CafeFragmentType.COMMENTS_FROM_SCHEME = new CafeFragmentType("COMMENTS_FROM_SCHEME", 9);
        CafeFragmentType.WRITE_FROM_SCHEME = new CafeFragmentType("WRITE_FROM_SCHEME", 10);
        CafeFragmentType.NOTI_SETTING = new CafeFragmentType("NOTI_SETTING", 11);
        CafeFragmentType.KEYWORD_NOTI_SETTING = new CafeFragmentType("KEYWORD_NOTI_SETTING", 12);
        CafeFragmentType.HOTPLACE_NOTI_SETTING = new CafeFragmentType("HOTPLACE_NOTI_SETTING", 13);
        CafeFragmentType.JOIN_FROM_SCHEME = new CafeFragmentType("JOIN_FROM_SCHEME", 14);
        CafeFragmentType.INTEREST_FEED_ARTICLE = new CafeFragmentType("INTEREST_FEED_ARTICLE", 15);
        CafeFragmentType.INTEREST_FEED_MEMO = new CafeFragmentType("INTEREST_FEED_MEMO", 16);
        CafeFragmentType.$VALUES = new CafeFragmentType[]{CafeFragmentType.ARTICLE, CafeFragmentType.BOARD, CafeFragmentType.CAFE_HOME, CafeFragmentType.PROFILE_ARTICLE, CafeFragmentType.MEMO, CafeFragmentType.ARTICLE_FROM_SCRAP, CafeFragmentType.MEMO_FROM_MY_FEED, CafeFragmentType.FOLDER_FROM_SCHEME, CafeFragmentType.ARTICLE_FROM_SCHEME, CafeFragmentType.COMMENTS_FROM_SCHEME, CafeFragmentType.WRITE_FROM_SCHEME, CafeFragmentType.NOTI_SETTING, CafeFragmentType.KEYWORD_NOTI_SETTING, CafeFragmentType.HOTPLACE_NOTI_SETTING, CafeFragmentType.JOIN_FROM_SCHEME, CafeFragmentType.INTEREST_FEED_ARTICLE, CafeFragmentType.INTEREST_FEED_MEMO};
    }

    private CafeFragmentType(String s, int v) {
        super(s, v);
    }

    public boolean isArticle() {
        return this == CafeFragmentType.ARTICLE;
    }

    public boolean isBoard() {
        return this == CafeFragmentType.BOARD || this == CafeFragmentType.FOLDER_FROM_SCHEME;
    }

    // 去混淆评级： 中等(50)
    public boolean isCafeArticleView() {
        return !this.isBoard() && !this.isCafeHome() && !this.isWriteScheme() && !this.isJoinScheme() && !this.isHotplaceNotiSetting();
    }

    public boolean isCafeHome() {
        return this == CafeFragmentType.CAFE_HOME;
    }

    // 去混淆评级： 低(20)
    public boolean isFeedArticle() {
        return this.isInterestFeedArticle() || this.isInterestFeedMemo();
    }

    public boolean isHotplaceNotiSetting() {
        return this == CafeFragmentType.HOTPLACE_NOTI_SETTING;
    }

    public boolean isInterestFeedArticle() {
        return this == CafeFragmentType.INTEREST_FEED_ARTICLE;
    }

    public boolean isInterestFeedMemo() {
        return this == CafeFragmentType.INTEREST_FEED_MEMO;
    }

    public boolean isJoinScheme() {
        return this == CafeFragmentType.JOIN_FROM_SCHEME;
    }

    public boolean isKeywordNotiSetting() {
        return this == CafeFragmentType.KEYWORD_NOTI_SETTING;
    }

    public boolean isMemo() {
        return this == CafeFragmentType.MEMO;
    }

    public boolean isNotiSetting() {
        return this == CafeFragmentType.NOTI_SETTING;
    }

    public boolean isProfileArticle() {
        return this == CafeFragmentType.PROFILE_ARTICLE;
    }

    public boolean isScrapArticle() {
        return this == CafeFragmentType.ARTICLE_FROM_SCRAP;
    }

    public boolean isWriteScheme() {
        return this == CafeFragmentType.WRITE_FROM_SCHEME;
    }

    @Override
    public String toString() {
        if(this.isBoard()) {
            return ArticleListFragment.TAG;
        }
        if(!this.isCafeHome() && !this.isWriteScheme() && !this.isJoinScheme()) {
            return this.isHotplaceNotiSetting() ? f.TAG : CafeArticleViewFragment.TAG;
        }
        return CafeHomeFragment.TAG;
    }

    public static CafeFragmentType valueOf(String s) {
        return (CafeFragmentType)Enum.valueOf(CafeFragmentType.class, s);
    }

    public static CafeFragmentType[] values() {
        return (CafeFragmentType[])CafeFragmentType.$VALUES.clone();
    }
}

