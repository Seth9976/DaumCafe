package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\b\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BJ\u000F\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001A\u00020\tHÆ\u0003J7\u0010\u0017\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\b\u001A\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001A\u00020\t2\b\u0010\u0019\u001A\u0004\u0018\u00010\u001AHÖ\u0003J\t\u0010\u001B\u001A\u00020\u0006HÖ\u0001J\t\u0010\u001C\u001A\u00020\u001DHÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0007\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000FR\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012¨\u0006\u001E"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/SearchNameResultModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "list", "", "Lnet/daum/android/cafe/v5/domain/model/SearchedNameModel;", "pageableCount", "", "totalCount", "hasMore", "", "<init>", "(Ljava/util/List;IIZ)V", "getList", "()Ljava/util/List;", "getPageableCount", "()I", "getTotalCount", "getHasMore", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchNameResultModel implements a {
    public static final int $stable = 8;
    private final boolean hasMore;
    private final List list;
    private final int pageableCount;
    private final int totalCount;

    public SearchNameResultModel(List list0, int v, int v1, boolean z) {
        A.checkNotNullParameter(list0, "list");
        super();
        this.list = list0;
        this.pageableCount = v;
        this.totalCount = v1;
        this.hasMore = z;
    }

    public final List component1() {
        return this.list;
    }

    public final int component2() {
        return this.pageableCount;
    }

    public final int component3() {
        return this.totalCount;
    }

    public final boolean component4() {
        return this.hasMore;
    }

    public final SearchNameResultModel copy(List list0, int v, int v1, boolean z) {
        A.checkNotNullParameter(list0, "list");
        return new SearchNameResultModel(list0, v, v1, z);
    }

    public static SearchNameResultModel copy$default(SearchNameResultModel searchNameResultModel0, List list0, int v, int v1, boolean z, int v2, Object object0) {
        if((v2 & 1) != 0) {
            list0 = searchNameResultModel0.list;
        }
        if((v2 & 2) != 0) {
            v = searchNameResultModel0.pageableCount;
        }
        if((v2 & 4) != 0) {
            v1 = searchNameResultModel0.totalCount;
        }
        if((v2 & 8) != 0) {
            z = searchNameResultModel0.hasMore;
        }
        return searchNameResultModel0.copy(list0, v, v1, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof SearchNameResultModel)) {
            return false;
        }
        if(!A.areEqual(this.list, ((SearchNameResultModel)object0).list)) {
            return false;
        }
        if(this.pageableCount != ((SearchNameResultModel)object0).pageableCount) {
            return false;
        }
        return this.totalCount == ((SearchNameResultModel)object0).totalCount ? this.hasMore == ((SearchNameResultModel)object0).hasMore : false;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List getList() {
        return this.list;
    }

    public final int getPageableCount() {
        return this.pageableCount;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.hasMore) + j0.c(this.totalCount, j0.c(this.pageableCount, this.list.hashCode() * 0x1F, 0x1F), 0x1F);
    }

    @Override
    public String toString() {
        return "SearchNameResultModel(list=" + this.list + ", pageableCount=" + this.pageableCount + ", totalCount=" + this.totalCount + ", hasMore=" + this.hasMore + ")";
    }
}

