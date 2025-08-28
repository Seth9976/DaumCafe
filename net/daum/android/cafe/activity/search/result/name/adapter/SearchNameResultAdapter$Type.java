package net.daum.android.cafe.activity.search.result.name.adapter;

import Ta.c;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/activity/search/result/name/adapter/SearchNameResultAdapter$Type;", "", "<init>", "(Ljava/lang/String;I)V", "Cafe", "Table", "Loading", "MoreLoading", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchNameResultAdapter.Type extends Enum {
    private static final a $ENTRIES;
    private static final SearchNameResultAdapter.Type[] $VALUES;
    public static final enum SearchNameResultAdapter.Type Cafe;
    public static final c Companion;
    public static final enum SearchNameResultAdapter.Type Loading;
    public static final enum SearchNameResultAdapter.Type MoreLoading;
    public static final enum SearchNameResultAdapter.Type Table;

    private static final SearchNameResultAdapter.Type[] $values() [...] // Inlined contents

    static {
        SearchNameResultAdapter.Type.Cafe = new SearchNameResultAdapter.Type("Cafe", 0);
        SearchNameResultAdapter.Type.Table = new SearchNameResultAdapter.Type("Table", 1);
        SearchNameResultAdapter.Type.Loading = new SearchNameResultAdapter.Type("Loading", 2);
        SearchNameResultAdapter.Type.MoreLoading = new SearchNameResultAdapter.Type("MoreLoading", 3);
        SearchNameResultAdapter.Type[] arr_searchNameResultAdapter$Type = {SearchNameResultAdapter.Type.Cafe, SearchNameResultAdapter.Type.Table, SearchNameResultAdapter.Type.Loading, SearchNameResultAdapter.Type.MoreLoading};
        SearchNameResultAdapter.Type.$VALUES = arr_searchNameResultAdapter$Type;
        A.checkNotNullParameter(arr_searchNameResultAdapter$Type, "entries");
        SearchNameResultAdapter.Type.$ENTRIES = new EnumEntriesList(arr_searchNameResultAdapter$Type);
        SearchNameResultAdapter.Type.Companion = new c(null);
    }

    private SearchNameResultAdapter.Type(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return SearchNameResultAdapter.Type.$ENTRIES;
    }

    public static SearchNameResultAdapter.Type valueOf(String s) {
        return (SearchNameResultAdapter.Type)Enum.valueOf(SearchNameResultAdapter.Type.class, s);
    }

    public static SearchNameResultAdapter.Type[] values() {
        return (SearchNameResultAdapter.Type[])SearchNameResultAdapter.Type.$VALUES.clone();
    }
}

