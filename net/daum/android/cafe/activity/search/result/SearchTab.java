package net.daum.android.cafe.activity.search.result;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000B\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u001B\b\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\b\u0001\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u000E\u001A\u00020\u0004J\u0016\u0010\u000F\u001A\u00020\u00102\u0006\u0010\u0011\u001A\u00020\u00122\u0006\u0010\u0013\u001A\u00020\u0004R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\tj\u0002\b\u000Bj\u0002\b\fj\u0002\b\r¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/activity/search/result/SearchTab;", "Landroid/os/Parcelable;", "", "index", "", "resName", "<init>", "(Ljava/lang/String;III)V", "getIndex", "()I", "getResName", "Name", "Post", "Comment", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchTab extends Enum implements Parcelable {
    private static final a $ENTRIES;
    private static final SearchTab[] $VALUES;
    public static final Parcelable.Creator CREATOR;
    public static final enum SearchTab Comment;
    public static final enum SearchTab Name;
    public static final enum SearchTab Post;
    private final int index;
    private final int resName;

    private static final SearchTab[] $values() [...] // Inlined contents

    static {
        SearchTab.Name = new SearchTab("Name", 0, 0, Z0.Search_tab_name);
        SearchTab.Post = new SearchTab("Post", 1, 1, Z0.Search_tab_post);
        SearchTab.Comment = new SearchTab("Comment", 2, 2, Z0.comment);
        SearchTab[] arr_searchTab = {SearchTab.Name, SearchTab.Post, SearchTab.Comment};
        SearchTab.$VALUES = arr_searchTab;
        A.checkNotNullParameter(arr_searchTab, "entries");
        SearchTab.$ENTRIES = new EnumEntriesList(arr_searchTab);
        SearchTab.CREATOR = new g();
    }

    private SearchTab(String s, int v, int v1, int v2) {
        super(s, v);
        this.index = v1;
        this.resName = v2;
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public static a getEntries() {
        return SearchTab.$ENTRIES;
    }

    public final int getIndex() {
        return this.index;
    }

    public final int getResName() {
        return this.resName;
    }

    public static SearchTab valueOf(String s) {
        return (SearchTab)Enum.valueOf(SearchTab.class, s);
    }

    public static SearchTab[] values() {
        return (SearchTab[])SearchTab.$VALUES.clone();
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeString(this.name());
    }
}

