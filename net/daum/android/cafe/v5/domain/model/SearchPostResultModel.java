package net.daum.android.cafe.v5.domain.model;

import B.e;
import androidx.compose.animation.j0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\b\u0012\u0006\u0010\n\u001A\u00020\u000B¢\u0006\u0004\b\f\u0010\rJ\u000F\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001A\u00020\bHÆ\u0003J\t\u0010\u0019\u001A\u00020\bHÆ\u0003J\t\u0010\u001A\u001A\u00020\u000BHÆ\u0003JA\u0010\u001B\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\b2\b\b\u0002\u0010\n\u001A\u00020\u000BHÆ\u0001J\u0013\u0010\u001C\u001A\u00020\u00062\b\u0010\u001D\u001A\u0004\u0018\u00010\u001EHÖ\u0003J\t\u0010\u001F\u001A\u00020\bHÖ\u0001J\t\u0010 \u001A\u00020\u000BHÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0010R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0012R\u0011\u0010\n\u001A\u00020\u000B¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/SearchPostResultModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "list", "", "Lnet/daum/android/cafe/v5/domain/model/SearchedPostModel;", "isMore", "", "pageableCount", "", "totalCount", "searchCtx", "", "<init>", "(Ljava/util/List;ZIILjava/lang/String;)V", "getList", "()Ljava/util/List;", "()Z", "getPageableCount", "()I", "getTotalCount", "getSearchCtx", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchPostResultModel implements a {
    public static final int $stable = 8;
    private final boolean isMore;
    private final List list;
    private final int pageableCount;
    private final String searchCtx;
    private final int totalCount;

    public SearchPostResultModel(List list0, boolean z, int v, int v1, String s) {
        A.checkNotNullParameter(list0, "list");
        A.checkNotNullParameter(s, "searchCtx");
        super();
        this.list = list0;
        this.isMore = z;
        this.pageableCount = v;
        this.totalCount = v1;
        this.searchCtx = s;
    }

    public final List component1() {
        return this.list;
    }

    public final boolean component2() {
        return this.isMore;
    }

    public final int component3() {
        return this.pageableCount;
    }

    public final int component4() {
        return this.totalCount;
    }

    public final String component5() {
        return this.searchCtx;
    }

    public final SearchPostResultModel copy(List list0, boolean z, int v, int v1, String s) {
        A.checkNotNullParameter(list0, "list");
        A.checkNotNullParameter(s, "searchCtx");
        return new SearchPostResultModel(list0, z, v, v1, s);
    }

    public static SearchPostResultModel copy$default(SearchPostResultModel searchPostResultModel0, List list0, boolean z, int v, int v1, String s, int v2, Object object0) {
        if((v2 & 1) != 0) {
            list0 = searchPostResultModel0.list;
        }
        if((v2 & 2) != 0) {
            z = searchPostResultModel0.isMore;
        }
        if((v2 & 4) != 0) {
            v = searchPostResultModel0.pageableCount;
        }
        if((v2 & 8) != 0) {
            v1 = searchPostResultModel0.totalCount;
        }
        if((v2 & 16) != 0) {
            s = searchPostResultModel0.searchCtx;
        }
        return searchPostResultModel0.copy(list0, z, v, v1, s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof SearchPostResultModel)) {
            return false;
        }
        if(!A.areEqual(this.list, ((SearchPostResultModel)object0).list)) {
            return false;
        }
        if(this.isMore != ((SearchPostResultModel)object0).isMore) {
            return false;
        }
        if(this.pageableCount != ((SearchPostResultModel)object0).pageableCount) {
            return false;
        }
        return this.totalCount == ((SearchPostResultModel)object0).totalCount ? A.areEqual(this.searchCtx, ((SearchPostResultModel)object0).searchCtx) : false;
    }

    public final List getList() {
        return this.list;
    }

    public final int getPageableCount() {
        return this.pageableCount;
    }

    public final String getSearchCtx() {
        return this.searchCtx;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    @Override
    public int hashCode() {
        return this.searchCtx.hashCode() + j0.c(this.totalCount, j0.c(this.pageableCount, j0.f(this.list.hashCode() * 0x1F, 0x1F, this.isMore), 0x1F), 0x1F);
    }

    public final boolean isMore() {
        return this.isMore;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("SearchPostResultModel(list=");
        stringBuilder0.append(this.list);
        stringBuilder0.append(", isMore=");
        stringBuilder0.append(this.isMore);
        stringBuilder0.append(", pageableCount=");
        e.D(stringBuilder0, this.pageableCount, ", totalCount=", this.totalCount, ", searchCtx=");
        return j0.r(stringBuilder0, this.searchCtx, ")");
    }
}

