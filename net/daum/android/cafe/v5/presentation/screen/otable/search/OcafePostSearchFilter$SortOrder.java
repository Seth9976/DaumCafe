package net.daum.android.cafe.v5.presentation.screen.otable.search;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.data.model.request.SearchPostSortTypeDTO;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\f\u001A\u00020\rR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000B¨\u0006\u000E"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OcafePostSearchFilter$SortOrder;", "", "descRes", "", "<init>", "(Ljava/lang/String;II)V", "getDescRes", "()I", "Accuracy", "Latest", "CommentCount", "RecommendCount", "toRequest", "Lnet/daum/android/cafe/v5/data/model/request/SearchPostSortTypeDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafePostSearchFilter.SortOrder extends Enum {
    private static final a $ENTRIES;
    private static final OcafePostSearchFilter.SortOrder[] $VALUES;
    public static final enum OcafePostSearchFilter.SortOrder Accuracy;
    public static final enum OcafePostSearchFilter.SortOrder CommentCount;
    public static final enum OcafePostSearchFilter.SortOrder Latest;
    public static final enum OcafePostSearchFilter.SortOrder RecommendCount;
    private final int descRes;

    private static final OcafePostSearchFilter.SortOrder[] $values() [...] // Inlined contents

    static {
        OcafePostSearchFilter.SortOrder.Accuracy = new OcafePostSearchFilter.SortOrder("Accuracy", 0, Z0.OtableSearchFragment_order_accuracy);
        OcafePostSearchFilter.SortOrder.Latest = new OcafePostSearchFilter.SortOrder("Latest", 1, Z0.OtableSearchFragment_order_latest);
        OcafePostSearchFilter.SortOrder.CommentCount = new OcafePostSearchFilter.SortOrder("CommentCount", 2, Z0.OtableSearchFragment_order_comment_count);
        OcafePostSearchFilter.SortOrder.RecommendCount = new OcafePostSearchFilter.SortOrder("RecommendCount", 3, Z0.OtableSearchFragment_order_recommend_count);
        OcafePostSearchFilter.SortOrder[] arr_ocafePostSearchFilter$SortOrder = {OcafePostSearchFilter.SortOrder.Accuracy, OcafePostSearchFilter.SortOrder.Latest, OcafePostSearchFilter.SortOrder.CommentCount, OcafePostSearchFilter.SortOrder.RecommendCount};
        OcafePostSearchFilter.SortOrder.$VALUES = arr_ocafePostSearchFilter$SortOrder;
        A.checkNotNullParameter(arr_ocafePostSearchFilter$SortOrder, "entries");
        OcafePostSearchFilter.SortOrder.$ENTRIES = new EnumEntriesList(arr_ocafePostSearchFilter$SortOrder);
    }

    private OcafePostSearchFilter.SortOrder(String s, int v, int v1) {
        super(s, v);
        this.descRes = v1;
    }

    public final int getDescRes() {
        return this.descRes;
    }

    public static a getEntries() {
        return OcafePostSearchFilter.SortOrder.$ENTRIES;
    }

    public final SearchPostSortTypeDTO toRequest() {
        switch(h.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                return SearchPostSortTypeDTO.ACCURACY;
            }
            case 2: {
                return SearchPostSortTypeDTO.RECENCY;
            }
            case 3: {
                return SearchPostSortTypeDTO.COMMENT;
            }
            case 4: {
                return SearchPostSortTypeDTO.RECOMMEND;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static OcafePostSearchFilter.SortOrder valueOf(String s) {
        return (OcafePostSearchFilter.SortOrder)Enum.valueOf(OcafePostSearchFilter.SortOrder.class, s);
    }

    public static OcafePostSearchFilter.SortOrder[] values() {
        return (OcafePostSearchFilter.SortOrder[])OcafePostSearchFilter.SortOrder.$VALUES.clone();
    }
}

