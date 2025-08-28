package net.daum.android.cafe.activity.search.result.post;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.v5.data.model.request.SearchPostSortTypeDTO;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001A\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\r\u001A\u00020\u000EJ\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010J\u0006\u0010\u0011\u001A\u00020\u0004J\u0016\u0010\u0012\u001A\u00020\u00132\u0006\u0010\u0014\u001A\u00020\u00152\u0006\u0010\u0016\u001A\u00020\u0004R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\f¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/activity/search/result/post/IntegratedPostSearchFilter$SortOrder;", "Landroid/os/Parcelable;", "", "descRes", "", "<init>", "(Ljava/lang/String;II)V", "getDescRes", "()I", "Accuracy", "Recommend", "Comment", "Timely", "toRequest", "Lnet/daum/android/cafe/v5/data/model/request/SearchPostSortTypeDTO;", "toLayer", "Lnet/daum/android/cafe/external/tiara/Layer;", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class IntegratedPostSearchFilter.SortOrder extends Enum implements Parcelable {
    private static final a $ENTRIES;
    private static final IntegratedPostSearchFilter.SortOrder[] $VALUES;
    public static final enum IntegratedPostSearchFilter.SortOrder Accuracy;
    public static final Parcelable.Creator CREATOR;
    public static final enum IntegratedPostSearchFilter.SortOrder Comment;
    public static final enum IntegratedPostSearchFilter.SortOrder Recommend;
    public static final enum IntegratedPostSearchFilter.SortOrder Timely;
    private final int descRes;

    private static final IntegratedPostSearchFilter.SortOrder[] $values() [...] // Inlined contents

    static {
        IntegratedPostSearchFilter.SortOrder.Accuracy = new IntegratedPostSearchFilter.SortOrder("Accuracy", 0, Z0.SearchContent_item_select_sorttype_accuracy);
        IntegratedPostSearchFilter.SortOrder.Recommend = new IntegratedPostSearchFilter.SortOrder("Recommend", 1, Z0.SearchContent_item_select_sorttype_recommends);
        IntegratedPostSearchFilter.SortOrder.Comment = new IntegratedPostSearchFilter.SortOrder("Comment", 2, Z0.SearchContent_item_select_sorttype_comments);
        IntegratedPostSearchFilter.SortOrder.Timely = new IntegratedPostSearchFilter.SortOrder("Timely", 3, Z0.SearchContent_item_select_sorttype_newest);
        IntegratedPostSearchFilter.SortOrder[] arr_integratedPostSearchFilter$SortOrder = {IntegratedPostSearchFilter.SortOrder.Accuracy, IntegratedPostSearchFilter.SortOrder.Recommend, IntegratedPostSearchFilter.SortOrder.Comment, IntegratedPostSearchFilter.SortOrder.Timely};
        IntegratedPostSearchFilter.SortOrder.$VALUES = arr_integratedPostSearchFilter$SortOrder;
        A.checkNotNullParameter(arr_integratedPostSearchFilter$SortOrder, "entries");
        IntegratedPostSearchFilter.SortOrder.$ENTRIES = new EnumEntriesList(arr_integratedPostSearchFilter$SortOrder);
        IntegratedPostSearchFilter.SortOrder.CREATOR = new d();
    }

    private IntegratedPostSearchFilter.SortOrder(String s, int v, int v1) {
        super(s, v);
        this.descRes = v1;
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int getDescRes() {
        return this.descRes;
    }

    public static a getEntries() {
        return IntegratedPostSearchFilter.SortOrder.$ENTRIES;
    }

    public final Layer toLayer() {
        switch(e.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                return Layer.post_sorting_option_accuracy;
            }
            case 2: {
                return Layer.post_sorting_option_recommend;
            }
            case 4: {
                return Layer.post_sorting_option_latest;
            }
            default: {
                return null;
            }
        }
    }

    public final SearchPostSortTypeDTO toRequest() {
        switch(e.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                return SearchPostSortTypeDTO.ACCURACY;
            }
            case 2: {
                return SearchPostSortTypeDTO.RECOMMEND;
            }
            case 3: {
                return SearchPostSortTypeDTO.COMMENT;
            }
            case 4: {
                return SearchPostSortTypeDTO.TIMELY;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static IntegratedPostSearchFilter.SortOrder valueOf(String s) {
        return (IntegratedPostSearchFilter.SortOrder)Enum.valueOf(IntegratedPostSearchFilter.SortOrder.class, s);
    }

    public static IntegratedPostSearchFilter.SortOrder[] values() {
        return (IntegratedPostSearchFilter.SortOrder[])IntegratedPostSearchFilter.SortOrder.$VALUES.clone();
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeString(this.name());
    }
}

