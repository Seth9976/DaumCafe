package net.daum.android.cafe.v5.presentation.screen.otable.search;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.data.model.request.SearchCommentSortTypeDTO;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000B\u001A\u00020\fR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OcafeCommentSearchFilter$SortOrder;", "", "descRes", "", "<init>", "(Ljava/lang/String;II)V", "getDescRes", "()I", "Accuracy", "Latest", "RecommendCount", "toRequest", "Lnet/daum/android/cafe/v5/data/model/request/SearchCommentSortTypeDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeCommentSearchFilter.SortOrder extends Enum {
    private static final a $ENTRIES;
    private static final OcafeCommentSearchFilter.SortOrder[] $VALUES;
    public static final enum OcafeCommentSearchFilter.SortOrder Accuracy;
    public static final enum OcafeCommentSearchFilter.SortOrder Latest;
    public static final enum OcafeCommentSearchFilter.SortOrder RecommendCount;
    private final int descRes;

    private static final OcafeCommentSearchFilter.SortOrder[] $values() [...] // Inlined contents

    static {
        OcafeCommentSearchFilter.SortOrder.Accuracy = new OcafeCommentSearchFilter.SortOrder("Accuracy", 0, Z0.OtableSearchFragment_order_accuracy);
        OcafeCommentSearchFilter.SortOrder.Latest = new OcafeCommentSearchFilter.SortOrder("Latest", 1, Z0.OtableSearchFragment_order_latest);
        OcafeCommentSearchFilter.SortOrder.RecommendCount = new OcafeCommentSearchFilter.SortOrder("RecommendCount", 2, Z0.OtableSearchFragment_order_recommend_count);
        OcafeCommentSearchFilter.SortOrder[] arr_ocafeCommentSearchFilter$SortOrder = {OcafeCommentSearchFilter.SortOrder.Accuracy, OcafeCommentSearchFilter.SortOrder.Latest, OcafeCommentSearchFilter.SortOrder.RecommendCount};
        OcafeCommentSearchFilter.SortOrder.$VALUES = arr_ocafeCommentSearchFilter$SortOrder;
        A.checkNotNullParameter(arr_ocafeCommentSearchFilter$SortOrder, "entries");
        OcafeCommentSearchFilter.SortOrder.$ENTRIES = new EnumEntriesList(arr_ocafeCommentSearchFilter$SortOrder);
    }

    private OcafeCommentSearchFilter.SortOrder(String s, int v, int v1) {
        super(s, v);
        this.descRes = v1;
    }

    public final int getDescRes() {
        return this.descRes;
    }

    public static a getEntries() {
        return OcafeCommentSearchFilter.SortOrder.$ENTRIES;
    }

    public final SearchCommentSortTypeDTO toRequest() {
        switch(e.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                return SearchCommentSortTypeDTO.ACCURACY;
            }
            case 2: {
                return SearchCommentSortTypeDTO.RECENCY;
            }
            case 3: {
                return SearchCommentSortTypeDTO.RECOMMEND;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static OcafeCommentSearchFilter.SortOrder valueOf(String s) {
        return (OcafeCommentSearchFilter.SortOrder)Enum.valueOf(OcafeCommentSearchFilter.SortOrder.class, s);
    }

    public static OcafeCommentSearchFilter.SortOrder[] values() {
        return (OcafeCommentSearchFilter.SortOrder[])OcafeCommentSearchFilter.SortOrder.$VALUES.clone();
    }
}

