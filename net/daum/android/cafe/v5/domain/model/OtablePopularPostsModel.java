package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;
import net.daum.android.cafe.widget.errorlayout.d;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0005HÆ\u0003J\u000F\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\u000E\b\u0002\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001A\u00020\u00032\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001A\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001A\u00020\u001AHÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0017\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010¨\u0006\u001B"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtablePopularPostsModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "hasMore", "", "totalCount", "", "postList", "", "Lnet/daum/android/cafe/v5/domain/model/PostForListModel;", "<init>", "(ZILjava/util/List;)V", "getHasMore", "()Z", "getTotalCount", "()I", "getPostList", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtablePopularPostsModel implements a {
    public static final int $stable = 8;
    private final boolean hasMore;
    private final List postList;
    private final int totalCount;

    public OtablePopularPostsModel(boolean z, int v, List list0) {
        A.checkNotNullParameter(list0, "postList");
        super();
        this.hasMore = z;
        this.totalCount = v;
        this.postList = list0;
    }

    public final boolean component1() {
        return this.hasMore;
    }

    public final int component2() {
        return this.totalCount;
    }

    public final List component3() {
        return this.postList;
    }

    public final OtablePopularPostsModel copy(boolean z, int v, List list0) {
        A.checkNotNullParameter(list0, "postList");
        return new OtablePopularPostsModel(z, v, list0);
    }

    public static OtablePopularPostsModel copy$default(OtablePopularPostsModel otablePopularPostsModel0, boolean z, int v, List list0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            z = otablePopularPostsModel0.hasMore;
        }
        if((v1 & 2) != 0) {
            v = otablePopularPostsModel0.totalCount;
        }
        if((v1 & 4) != 0) {
            list0 = otablePopularPostsModel0.postList;
        }
        return otablePopularPostsModel0.copy(z, v, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtablePopularPostsModel)) {
            return false;
        }
        if(this.hasMore != ((OtablePopularPostsModel)object0).hasMore) {
            return false;
        }
        return this.totalCount == ((OtablePopularPostsModel)object0).totalCount ? A.areEqual(this.postList, ((OtablePopularPostsModel)object0).postList) : false;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List getPostList() {
        return this.postList;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    @Override
    public int hashCode() {
        return this.postList.hashCode() + j0.c(this.totalCount, Boolean.hashCode(this.hasMore) * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("OtablePopularPostsModel(hasMore=");
        stringBuilder0.append(this.hasMore);
        stringBuilder0.append(", totalCount=");
        stringBuilder0.append(this.totalCount);
        stringBuilder0.append(", postList=");
        return d.d(stringBuilder0, this.postList, ")");
    }
}

