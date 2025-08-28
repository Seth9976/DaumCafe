package net.daum.android.cafe.v5.presentation.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel.PopularTableModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B/\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n¢\u0006\u0004\b\u000B\u0010\fJ\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001A\u00020\bHÆ\u0003J\t\u0010\u001A\u001A\u00020\nHÆ\u0003J;\u0010\u001B\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\nHÆ\u0001J\u0013\u0010\u001C\u001A\u00020\u001D2\b\u0010\u001E\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001F\u001A\u00020 HÖ\u0001J\t\u0010!\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/PopularTable;", "", "tableId", "", "name", "", "description", "image", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "tableType", "Lnet/daum/android/cafe/v5/presentation/model/TableType;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;Lnet/daum/android/cafe/v5/presentation/model/TableType;)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getDescription", "getImage", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "getTableType", "()Lnet/daum/android/cafe/v5/presentation/model/TableType;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PopularTable {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/PopularTable$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$PopularTableModel;", "Lnet/daum/android/cafe/v5/presentation/model/PopularTable;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((PopularTableModel)a0));
        }

        public PopularTable from(PopularTableModel ocafeMainHomeItemModel$PopularTableModel0) {
            A.checkNotNullParameter(ocafeMainHomeItemModel$PopularTableModel0, "model");
            return new PopularTable(ocafeMainHomeItemModel$PopularTableModel0.getTableId(), ocafeMainHomeItemModel$PopularTableModel0.getName(), ocafeMainHomeItemModel$PopularTableModel0.getDescription(), new OcafeImage(ocafeMainHomeItemModel$PopularTableModel0.getImageUrl()), TableType.Companion.from(ocafeMainHomeItemModel$PopularTableModel0.getTableType()));
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final String description;
    private final OcafeImage image;
    private final String name;
    private final long tableId;
    private final TableType tableType;

    static {
        PopularTable.Companion = new Companion(null);
        PopularTable.$stable = 8;
    }

    public PopularTable(long v, String s, String s1, OcafeImage ocafeImage0, TableType tableType0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(tableType0, "tableType");
        super();
        this.tableId = v;
        this.name = s;
        this.description = s1;
        this.image = ocafeImage0;
        this.tableType = tableType0;
    }

    public final long component1() {
        return this.tableId;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.description;
    }

    public final OcafeImage component4() {
        return this.image;
    }

    public final TableType component5() {
        return this.tableType;
    }

    public final PopularTable copy(long v, String s, String s1, OcafeImage ocafeImage0, TableType tableType0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(tableType0, "tableType");
        return new PopularTable(v, s, s1, ocafeImage0, tableType0);
    }

    public static PopularTable copy$default(PopularTable popularTable0, long v, String s, String s1, OcafeImage ocafeImage0, TableType tableType0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = popularTable0.tableId;
        }
        if((v1 & 2) != 0) {
            s = popularTable0.name;
        }
        if((v1 & 4) != 0) {
            s1 = popularTable0.description;
        }
        if((v1 & 8) != 0) {
            ocafeImage0 = popularTable0.image;
        }
        if((v1 & 16) != 0) {
            tableType0 = popularTable0.tableType;
        }
        return popularTable0.copy(v, s, s1, ocafeImage0, tableType0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PopularTable)) {
            return false;
        }
        if(this.tableId != ((PopularTable)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.name, ((PopularTable)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.description, ((PopularTable)object0).description)) {
            return false;
        }
        return A.areEqual(this.image, ((PopularTable)object0).image) ? this.tableType == ((PopularTable)object0).tableType : false;
    }

    public final String getDescription() {
        return this.description;
    }

    public final OcafeImage getImage() {
        return this.image;
    }

    public final String getName() {
        return this.name;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final TableType getTableType() {
        return this.tableType;
    }

    @Override
    public int hashCode() {
        return this.tableType.hashCode() + z.d(this.image, j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.name), 0x1F, this.description), 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("PopularTable(tableId=", this.tableId, ", name=", this.name);
        stringBuilder0.append(", description=");
        stringBuilder0.append(this.description);
        stringBuilder0.append(", image=");
        stringBuilder0.append(this.image);
        stringBuilder0.append(", tableType=");
        stringBuilder0.append(this.tableType);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

