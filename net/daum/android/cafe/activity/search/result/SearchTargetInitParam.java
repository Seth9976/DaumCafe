package net.daum.android.cafe.activity.search.result;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.search.SearchTarget;
import net.daum.android.cafe.activity.search.result.post.IntegratedPostSearchFilter.SortOrder;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\f\r\u000EB\u001B\b\u0004\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001A\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B\u0082\u0001\u0003\u000F\u0010\u0011¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/activity/search/result/SearchTargetInitParam;", "Landroid/os/Parcelable;", "searchTab", "Lnet/daum/android/cafe/activity/search/result/SearchTab;", "searchTarget", "Lnet/daum/android/cafe/activity/search/SearchTarget;", "<init>", "(Lnet/daum/android/cafe/activity/search/result/SearchTab;Lnet/daum/android/cafe/activity/search/SearchTarget;)V", "getSearchTab", "()Lnet/daum/android/cafe/activity/search/result/SearchTab;", "getSearchTarget", "()Lnet/daum/android/cafe/activity/search/SearchTarget;", "Name", "Post", "Comment", "Lnet/daum/android/cafe/activity/search/result/SearchTargetInitParam$Comment;", "Lnet/daum/android/cafe/activity/search/result/SearchTargetInitParam$Name;", "Lnet/daum/android/cafe/activity/search/result/SearchTargetInitParam$Post;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class SearchTargetInitParam implements Parcelable {
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001B\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001A\u00020\rJ\u0016\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u00112\u0006\u0010\u0012\u001A\u00020\rR\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u0013"}, d2 = {"Lnet/daum/android/cafe/activity/search/result/SearchTargetInitParam$Post;", "Lnet/daum/android/cafe/activity/search/result/SearchTargetInitParam;", "searchTarget", "Lnet/daum/android/cafe/activity/search/SearchTarget;", "sortType", "Lnet/daum/android/cafe/activity/search/result/post/IntegratedPostSearchFilter$SortOrder;", "<init>", "(Lnet/daum/android/cafe/activity/search/SearchTarget;Lnet/daum/android/cafe/activity/search/result/post/IntegratedPostSearchFilter$SortOrder;)V", "getSearchTarget", "()Lnet/daum/android/cafe/activity/search/SearchTarget;", "getSortType", "()Lnet/daum/android/cafe/activity/search/result/post/IntegratedPostSearchFilter$SortOrder;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Post extends SearchTargetInitParam {
        public static final int $stable;
        public static final Parcelable.Creator CREATOR;
        public final SearchTarget d;
        public final IntegratedPostSearchFilter.SortOrder e;

        static {
            Post.CREATOR = new h();
            Post.$stable = 8;
        }

        public Post() {
            this(null, null, 3, null);
        }

        public Post(SearchTarget searchTarget0, IntegratedPostSearchFilter.SortOrder integratedPostSearchFilter$SortOrder0) {
            A.checkNotNullParameter(searchTarget0, "searchTarget");
            A.checkNotNullParameter(integratedPostSearchFilter$SortOrder0, "sortType");
            super(SearchTab.Post, searchTarget0, null);
            this.d = searchTarget0;
            this.e = integratedPostSearchFilter$SortOrder0;
        }

        public Post(SearchTarget searchTarget0, IntegratedPostSearchFilter.SortOrder integratedPostSearchFilter$SortOrder0, int v, s s0) {
            if((v & 1) != 0) {
                searchTarget0 = SearchTarget.All;
            }
            if((v & 2) != 0) {
                integratedPostSearchFilter$SortOrder0 = IntegratedPostSearchFilter.SortOrder.Accuracy;
            }
            this(searchTarget0, integratedPostSearchFilter$SortOrder0);
        }

        @Override  // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override  // net.daum.android.cafe.activity.search.result.SearchTargetInitParam
        public SearchTarget getSearchTarget() {
            return this.d;
        }

        public final IntegratedPostSearchFilter.SortOrder getSortType() {
            return this.e;
        }

        @Override  // android.os.Parcelable
        public final void writeToParcel(Parcel parcel0, int v) {
            A.checkNotNullParameter(parcel0, "dest");
            this.d.writeToParcel(parcel0, v);
            this.e.writeToParcel(parcel0, v);
        }
    }

    public static final int $stable;
    public final SearchTab b;
    public final SearchTarget c;

    public SearchTargetInitParam(SearchTab searchTab0, SearchTarget searchTarget0, int v, s s0) {
        if((v & 2) != 0) {
            searchTarget0 = SearchTarget.All;
        }
        this(searchTab0, searchTarget0, null);
    }

    public SearchTargetInitParam(SearchTab searchTab0, SearchTarget searchTarget0, s s0) {
        super();
        this.b = searchTab0;
        this.c = searchTarget0;
    }

    public final SearchTab getSearchTab() {
        return this.b;
    }

    public SearchTarget getSearchTarget() {
        return this.c;
    }
}

