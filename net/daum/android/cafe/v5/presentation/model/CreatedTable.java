package net.daum.android.cafe.v5.presentation.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.CreatedTableModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001F\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 32\u00020\u0001:\u00013BS\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u0003\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\b\u0010\r\u001A\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000E\u001A\u00020\u000F\u0012\u0006\u0010\u0010\u001A\u00020\u0011\u00A2\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001A\u00020\u0003H\u00C6\u0003J\t\u0010%\u001A\u00020\u0005H\u00C6\u0003J\t\u0010&\u001A\u00020\u0007H\u00C6\u0003J\t\u0010\'\u001A\u00020\tH\u00C6\u0003J\t\u0010(\u001A\u00020\u0003H\u00C6\u0003J\t\u0010)\u001A\u00020\fH\u00C6\u0003J\u000B\u0010*\u001A\u0004\u0018\u00010\fH\u00C6\u0003J\t\u0010+\u001A\u00020\u000FH\u00C6\u0003J\t\u0010,\u001A\u00020\u0011H\u00C6\u0003Je\u0010-\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\u00032\b\b\u0002\u0010\u000B\u001A\u00020\f2\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000E\u001A\u00020\u000F2\b\b\u0002\u0010\u0010\u001A\u00020\u0011H\u00C6\u0001J\u0013\u0010.\u001A\u00020\u000F2\b\u0010/\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003J\t\u00100\u001A\u000201H\u00D6\u0001J\t\u00102\u001A\u00020\u0005H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u0011\u0010\n\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u0015R\u0011\u0010\u000B\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001ER\u0013\u0010\r\u001A\u0004\u0018\u00010\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u001ER\u0011\u0010\u000E\u001A\u00020\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010!R\u0011\u0010\u0010\u001A\u00020\u0011\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010#\u00A8\u00064"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/CreatedTable;", "", "tableId", "", "name", "", "image", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "tableType", "Lnet/daum/android/cafe/v5/presentation/model/TableType;", "favoriteCount", "createdAt", "Ljava/time/OffsetDateTime;", "newPostAt", "existNewPost", "", "restrictionStatus", "Lnet/daum/android/cafe/v5/presentation/model/TableRestrictionStatus;", "<init>", "(JLjava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;Lnet/daum/android/cafe/v5/presentation/model/TableType;JLjava/time/OffsetDateTime;Ljava/time/OffsetDateTime;ZLnet/daum/android/cafe/v5/presentation/model/TableRestrictionStatus;)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getImage", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "getTableType", "()Lnet/daum/android/cafe/v5/presentation/model/TableType;", "getFavoriteCount", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getNewPostAt", "getExistNewPost", "()Z", "getRestrictionStatus", "()Lnet/daum/android/cafe/v5/presentation/model/TableRestrictionStatus;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CreatedTable {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/CreatedTable$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/CreatedTableModel;", "Lnet/daum/android/cafe/v5/presentation/model/CreatedTable;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((CreatedTableModel)a0));
        }

        public CreatedTable from(CreatedTableModel createdTableModel0) {
            A.checkNotNullParameter(createdTableModel0, "model");
            return new CreatedTable(createdTableModel0.getTableId(), createdTableModel0.getName(), new OcafeImage(createdTableModel0.getImageUrl()), TableType.Companion.from(createdTableModel0.getTableType()), createdTableModel0.getFavoriteCount(), createdTableModel0.getCreatedAt(), createdTableModel0.getNewPostAt(), createdTableModel0.getExistNewPost(), TableRestrictionStatus.Companion.from(createdTableModel0.getRestrictionStatus()));
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final OffsetDateTime createdAt;
    private final boolean existNewPost;
    private final long favoriteCount;
    private final OcafeImage image;
    private final String name;
    private final OffsetDateTime newPostAt;
    private final TableRestrictionStatus restrictionStatus;
    private final long tableId;
    private final TableType tableType;

    static {
        CreatedTable.Companion = new Companion(null);
        CreatedTable.$stable = 8;
    }

    public CreatedTable(long v, String s, OcafeImage ocafeImage0, TableType tableType0, long v1, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, boolean z, TableRestrictionStatus tableRestrictionStatus0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(tableType0, "tableType");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(tableRestrictionStatus0, "restrictionStatus");
        super();
        this.tableId = v;
        this.name = s;
        this.image = ocafeImage0;
        this.tableType = tableType0;
        this.favoriteCount = v1;
        this.createdAt = offsetDateTime0;
        this.newPostAt = offsetDateTime1;
        this.existNewPost = z;
        this.restrictionStatus = tableRestrictionStatus0;
    }

    public CreatedTable(long v, String s, OcafeImage ocafeImage0, TableType tableType0, long v1, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, boolean z, TableRestrictionStatus tableRestrictionStatus0, int v2, s s1) {
        this(v, s, ocafeImage0, tableType0, v1, offsetDateTime0, offsetDateTime1, ((v2 & 0x80) == 0 ? z : false), tableRestrictionStatus0);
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
        return this.tableType;
    }

    public final long component5() {
        return this.favoriteCount;
    }

    public final OffsetDateTime component6() {
        return this.createdAt;
    }

    public final OffsetDateTime component7() {
        return this.newPostAt;
    }

    public final boolean component8() {
        return this.existNewPost;
    }

    public final TableRestrictionStatus component9() {
        return this.restrictionStatus;
    }

    public final CreatedTable copy(long v, String s, OcafeImage ocafeImage0, TableType tableType0, long v1, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, boolean z, TableRestrictionStatus tableRestrictionStatus0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(tableType0, "tableType");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(tableRestrictionStatus0, "restrictionStatus");
        return new CreatedTable(v, s, ocafeImage0, tableType0, v1, offsetDateTime0, offsetDateTime1, z, tableRestrictionStatus0);
    }

    public static CreatedTable copy$default(CreatedTable createdTable0, long v, String s, OcafeImage ocafeImage0, TableType tableType0, long v1, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, boolean z, TableRestrictionStatus tableRestrictionStatus0, int v2, Object object0) {
        long v3 = (v2 & 1) == 0 ? v : createdTable0.tableId;
        String s1 = (v2 & 2) == 0 ? s : createdTable0.name;
        OcafeImage ocafeImage1 = (v2 & 4) == 0 ? ocafeImage0 : createdTable0.image;
        TableType tableType1 = (v2 & 8) == 0 ? tableType0 : createdTable0.tableType;
        long v4 = (v2 & 16) == 0 ? v1 : createdTable0.favoriteCount;
        OffsetDateTime offsetDateTime2 = (v2 & 0x20) == 0 ? offsetDateTime0 : createdTable0.createdAt;
        OffsetDateTime offsetDateTime3 = (v2 & 0x40) == 0 ? offsetDateTime1 : createdTable0.newPostAt;
        boolean z1 = (v2 & 0x80) == 0 ? z : createdTable0.existNewPost;
        return (v2 & 0x100) == 0 ? createdTable0.copy(v3, s1, ocafeImage1, tableType1, v4, offsetDateTime2, offsetDateTime3, z1, tableRestrictionStatus0) : createdTable0.copy(v3, s1, ocafeImage1, tableType1, v4, offsetDateTime2, offsetDateTime3, z1, createdTable0.restrictionStatus);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof CreatedTable)) {
            return false;
        }
        if(this.tableId != ((CreatedTable)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.name, ((CreatedTable)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.image, ((CreatedTable)object0).image)) {
            return false;
        }
        if(this.tableType != ((CreatedTable)object0).tableType) {
            return false;
        }
        if(this.favoriteCount != ((CreatedTable)object0).favoriteCount) {
            return false;
        }
        if(!A.areEqual(this.createdAt, ((CreatedTable)object0).createdAt)) {
            return false;
        }
        if(!A.areEqual(this.newPostAt, ((CreatedTable)object0).newPostAt)) {
            return false;
        }
        return this.existNewPost == ((CreatedTable)object0).existNewPost ? A.areEqual(this.restrictionStatus, ((CreatedTable)object0).restrictionStatus) : false;
    }

    public final OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    public final boolean getExistNewPost() {
        return this.existNewPost;
    }

    public final long getFavoriteCount() {
        return this.favoriteCount;
    }

    public final OcafeImage getImage() {
        return this.image;
    }

    public final String getName() {
        return this.name;
    }

    public final OffsetDateTime getNewPostAt() {
        return this.newPostAt;
    }

    public final TableRestrictionStatus getRestrictionStatus() {
        return this.restrictionStatus;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final TableType getTableType() {
        return this.tableType;
    }

    @Override
    public int hashCode() {
        int v = z.c(this.createdAt, androidx.compose.ui.contentcapture.a.c((this.tableType.hashCode() + z.d(this.image, j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.name), 0x1F)) * 0x1F, 0x1F, this.favoriteCount), 0x1F);
        return this.newPostAt == null ? this.restrictionStatus.hashCode() + j0.f(v * 0x1F, 0x1F, this.existNewPost) : this.restrictionStatus.hashCode() + j0.f((v + this.newPostAt.hashCode()) * 0x1F, 0x1F, this.existNewPost);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("CreatedTable(tableId=", this.tableId, ", name=", this.name);
        stringBuilder0.append(", image=");
        stringBuilder0.append(this.image);
        stringBuilder0.append(", tableType=");
        stringBuilder0.append(this.tableType);
        stringBuilder0.append(", favoriteCount=");
        stringBuilder0.append(this.favoriteCount);
        stringBuilder0.append(", createdAt=");
        stringBuilder0.append(this.createdAt);
        stringBuilder0.append(", newPostAt=");
        stringBuilder0.append(this.newPostAt);
        stringBuilder0.append(", existNewPost=");
        stringBuilder0.append(this.existNewPost);
        stringBuilder0.append(", restrictionStatus=");
        stringBuilder0.append(this.restrictionStatus);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

