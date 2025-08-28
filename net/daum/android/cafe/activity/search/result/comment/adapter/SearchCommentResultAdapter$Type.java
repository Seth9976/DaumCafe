package net.daum.android.cafe.activity.search.result.comment.adapter;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/activity/search/result/comment/adapter/SearchCommentResultAdapter$Type;", "", "<init>", "(Ljava/lang/String;I)V", "Comment", "Loading", "MoreLoading", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchCommentResultAdapter.Type extends Enum {
    private static final a $ENTRIES;
    private static final SearchCommentResultAdapter.Type[] $VALUES;
    public static final enum SearchCommentResultAdapter.Type Comment;
    public static final net.daum.android.cafe.activity.search.result.comment.adapter.a Companion;
    public static final enum SearchCommentResultAdapter.Type Loading;
    public static final enum SearchCommentResultAdapter.Type MoreLoading;

    private static final SearchCommentResultAdapter.Type[] $values() [...] // Inlined contents

    static {
        SearchCommentResultAdapter.Type.Comment = new SearchCommentResultAdapter.Type("Comment", 0);
        SearchCommentResultAdapter.Type.Loading = new SearchCommentResultAdapter.Type("Loading", 1);
        SearchCommentResultAdapter.Type.MoreLoading = new SearchCommentResultAdapter.Type("MoreLoading", 2);
        SearchCommentResultAdapter.Type[] arr_searchCommentResultAdapter$Type = {SearchCommentResultAdapter.Type.Comment, SearchCommentResultAdapter.Type.Loading, SearchCommentResultAdapter.Type.MoreLoading};
        SearchCommentResultAdapter.Type.$VALUES = arr_searchCommentResultAdapter$Type;
        A.checkNotNullParameter(arr_searchCommentResultAdapter$Type, "entries");
        SearchCommentResultAdapter.Type.$ENTRIES = new EnumEntriesList(arr_searchCommentResultAdapter$Type);
        SearchCommentResultAdapter.Type.Companion = new net.daum.android.cafe.activity.search.result.comment.adapter.a(null);
    }

    private SearchCommentResultAdapter.Type(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return SearchCommentResultAdapter.Type.$ENTRIES;
    }

    public static SearchCommentResultAdapter.Type valueOf(String s) {
        return (SearchCommentResultAdapter.Type)Enum.valueOf(SearchCommentResultAdapter.Type.class, s);
    }

    public static SearchCommentResultAdapter.Type[] values() {
        return (SearchCommentResultAdapter.Type[])SearchCommentResultAdapter.Type.$VALUES.clone();
    }
}

