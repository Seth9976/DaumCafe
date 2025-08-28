package net.daum.android.cafe.activity.search.result.name;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.v5.data.model.request.SearchNameSortTypeDTO;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000B\u001A\u00020\fJ\u0006\u0010\r\u001A\u00020\u000ER\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/activity/search/result/name/IntegratedNameSearchFilter$SortOrder;", "", "descRes", "", "<init>", "(Ljava/lang/String;II)V", "getDescRes", "()I", "Accuracy", "Ranking", "Members", "toRequest", "Lnet/daum/android/cafe/v5/data/model/request/SearchNameSortTypeDTO;", "toLayer", "Lnet/daum/android/cafe/external/tiara/Layer;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class IntegratedNameSearchFilter.SortOrder extends Enum {
    private static final a $ENTRIES;
    private static final IntegratedNameSearchFilter.SortOrder[] $VALUES;
    public static final enum IntegratedNameSearchFilter.SortOrder Accuracy;
    public static final enum IntegratedNameSearchFilter.SortOrder Members;
    public static final enum IntegratedNameSearchFilter.SortOrder Ranking;
    private final int descRes;

    private static final IntegratedNameSearchFilter.SortOrder[] $values() [...] // Inlined contents

    static {
        IntegratedNameSearchFilter.SortOrder.Accuracy = new IntegratedNameSearchFilter.SortOrder("Accuracy", 0, Z0.SearchContent_item_select_sorttype_accuracy);
        IntegratedNameSearchFilter.SortOrder.Ranking = new IntegratedNameSearchFilter.SortOrder("Ranking", 1, Z0.SearchContent_item_select_sorttype_rank);
        IntegratedNameSearchFilter.SortOrder.Members = new IntegratedNameSearchFilter.SortOrder("Members", 2, Z0.SearchContent_item_select_sorttype_membercnt);
        IntegratedNameSearchFilter.SortOrder[] arr_integratedNameSearchFilter$SortOrder = {IntegratedNameSearchFilter.SortOrder.Accuracy, IntegratedNameSearchFilter.SortOrder.Ranking, IntegratedNameSearchFilter.SortOrder.Members};
        IntegratedNameSearchFilter.SortOrder.$VALUES = arr_integratedNameSearchFilter$SortOrder;
        A.checkNotNullParameter(arr_integratedNameSearchFilter$SortOrder, "entries");
        IntegratedNameSearchFilter.SortOrder.$ENTRIES = new EnumEntriesList(arr_integratedNameSearchFilter$SortOrder);
    }

    private IntegratedNameSearchFilter.SortOrder(String s, int v, int v1) {
        super(s, v);
        this.descRes = v1;
    }

    public final int getDescRes() {
        return this.descRes;
    }

    public static a getEntries() {
        return IntegratedNameSearchFilter.SortOrder.$ENTRIES;
    }

    public final Layer toLayer() {
        switch(h.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                return Layer.name_sorting_option_accuracy;
            }
            case 2: {
                return Layer.name_sorting_option_ranking;
            }
            case 3: {
                return Layer.name_sorting_option_member;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final SearchNameSortTypeDTO toRequest() {
        switch(h.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                return SearchNameSortTypeDTO.ACCURACY;
            }
            case 2: {
                return SearchNameSortTypeDTO.RANK;
            }
            case 3: {
                return SearchNameSortTypeDTO.MEMBER;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static IntegratedNameSearchFilter.SortOrder valueOf(String s) {
        return (IntegratedNameSearchFilter.SortOrder)Enum.valueOf(IntegratedNameSearchFilter.SortOrder.class, s);
    }

    public static IntegratedNameSearchFilter.SortOrder[] values() {
        return (IntegratedNameSearchFilter.SortOrder[])IntegratedNameSearchFilter.SortOrder.$VALUES.clone();
    }
}

