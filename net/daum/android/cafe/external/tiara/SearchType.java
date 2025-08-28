package net.daum.android.cafe.external.tiara;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000B¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/external/tiara/SearchType;", "", "tiaraLayer", "Lnet/daum/android/cafe/external/tiara/Layer;", "<init>", "(Ljava/lang/String;ILnet/daum/android/cafe/external/tiara/Layer;)V", "getTiaraLayer", "()Lnet/daum/android/cafe/external/tiara/Layer;", "btn", "recent", "suggest", "trend", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchType extends Enum {
    private static final a $ENTRIES;
    private static final SearchType[] $VALUES;
    public static final enum SearchType btn;
    public static final enum SearchType recent;
    public static final enum SearchType suggest;
    private final Layer tiaraLayer;
    public static final enum SearchType trend;

    private static final SearchType[] $values() [...] // Inlined contents

    static {
        SearchType.btn = new SearchType("btn", 0, Layer.search_btn);
        SearchType.recent = new SearchType("recent", 1, Layer.search_recent);
        SearchType.suggest = new SearchType("suggest", 2, Layer.search_recommend);
        SearchType.trend = new SearchType("trend", 3, Layer.search_keyword_trend);
        SearchType[] arr_searchType = {SearchType.btn, SearchType.recent, SearchType.suggest, SearchType.trend};
        SearchType.$VALUES = arr_searchType;
        A.checkNotNullParameter(arr_searchType, "entries");
        SearchType.$ENTRIES = new EnumEntriesList(arr_searchType);
    }

    private SearchType(String s, int v, Layer layer0) {
        super(s, v);
        this.tiaraLayer = layer0;
    }

    public static a getEntries() {
        return SearchType.$ENTRIES;
    }

    public final Layer getTiaraLayer() {
        return this.tiaraLayer;
    }

    public static SearchType valueOf(String s) {
        return (SearchType)Enum.valueOf(SearchType.class, s);
    }

    public static SearchType[] values() {
        return (SearchType[])SearchType.$VALUES.clone();
    }
}

