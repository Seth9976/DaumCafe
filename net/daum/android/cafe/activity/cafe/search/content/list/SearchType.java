package net.daum.android.cafe.activity.cafe.search.content.list;

import F9.u;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u000F2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000FB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\b\u001A\u00020\t8F¢\u0006\u0006\u001A\u0004\b\b\u0010\nR\u0011\u0010\u000B\u001A\u00020\t8F¢\u0006\u0006\u001A\u0004\b\u000B\u0010\nR\u0011\u0010\f\u001A\u00020\t8F¢\u0006\u0006\u001A\u0004\b\f\u0010\nR\u0011\u0010\r\u001A\u00020\t8F¢\u0006\u0006\u001A\u0004\b\r\u0010\nR\u0011\u0010\u000E\u001A\u00020\t8F¢\u0006\u0006\u001A\u0004\b\u000E\u0010\nj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\u0010"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/search/content/list/SearchType;", "", "<init>", "(Ljava/lang/String;I)V", "BOARD_ARTICLE", "BOARD_COMMENT", "MEMO_ARTICLE", "MEMO_COMMENT", "isBoardArticle", "", "()Z", "isBoardComment", "isMemoArticle", "isMemoComment", "isNormalBoard", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchType extends Enum {
    private static final a $ENTRIES;
    private static final SearchType[] $VALUES;
    public static final enum SearchType BOARD_ARTICLE;
    public static final enum SearchType BOARD_COMMENT;
    public static final u Companion;
    public static final enum SearchType MEMO_ARTICLE;
    public static final enum SearchType MEMO_COMMENT;

    private static final SearchType[] $values() [...] // Inlined contents

    static {
        SearchType.BOARD_ARTICLE = new SearchType("BOARD_ARTICLE", 0);
        SearchType.BOARD_COMMENT = new SearchType("BOARD_COMMENT", 1);
        SearchType.MEMO_ARTICLE = new SearchType("MEMO_ARTICLE", 2);
        SearchType.MEMO_COMMENT = new SearchType("MEMO_COMMENT", 3);
        SearchType[] arr_searchType = {SearchType.BOARD_ARTICLE, SearchType.BOARD_COMMENT, SearchType.MEMO_ARTICLE, SearchType.MEMO_COMMENT};
        SearchType.$VALUES = arr_searchType;
        A.checkNotNullParameter(arr_searchType, "entries");
        SearchType.$ENTRIES = new EnumEntriesList(arr_searchType);
        SearchType.Companion = new u(null);
    }

    private SearchType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return SearchType.$ENTRIES;
    }

    public final boolean isBoardArticle() {
        return this == SearchType.BOARD_ARTICLE;
    }

    public final boolean isBoardComment() {
        return this == SearchType.BOARD_COMMENT;
    }

    public final boolean isMemoArticle() {
        return this == SearchType.MEMO_ARTICLE;
    }

    public final boolean isMemoComment() {
        return this == SearchType.MEMO_COMMENT;
    }

    // 去混淆评级： 低(20)
    public final boolean isNormalBoard() {
        return this.isBoardArticle() || this.isBoardComment();
    }

    public static SearchType valueOf(String s) {
        return (SearchType)Enum.valueOf(SearchType.class, s);
    }

    public static SearchType[] values() {
        return (SearchType[])SearchType.$VALUES.clone();
    }
}

