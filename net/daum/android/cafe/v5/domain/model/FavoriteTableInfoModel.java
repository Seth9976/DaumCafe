package net.daum.android.cafe.v5.domain.model;

import com.google.common.base.z;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BJ\t\u0010\u0013\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001A\u00020\tHÆ\u0003J1\u0010\u0017\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001A\u00020\t2\b\u0010\u0019\u001A\u0004\u0018\u00010\u001AHÖ\u0003J\t\u0010\u001B\u001A\u00020\u001CHÖ\u0001J\t\u0010\u001D\u001A\u00020\u001EHÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\u0012¨\u0006\u001F"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/FavoriteTableInfoModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "type", "Lnet/daum/android/cafe/v5/domain/model/FavoriteTableTypeModel;", "createdAt", "Ljava/time/OffsetDateTime;", "table", "Lnet/daum/android/cafe/v5/domain/model/TableSummaryModel;", "isExistNewPost", "", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/FavoriteTableTypeModel;Ljava/time/OffsetDateTime;Lnet/daum/android/cafe/v5/domain/model/TableSummaryModel;Z)V", "getType", "()Lnet/daum/android/cafe/v5/domain/model/FavoriteTableTypeModel;", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getTable", "()Lnet/daum/android/cafe/v5/domain/model/TableSummaryModel;", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class FavoriteTableInfoModel implements a {
    public static final int $stable = 8;
    private final OffsetDateTime createdAt;
    private final boolean isExistNewPost;
    private final TableSummaryModel table;
    private final FavoriteTableTypeModel type;

    public FavoriteTableInfoModel(FavoriteTableTypeModel favoriteTableTypeModel0, OffsetDateTime offsetDateTime0, TableSummaryModel tableSummaryModel0, boolean z) {
        A.checkNotNullParameter(favoriteTableTypeModel0, "type");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(tableSummaryModel0, "table");
        super();
        this.type = favoriteTableTypeModel0;
        this.createdAt = offsetDateTime0;
        this.table = tableSummaryModel0;
        this.isExistNewPost = z;
    }

    public final FavoriteTableTypeModel component1() {
        return this.type;
    }

    public final OffsetDateTime component2() {
        return this.createdAt;
    }

    public final TableSummaryModel component3() {
        return this.table;
    }

    public final boolean component4() {
        return this.isExistNewPost;
    }

    public final FavoriteTableInfoModel copy(FavoriteTableTypeModel favoriteTableTypeModel0, OffsetDateTime offsetDateTime0, TableSummaryModel tableSummaryModel0, boolean z) {
        A.checkNotNullParameter(favoriteTableTypeModel0, "type");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(tableSummaryModel0, "table");
        return new FavoriteTableInfoModel(favoriteTableTypeModel0, offsetDateTime0, tableSummaryModel0, z);
    }

    public static FavoriteTableInfoModel copy$default(FavoriteTableInfoModel favoriteTableInfoModel0, FavoriteTableTypeModel favoriteTableTypeModel0, OffsetDateTime offsetDateTime0, TableSummaryModel tableSummaryModel0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            favoriteTableTypeModel0 = favoriteTableInfoModel0.type;
        }
        if((v & 2) != 0) {
            offsetDateTime0 = favoriteTableInfoModel0.createdAt;
        }
        if((v & 4) != 0) {
            tableSummaryModel0 = favoriteTableInfoModel0.table;
        }
        if((v & 8) != 0) {
            z = favoriteTableInfoModel0.isExistNewPost;
        }
        return favoriteTableInfoModel0.copy(favoriteTableTypeModel0, offsetDateTime0, tableSummaryModel0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof FavoriteTableInfoModel)) {
            return false;
        }
        if(this.type != ((FavoriteTableInfoModel)object0).type) {
            return false;
        }
        if(!A.areEqual(this.createdAt, ((FavoriteTableInfoModel)object0).createdAt)) {
            return false;
        }
        return A.areEqual(this.table, ((FavoriteTableInfoModel)object0).table) ? this.isExistNewPost == ((FavoriteTableInfoModel)object0).isExistNewPost : false;
    }

    public final OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    public final TableSummaryModel getTable() {
        return this.table;
    }

    public final FavoriteTableTypeModel getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.isExistNewPost) + (this.table.hashCode() + z.c(this.createdAt, this.type.hashCode() * 0x1F, 0x1F)) * 0x1F;
    }

    public final boolean isExistNewPost() {
        return this.isExistNewPost;
    }

    @Override
    public String toString() {
        return "FavoriteTableInfoModel(type=" + this.type + ", createdAt=" + this.createdAt + ", table=" + this.table + ", isExistNewPost=" + this.isExistNewPost + ")";
    }
}

