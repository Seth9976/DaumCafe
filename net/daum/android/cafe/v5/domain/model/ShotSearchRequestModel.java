package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000B\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0013\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0007HÆ\u0003J\'\u0010\u0016\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001A\u00020\u00112\b\u0010\u0018\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001A\u00020\u0005HÖ\u0001J\t\u0010\u001A\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0010\u001A\u00020\u00118F¢\u0006\u0006\u001A\u0004\b\u0010\u0010\u0012¨\u0006\u001B"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/ShotSearchRequestModel;", "", "query", "", "page", "", "sortOrder", "Lnet/daum/android/cafe/v5/domain/model/OcafeSearchShotResultOrder;", "<init>", "(Ljava/lang/String;ILnet/daum/android/cafe/v5/domain/model/OcafeSearchShotResultOrder;)V", "getQuery", "()Ljava/lang/String;", "getPage", "()I", "getSortOrder", "()Lnet/daum/android/cafe/v5/domain/model/OcafeSearchShotResultOrder;", "isRefresh", "", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ShotSearchRequestModel {
    public static final int $stable;
    private final int page;
    private final String query;
    private final OcafeSearchShotResultOrder sortOrder;

    public ShotSearchRequestModel(String s, int v, OcafeSearchShotResultOrder ocafeSearchShotResultOrder0) {
        A.checkNotNullParameter(s, "query");
        A.checkNotNullParameter(ocafeSearchShotResultOrder0, "sortOrder");
        super();
        this.query = s;
        this.page = v;
        this.sortOrder = ocafeSearchShotResultOrder0;
    }

    public final String component1() {
        return this.query;
    }

    public final int component2() {
        return this.page;
    }

    public final OcafeSearchShotResultOrder component3() {
        return this.sortOrder;
    }

    public final ShotSearchRequestModel copy(String s, int v, OcafeSearchShotResultOrder ocafeSearchShotResultOrder0) {
        A.checkNotNullParameter(s, "query");
        A.checkNotNullParameter(ocafeSearchShotResultOrder0, "sortOrder");
        return new ShotSearchRequestModel(s, v, ocafeSearchShotResultOrder0);
    }

    public static ShotSearchRequestModel copy$default(ShotSearchRequestModel shotSearchRequestModel0, String s, int v, OcafeSearchShotResultOrder ocafeSearchShotResultOrder0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = shotSearchRequestModel0.query;
        }
        if((v1 & 2) != 0) {
            v = shotSearchRequestModel0.page;
        }
        if((v1 & 4) != 0) {
            ocafeSearchShotResultOrder0 = shotSearchRequestModel0.sortOrder;
        }
        return shotSearchRequestModel0.copy(s, v, ocafeSearchShotResultOrder0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ShotSearchRequestModel)) {
            return false;
        }
        if(!A.areEqual(this.query, ((ShotSearchRequestModel)object0).query)) {
            return false;
        }
        return this.page == ((ShotSearchRequestModel)object0).page ? this.sortOrder == ((ShotSearchRequestModel)object0).sortOrder : false;
    }

    public final int getPage() {
        return this.page;
    }

    public final String getQuery() {
        return this.query;
    }

    public final OcafeSearchShotResultOrder getSortOrder() {
        return this.sortOrder;
    }

    @Override
    public int hashCode() {
        return this.sortOrder.hashCode() + j0.c(this.page, this.query.hashCode() * 0x1F, 0x1F);
    }

    public final boolean isRefresh() {
        return this.page == 1;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.v("ShotSearchRequestModel(query=", this.page, this.query, ", page=", ", sortOrder=");
        stringBuilder0.append(this.sortOrder);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

