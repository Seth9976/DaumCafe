package net.daum.android.cafe.activity.search.result.comment.adapter;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0000\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001A\u00020\u0007j\u0002\b\u0004j\u0002\b\u0005¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/activity/search/result/comment/adapter/SearchCommentResultViewHolder$TableCommentVH$Type;", "", "<init>", "(Ljava/lang/String;I)V", "Integrated", "Otable", "isIntegrated", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
final class SearchCommentResultViewHolder.TableCommentVH.Type extends Enum {
    private static final a $ENTRIES;
    private static final SearchCommentResultViewHolder.TableCommentVH.Type[] $VALUES;
    public static final enum SearchCommentResultViewHolder.TableCommentVH.Type Integrated;
    public static final enum SearchCommentResultViewHolder.TableCommentVH.Type Otable;

    private static final SearchCommentResultViewHolder.TableCommentVH.Type[] $values() [...] // Inlined contents

    static {
        SearchCommentResultViewHolder.TableCommentVH.Type.Integrated = new SearchCommentResultViewHolder.TableCommentVH.Type("Integrated", 0);
        SearchCommentResultViewHolder.TableCommentVH.Type.Otable = new SearchCommentResultViewHolder.TableCommentVH.Type("Otable", 1);
        SearchCommentResultViewHolder.TableCommentVH.Type[] arr_searchCommentResultViewHolder$TableCommentVH$Type = {SearchCommentResultViewHolder.TableCommentVH.Type.Integrated, SearchCommentResultViewHolder.TableCommentVH.Type.Otable};
        SearchCommentResultViewHolder.TableCommentVH.Type.$VALUES = arr_searchCommentResultViewHolder$TableCommentVH$Type;
        A.checkNotNullParameter(arr_searchCommentResultViewHolder$TableCommentVH$Type, "entries");
        SearchCommentResultViewHolder.TableCommentVH.Type.$ENTRIES = new EnumEntriesList(arr_searchCommentResultViewHolder$TableCommentVH$Type);
    }

    private SearchCommentResultViewHolder.TableCommentVH.Type(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return SearchCommentResultViewHolder.TableCommentVH.Type.$ENTRIES;
    }

    public final boolean isIntegrated() {
        return this == SearchCommentResultViewHolder.TableCommentVH.Type.Integrated;
    }

    public static SearchCommentResultViewHolder.TableCommentVH.Type valueOf(String s) {
        return (SearchCommentResultViewHolder.TableCommentVH.Type)Enum.valueOf(SearchCommentResultViewHolder.TableCommentVH.Type.class, s);
    }

    public static SearchCommentResultViewHolder.TableCommentVH.Type[] values() {
        return (SearchCommentResultViewHolder.TableCommentVH.Type[])SearchCommentResultViewHolder.TableCommentVH.Type.$VALUES.clone();
    }
}

