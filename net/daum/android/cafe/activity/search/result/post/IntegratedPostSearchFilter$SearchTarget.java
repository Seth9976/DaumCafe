package net.daum.android.cafe.activity.search.result.post;

import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.G;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.v5.data.model.request.SearchTargetDTO;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\b\b\u0001\u0010\u0002\u001A\u00020\u0003\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0010\u001A\u00020\u0011J\u0006\u0010\u0012\u001A\u00020\u0013R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000F¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/activity/search/result/post/IntegratedPostSearchFilter$SearchTarget;", "", "descRes", "", "usedSortOrders", "", "Lnet/daum/android/cafe/activity/search/result/post/IntegratedPostSearchFilter$SortOrder;", "<init>", "(Ljava/lang/String;IILjava/util/List;)V", "getDescRes", "()I", "getUsedSortOrders", "()Ljava/util/List;", "All", "Cafe", "Table", "toRequest", "Lnet/daum/android/cafe/v5/data/model/request/SearchTargetDTO;", "toLayer", "Lnet/daum/android/cafe/external/tiara/Layer;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class IntegratedPostSearchFilter.SearchTarget extends Enum {
    private static final a $ENTRIES;
    private static final IntegratedPostSearchFilter.SearchTarget[] $VALUES;
    public static final enum IntegratedPostSearchFilter.SearchTarget All;
    public static final enum IntegratedPostSearchFilter.SearchTarget Cafe;
    public static final enum IntegratedPostSearchFilter.SearchTarget Table;
    private final int descRes;
    private final List usedSortOrders;

    private static final IntegratedPostSearchFilter.SearchTarget[] $values() [...] // Inlined contents

    static {
        Object[] arr_object = {IntegratedPostSearchFilter.SortOrder.Accuracy, IntegratedPostSearchFilter.SortOrder.Timely};
        A.checkNotNullParameter(arr_object, "elements");
        List list0 = G.asList(arr_object);
        IntegratedPostSearchFilter.SearchTarget.All = new IntegratedPostSearchFilter.SearchTarget("All", 0, Z0.all, list0);
        Object[] arr_object1 = {IntegratedPostSearchFilter.SortOrder.Accuracy, IntegratedPostSearchFilter.SortOrder.Timely};
        A.checkNotNullParameter(arr_object1, "elements");
        List list1 = G.asList(arr_object1);
        IntegratedPostSearchFilter.SearchTarget.Cafe = new IntegratedPostSearchFilter.SearchTarget("Cafe", 1, Z0.cafe, list1);
        Object[] arr_object2 = {IntegratedPostSearchFilter.SortOrder.Accuracy, IntegratedPostSearchFilter.SortOrder.Timely, IntegratedPostSearchFilter.SortOrder.Recommend};
        A.checkNotNullParameter(arr_object2, "elements");
        List list2 = G.asList(arr_object2);
        IntegratedPostSearchFilter.SearchTarget.Table = new IntegratedPostSearchFilter.SearchTarget("Table", 2, Z0.table, list2);
        IntegratedPostSearchFilter.SearchTarget[] arr_integratedPostSearchFilter$SearchTarget = {IntegratedPostSearchFilter.SearchTarget.All, IntegratedPostSearchFilter.SearchTarget.Cafe, IntegratedPostSearchFilter.SearchTarget.Table};
        IntegratedPostSearchFilter.SearchTarget.$VALUES = arr_integratedPostSearchFilter$SearchTarget;
        A.checkNotNullParameter(arr_integratedPostSearchFilter$SearchTarget, "entries");
        IntegratedPostSearchFilter.SearchTarget.$ENTRIES = new EnumEntriesList(arr_integratedPostSearchFilter$SearchTarget);
    }

    private IntegratedPostSearchFilter.SearchTarget(String s, int v, int v1, List list0) {
        super(s, v);
        this.descRes = v1;
        this.usedSortOrders = list0;
    }

    public final int getDescRes() {
        return this.descRes;
    }

    public static a getEntries() {
        return IntegratedPostSearchFilter.SearchTarget.$ENTRIES;
    }

    public final List getUsedSortOrders() {
        return this.usedSortOrders;
    }

    public final Layer toLayer() {
        switch(c.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                return Layer.post_filter_all;
            }
            case 2: {
                return Layer.post_filter_cafe;
            }
            case 3: {
                return Layer.post_filter_table;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final SearchTargetDTO toRequest() {
        switch(c.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                return SearchTargetDTO.ALL;
            }
            case 2: {
                return SearchTargetDTO.CAFE;
            }
            case 3: {
                return SearchTargetDTO.TABLE;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static IntegratedPostSearchFilter.SearchTarget valueOf(String s) {
        return (IntegratedPostSearchFilter.SearchTarget)Enum.valueOf(IntegratedPostSearchFilter.SearchTarget.class, s);
    }

    public static IntegratedPostSearchFilter.SearchTarget[] values() {
        return (IntegratedPostSearchFilter.SearchTarget[])IntegratedPostSearchFilter.SearchTarget.$VALUES.clone();
    }
}

