package net.daum.android.cafe.activity.search.result.post.adapter;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/activity/search/result/post/adapter/SearchPostResultAdapter$ItemType;", "", "<init>", "(Ljava/lang/String;I)V", "CafeArticle", "TablePost", "Loading", "MoreLoading", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchPostResultAdapter.ItemType extends Enum {
    private static final a $ENTRIES;
    private static final SearchPostResultAdapter.ItemType[] $VALUES;
    public static final enum SearchPostResultAdapter.ItemType CafeArticle;
    public static final Ua.a Companion;
    public static final enum SearchPostResultAdapter.ItemType Loading;
    public static final enum SearchPostResultAdapter.ItemType MoreLoading;
    public static final enum SearchPostResultAdapter.ItemType TablePost;

    private static final SearchPostResultAdapter.ItemType[] $values() [...] // Inlined contents

    static {
        SearchPostResultAdapter.ItemType.CafeArticle = new SearchPostResultAdapter.ItemType("CafeArticle", 0);
        SearchPostResultAdapter.ItemType.TablePost = new SearchPostResultAdapter.ItemType("TablePost", 1);
        SearchPostResultAdapter.ItemType.Loading = new SearchPostResultAdapter.ItemType("Loading", 2);
        SearchPostResultAdapter.ItemType.MoreLoading = new SearchPostResultAdapter.ItemType("MoreLoading", 3);
        SearchPostResultAdapter.ItemType[] arr_searchPostResultAdapter$ItemType = {SearchPostResultAdapter.ItemType.CafeArticle, SearchPostResultAdapter.ItemType.TablePost, SearchPostResultAdapter.ItemType.Loading, SearchPostResultAdapter.ItemType.MoreLoading};
        SearchPostResultAdapter.ItemType.$VALUES = arr_searchPostResultAdapter$ItemType;
        A.checkNotNullParameter(arr_searchPostResultAdapter$ItemType, "entries");
        SearchPostResultAdapter.ItemType.$ENTRIES = new EnumEntriesList(arr_searchPostResultAdapter$ItemType);
        SearchPostResultAdapter.ItemType.Companion = new Ua.a(null);
    }

    private SearchPostResultAdapter.ItemType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return SearchPostResultAdapter.ItemType.$ENTRIES;
    }

    public static SearchPostResultAdapter.ItemType valueOf(String s) {
        return (SearchPostResultAdapter.ItemType)Enum.valueOf(SearchPostResultAdapter.ItemType.class, s);
    }

    public static SearchPostResultAdapter.ItemType[] values() {
        return (SearchPostResultAdapter.ItemType[])SearchPostResultAdapter.ItemType.$VALUES.clone();
    }
}

