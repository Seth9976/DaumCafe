package net.daum.android.cafe.activity.search;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.search.result.name.IntegratedNameSearchFilter.SearchTarget;
import net.daum.android.cafe.activity.search.result.post.IntegratedPostSearchFilter.SearchTarget;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0081\u0002\u0018\u0000 \u00132\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\b\u001A\u00020\tJ\u0006\u0010\n\u001A\u00020\u000BJ\u0006\u0010\f\u001A\u00020\rJ\u0016\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u00112\u0006\u0010\u0012\u001A\u00020\rj\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/activity/search/SearchTarget;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "All", "Cafe", "Table", "toName", "Lnet/daum/android/cafe/activity/search/result/name/IntegratedNameSearchFilter$SearchTarget;", "toPost", "Lnet/daum/android/cafe/activity/search/result/post/IntegratedPostSearchFilter$SearchTarget;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchTarget extends Enum implements Parcelable {
    private static final a $ENTRIES;
    private static final SearchTarget[] $VALUES;
    public static final enum SearchTarget All;
    public static final Parcelable.Creator CREATOR;
    public static final enum SearchTarget Cafe;
    public static final o Companion;
    public static final enum SearchTarget Table;

    private static final SearchTarget[] $values() [...] // Inlined contents

    static {
        SearchTarget.All = new SearchTarget("All", 0);
        SearchTarget.Cafe = new SearchTarget("Cafe", 1);
        SearchTarget.Table = new SearchTarget("Table", 2);
        SearchTarget[] arr_searchTarget = {SearchTarget.All, SearchTarget.Cafe, SearchTarget.Table};
        SearchTarget.$VALUES = arr_searchTarget;
        A.checkNotNullParameter(arr_searchTarget, "entries");
        SearchTarget.$ENTRIES = new EnumEntriesList(arr_searchTarget);
        SearchTarget.Companion = new o(null);
        SearchTarget.CREATOR = new p();
    }

    private SearchTarget(String s, int v) {
        super(s, v);
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public static a getEntries() {
        return SearchTarget.$ENTRIES;
    }

    public final IntegratedNameSearchFilter.SearchTarget toName() {
        switch(q.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                return IntegratedNameSearchFilter.SearchTarget.All;
            }
            case 2: {
                return IntegratedNameSearchFilter.SearchTarget.Cafe;
            }
            case 3: {
                return IntegratedNameSearchFilter.SearchTarget.Table;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final IntegratedPostSearchFilter.SearchTarget toPost() {
        switch(q.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                return IntegratedPostSearchFilter.SearchTarget.All;
            }
            case 2: {
                return IntegratedPostSearchFilter.SearchTarget.Cafe;
            }
            case 3: {
                return IntegratedPostSearchFilter.SearchTarget.Table;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static SearchTarget valueOf(String s) {
        return (SearchTarget)Enum.valueOf(SearchTarget.class, s);
    }

    public static SearchTarget[] values() {
        return (SearchTarget[])SearchTarget.$VALUES.clone();
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeString(this.name());
    }
}

