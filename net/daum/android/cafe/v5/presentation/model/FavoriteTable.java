package net.daum.android.cafe.v5.presentation.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.TableSummaryModel;
import net.daum.android.cafe.v5.presentation.base.V;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0001%B/\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0005HÆ\u0003J\t\u0010\u001A\u001A\u00020\u0007HÆ\u0003J\t\u0010\u001B\u001A\u00020\tHÆ\u0003J\t\u0010\u001C\u001A\u00020\u000BHÆ\u0003J;\u0010\u001D\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\u000BHÆ\u0001J\u0013\u0010\u001E\u001A\u00020\u001F2\b\u0010 \u001A\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001A\u00020#HÖ\u0001J\t\u0010$\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001A\u00020\u000B¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/FavoriteTable;", "Lnet/daum/android/cafe/v5/presentation/base/OtableNameDelegator;", "tableId", "", "name", "", "image", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "type", "Lnet/daum/android/cafe/v5/presentation/model/TableType;", "restrictionStatus", "Lnet/daum/android/cafe/v5/presentation/model/TableRestrictionStatus;", "<init>", "(JLjava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;Lnet/daum/android/cafe/v5/presentation/model/TableType;Lnet/daum/android/cafe/v5/presentation/model/TableRestrictionStatus;)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getImage", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "getType", "()Lnet/daum/android/cafe/v5/presentation/model/TableType;", "getRestrictionStatus", "()Lnet/daum/android/cafe/v5/presentation/model/TableRestrictionStatus;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class FavoriteTable extends V {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/FavoriteTable$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/TableSummaryModel;", "Lnet/daum/android/cafe/v5/presentation/model/FavoriteTable;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((TableSummaryModel)a0));
        }

        public FavoriteTable from(TableSummaryModel tableSummaryModel0) {
            A.checkNotNullParameter(tableSummaryModel0, "model");
            return new FavoriteTable(tableSummaryModel0.getTableId(), tableSummaryModel0.getName(), new OcafeImage(tableSummaryModel0.getImageUrl()), TableType.Companion.from(tableSummaryModel0.getTableType()), TableRestrictionStatus.Companion.from(tableSummaryModel0.getRestrictionStatus()));
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final OcafeImage image;
    private final String name;
    private final TableRestrictionStatus restrictionStatus;
    private final long tableId;
    private final TableType type;

    static {
        FavoriteTable.Companion = new Companion(null);
    }

    public FavoriteTable(long v, String s, OcafeImage ocafeImage0, TableType tableType0, TableRestrictionStatus tableRestrictionStatus0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(tableType0, "type");
        A.checkNotNullParameter(tableRestrictionStatus0, "restrictionStatus");
        super(s, tableRestrictionStatus0);
        this.tableId = v;
        this.name = s;
        this.image = ocafeImage0;
        this.type = tableType0;
        this.restrictionStatus = tableRestrictionStatus0;
    }

    public final long component1() {
        return this.tableId;
    }

    public final String component2() {
        return this.name;
    }

    public final OcafeImage component3() {
        return this.image;
    }

    public final TableType component4() {
        return this.type;
    }

    public final TableRestrictionStatus component5() {
        return this.restrictionStatus;
    }

    public final FavoriteTable copy(long v, String s, OcafeImage ocafeImage0, TableType tableType0, TableRestrictionStatus tableRestrictionStatus0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(tableType0, "type");
        A.checkNotNullParameter(tableRestrictionStatus0, "restrictionStatus");
        return new FavoriteTable(v, s, ocafeImage0, tableType0, tableRestrictionStatus0);
    }

    public static FavoriteTable copy$default(FavoriteTable favoriteTable0, long v, String s, OcafeImage ocafeImage0, TableType tableType0, TableRestrictionStatus tableRestrictionStatus0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = favoriteTable0.tableId;
        }
        if((v1 & 2) != 0) {
            s = favoriteTable0.name;
        }
        if((v1 & 4) != 0) {
            ocafeImage0 = favoriteTable0.image;
        }
        if((v1 & 8) != 0) {
            tableType0 = favoriteTable0.type;
        }
        if((v1 & 16) != 0) {
            tableRestrictionStatus0 = favoriteTable0.restrictionStatus;
        }
        return favoriteTable0.copy(v, s, ocafeImage0, tableType0, tableRestrictionStatus0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof FavoriteTable)) {
            return false;
        }
        if(this.tableId != ((FavoriteTable)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.name, ((FavoriteTable)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.image, ((FavoriteTable)object0).image)) {
            return false;
        }
        return this.type == ((FavoriteTable)object0).type ? A.areEqual(this.restrictionStatus, ((FavoriteTable)object0).restrictionStatus) : false;
    }

    public final OcafeImage getImage() {
        return this.image;
    }

    public final String getName() {
        return this.name;
    }

    public final TableRestrictionStatus getRestrictionStatus() {
        return this.restrictionStatus;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final TableType getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        return this.restrictionStatus.hashCode() + (this.type.hashCode() + z.d(this.image, j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.name), 0x1F)) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("FavoriteTable(tableId=", this.tableId, ", name=", this.name);
        stringBuilder0.append(", image=");
        stringBuilder0.append(this.image);
        stringBuilder0.append(", type=");
        stringBuilder0.append(this.type);
        stringBuilder0.append(", restrictionStatus=");
        stringBuilder0.append(this.restrictionStatus);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

