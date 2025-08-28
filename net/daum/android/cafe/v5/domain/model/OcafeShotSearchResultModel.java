package net.daum.android.cafe.v5.domain.model;

import B.e;
import androidx.compose.animation.j0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\b\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\r¢\u0006\u0004\b\u000E\u0010\u000FJ\u000F\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000F\u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010\u001B\u001A\u00020\bHÆ\u0003J\t\u0010\u001C\u001A\u00020\bHÆ\u0003J\t\u0010\u001D\u001A\u00020\u000BHÆ\u0003J\t\u0010\u001E\u001A\u00020\rHÆ\u0003JQ\u0010\u001F\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\b2\b\b\u0002\u0010\n\u001A\u00020\u000B2\b\b\u0002\u0010\f\u001A\u00020\rHÆ\u0001J\u0013\u0010 \u001A\u00020\r2\b\u0010!\u001A\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001A\u00020\bHÖ\u0001J\t\u0010$\u001A\u00020\u000BHÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0014R\u0011\u0010\n\u001A\u00020\u000B¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001A\u00020\r¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\u0018¨\u0006%"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeShotSearchResultModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "list", "", "Lnet/daum/android/cafe/v5/domain/model/OcafeShotSearchPostModel;", "relateShots", "Lnet/daum/android/cafe/v5/domain/model/OcafeRelateShotModel;", "pageableCount", "", "totalCount", "searchCtx", "", "isMore", "", "<init>", "(Ljava/util/List;Ljava/util/List;IILjava/lang/String;Z)V", "getList", "()Ljava/util/List;", "getRelateShots", "getPageableCount", "()I", "getTotalCount", "getSearchCtx", "()Ljava/lang/String;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeShotSearchResultModel implements a {
    public static final int $stable = 8;
    private final boolean isMore;
    private final List list;
    private final int pageableCount;
    private final List relateShots;
    private final String searchCtx;
    private final int totalCount;

    public OcafeShotSearchResultModel(List list0, List list1, int v, int v1, String s, boolean z) {
        A.checkNotNullParameter(list0, "list");
        A.checkNotNullParameter(list1, "relateShots");
        A.checkNotNullParameter(s, "searchCtx");
        super();
        this.list = list0;
        this.relateShots = list1;
        this.pageableCount = v;
        this.totalCount = v1;
        this.searchCtx = s;
        this.isMore = z;
    }

    public final List component1() {
        return this.list;
    }

    public final List component2() {
        return this.relateShots;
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

    public final boolean component6() {
        return this.isMore;
    }

    public final OcafeShotSearchResultModel copy(List list0, List list1, int v, int v1, String s, boolean z) {
        A.checkNotNullParameter(list0, "list");
        A.checkNotNullParameter(list1, "relateShots");
        A.checkNotNullParameter(s, "searchCtx");
        return new OcafeShotSearchResultModel(list0, list1, v, v1, s, z);
    }

    public static OcafeShotSearchResultModel copy$default(OcafeShotSearchResultModel ocafeShotSearchResultModel0, List list0, List list1, int v, int v1, String s, boolean z, int v2, Object object0) {
        if((v2 & 1) != 0) {
            list0 = ocafeShotSearchResultModel0.list;
        }
        if((v2 & 2) != 0) {
            list1 = ocafeShotSearchResultModel0.relateShots;
        }
        if((v2 & 4) != 0) {
            v = ocafeShotSearchResultModel0.pageableCount;
        }
        if((v2 & 8) != 0) {
            v1 = ocafeShotSearchResultModel0.totalCount;
        }
        if((v2 & 16) != 0) {
            s = ocafeShotSearchResultModel0.searchCtx;
        }
        if((v2 & 0x20) != 0) {
            z = ocafeShotSearchResultModel0.isMore;
        }
        return ocafeShotSearchResultModel0.copy(list0, list1, v, v1, s, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OcafeShotSearchResultModel)) {
            return false;
        }
        if(!A.areEqual(this.list, ((OcafeShotSearchResultModel)object0).list)) {
            return false;
        }
        if(!A.areEqual(this.relateShots, ((OcafeShotSearchResultModel)object0).relateShots)) {
            return false;
        }
        if(this.pageableCount != ((OcafeShotSearchResultModel)object0).pageableCount) {
            return false;
        }
        if(this.totalCount != ((OcafeShotSearchResultModel)object0).totalCount) {
            return false;
        }
        return A.areEqual(this.searchCtx, ((OcafeShotSearchResultModel)object0).searchCtx) ? this.isMore == ((OcafeShotSearchResultModel)object0).isMore : false;
    }

    public final List getList() {
        return this.list;
    }

    public final int getPageableCount() {
        return this.pageableCount;
    }

    public final List getRelateShots() {
        return this.relateShots;
    }

    public final String getSearchCtx() {
        return this.searchCtx;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.isMore) + j0.e(j0.c(this.totalCount, j0.c(this.pageableCount, j0.i(this.relateShots, this.list.hashCode() * 0x1F, 0x1F), 0x1F), 0x1F), 0x1F, this.searchCtx);
    }

    public final boolean isMore() {
        return this.isMore;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("OcafeShotSearchResultModel(list=");
        stringBuilder0.append(this.list);
        stringBuilder0.append(", relateShots=");
        stringBuilder0.append(this.relateShots);
        stringBuilder0.append(", pageableCount=");
        e.D(stringBuilder0, this.pageableCount, ", totalCount=", this.totalCount, ", searchCtx=");
        stringBuilder0.append(this.searchCtx);
        stringBuilder0.append(", isMore=");
        stringBuilder0.append(this.isMore);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

