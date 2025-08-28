package net.daum.android.cafe.activity.search.result.post;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/activity/search/result/post/SearchResultType;", "", "<init>", "(Ljava/lang/String;I)V", "CAFE", "TABLE", "ALL", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchResultType extends Enum {
    private static final a $ENTRIES;
    private static final SearchResultType[] $VALUES;
    public static final enum SearchResultType ALL;
    public static final enum SearchResultType CAFE;
    public static final w Companion;
    public static final enum SearchResultType TABLE;

    private static final SearchResultType[] $values() [...] // Inlined contents

    static {
        SearchResultType.CAFE = new SearchResultType("CAFE", 0);
        SearchResultType.TABLE = new SearchResultType("TABLE", 1);
        SearchResultType.ALL = new SearchResultType("ALL", 2);
        SearchResultType[] arr_searchResultType = {SearchResultType.CAFE, SearchResultType.TABLE, SearchResultType.ALL};
        SearchResultType.$VALUES = arr_searchResultType;
        A.checkNotNullParameter(arr_searchResultType, "entries");
        SearchResultType.$ENTRIES = new EnumEntriesList(arr_searchResultType);
        SearchResultType.Companion = new w(null);
    }

    private SearchResultType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return SearchResultType.$ENTRIES;
    }

    public static SearchResultType valueOf(String s) {
        return (SearchResultType)Enum.valueOf(SearchResultType.class, s);
    }

    public static SearchResultType[] values() {
        return (SearchResultType[])SearchResultType.$VALUES.clone();
    }
}

