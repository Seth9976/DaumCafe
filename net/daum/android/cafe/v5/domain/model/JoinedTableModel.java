package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u0003\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u000E\u0012\u0006\u0010\u0012\u001A\u00020\u0013\u0012\u0006\u0010\u0014\u001A\u00020\u0015\u00A2\u0006\u0004\b\u0016\u0010\u0017J\t\u0010,\u001A\u00020\u0003H\u00C6\u0003J\t\u0010-\u001A\u00020\u0005H\u00C6\u0003J\t\u0010.\u001A\u00020\u0005H\u00C6\u0003J\t\u0010/\u001A\u00020\u0005H\u00C6\u0003J\t\u00100\u001A\u00020\tH\u00C6\u0003J\t\u00101\u001A\u00020\u0003H\u00C6\u0003J\t\u00102\u001A\u00020\fH\u00C6\u0003J\t\u00103\u001A\u00020\u000EH\u00C6\u0003J\u000B\u00104\u001A\u0004\u0018\u00010\u0010H\u00C6\u0003J\u000B\u00105\u001A\u0004\u0018\u00010\u000EH\u00C6\u0003J\t\u00106\u001A\u00020\u0013H\u00C6\u0003J\t\u00107\u001A\u00020\u0015H\u00C6\u0003J\u0085\u0001\u00108\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\u00032\b\b\u0002\u0010\u000B\u001A\u00020\f2\b\b\u0002\u0010\r\u001A\u00020\u000E2\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\u000E2\b\b\u0002\u0010\u0012\u001A\u00020\u00132\b\b\u0002\u0010\u0014\u001A\u00020\u0015H\u00C6\u0001J\u0013\u00109\u001A\u00020\u00132\b\u0010:\u001A\u0004\u0018\u00010;H\u00D6\u0003J\t\u0010<\u001A\u00020\fH\u00D6\u0001J\t\u0010=\u001A\u00020\u0005H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u0011\u0010\u0006\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001BR\u0011\u0010\u0007\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001BR\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001FR\u0011\u0010\n\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u0019R\u0011\u0010\u000B\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\"R\u0011\u0010\r\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010$R\u0013\u0010\u000F\u001A\u0004\u0018\u00010\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010&R\u0013\u0010\u0011\u001A\u0004\u0018\u00010\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010$R\u0011\u0010\u0012\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010)R\u0011\u0010\u0014\u001A\u00020\u0015\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010+\u00A8\u0006>"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/JoinedTableModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "tableId", "", "name", "", "description", "imageUrl", "tableType", "Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "totalPostCount", "favoriteCount", "", "createdAt", "Ljava/time/OffsetDateTime;", "closedType", "Lnet/daum/android/cafe/v5/domain/model/TableClosedTypeModel;", "newPostAt", "existNewPost", "", "restrictionStatus", "Lnet/daum/android/cafe/v5/domain/model/TableRestrictionStatusModel;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;JILjava/time/OffsetDateTime;Lnet/daum/android/cafe/v5/domain/model/TableClosedTypeModel;Ljava/time/OffsetDateTime;ZLnet/daum/android/cafe/v5/domain/model/TableRestrictionStatusModel;)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getDescription", "getImageUrl", "getTableType", "()Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "getTotalPostCount", "getFavoriteCount", "()I", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getClosedType", "()Lnet/daum/android/cafe/v5/domain/model/TableClosedTypeModel;", "getNewPostAt", "getExistNewPost", "()Z", "getRestrictionStatus", "()Lnet/daum/android/cafe/v5/domain/model/TableRestrictionStatusModel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class JoinedTableModel implements a {
    public static final int $stable = 8;
    private final TableClosedTypeModel closedType;
    private final OffsetDateTime createdAt;
    private final String description;
    private final boolean existNewPost;
    private final int favoriteCount;
    private final String imageUrl;
    private final String name;
    private final OffsetDateTime newPostAt;
    private final TableRestrictionStatusModel restrictionStatus;
    private final long tableId;
    private final TableTypeModel tableType;
    private final long totalPostCount;

    public JoinedTableModel(long v, String s, String s1, String s2, TableTypeModel tableTypeModel0, long v1, int v2, OffsetDateTime offsetDateTime0, TableClosedTypeModel tableClosedTypeModel0, OffsetDateTime offsetDateTime1, boolean z, TableRestrictionStatusModel tableRestrictionStatusModel0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "imageUrl");
        A.checkNotNullParameter(tableTypeModel0, "tableType");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(tableRestrictionStatusModel0, "restrictionStatus");
        super();
        this.tableId = v;
        this.name = s;
        this.description = s1;
        this.imageUrl = s2;
        this.tableType = tableTypeModel0;
        this.totalPostCount = v1;
        this.favoriteCount = v2;
        this.createdAt = offsetDateTime0;
        this.closedType = tableClosedTypeModel0;
        this.newPostAt = offsetDateTime1;
        this.existNewPost = z;
        this.restrictionStatus = tableRestrictionStatusModel0;
    }

    public final long component1() {
        return this.tableId;
    }

    public final OffsetDateTime component10() {
        return this.newPostAt;
    }

    public final boolean component11() {
        return this.existNewPost;
    }

    public final TableRestrictionStatusModel component12() {
        return this.restrictionStatus;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.description;
    }

    public final String component4() {
        return this.imageUrl;
    }

    public final TableTypeModel component5() {
        return this.tableType;
    }

    public final long component6() {
        return this.totalPostCount;
    }

    public final int component7() {
        return this.favoriteCount;
    }

    public final OffsetDateTime component8() {
        return this.createdAt;
    }

    public final TableClosedTypeModel component9() {
        return this.closedType;
    }

    public final JoinedTableModel copy(long v, String s, String s1, String s2, TableTypeModel tableTypeModel0, long v1, int v2, OffsetDateTime offsetDateTime0, TableClosedTypeModel tableClosedTypeModel0, OffsetDateTime offsetDateTime1, boolean z, TableRestrictionStatusModel tableRestrictionStatusModel0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "imageUrl");
        A.checkNotNullParameter(tableTypeModel0, "tableType");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(tableRestrictionStatusModel0, "restrictionStatus");
        return new JoinedTableModel(v, s, s1, s2, tableTypeModel0, v1, v2, offsetDateTime0, tableClosedTypeModel0, offsetDateTime1, z, tableRestrictionStatusModel0);
    }

    public static JoinedTableModel copy$default(JoinedTableModel joinedTableModel0, long v, String s, String s1, String s2, TableTypeModel tableTypeModel0, long v1, int v2, OffsetDateTime offsetDateTime0, TableClosedTypeModel tableClosedTypeModel0, OffsetDateTime offsetDateTime1, boolean z, TableRestrictionStatusModel tableRestrictionStatusModel0, int v3, Object object0) {
        long v4 = (v3 & 1) == 0 ? v : joinedTableModel0.tableId;
        String s3 = (v3 & 2) == 0 ? s : joinedTableModel0.name;
        String s4 = (v3 & 4) == 0 ? s1 : joinedTableModel0.description;
        String s5 = (v3 & 8) == 0 ? s2 : joinedTableModel0.imageUrl;
        TableTypeModel tableTypeModel1 = (v3 & 16) == 0 ? tableTypeModel0 : joinedTableModel0.tableType;
        long v5 = (v3 & 0x20) == 0 ? v1 : joinedTableModel0.totalPostCount;
        int v6 = (v3 & 0x40) == 0 ? v2 : joinedTableModel0.favoriteCount;
        OffsetDateTime offsetDateTime2 = (v3 & 0x80) == 0 ? offsetDateTime0 : joinedTableModel0.createdAt;
        TableClosedTypeModel tableClosedTypeModel1 = (v3 & 0x100) == 0 ? tableClosedTypeModel0 : joinedTableModel0.closedType;
        OffsetDateTime offsetDateTime3 = (v3 & 0x200) == 0 ? offsetDateTime1 : joinedTableModel0.newPostAt;
        boolean z1 = (v3 & 0x400) == 0 ? z : joinedTableModel0.existNewPost;
        return (v3 & 0x800) == 0 ? joinedTableModel0.copy(v4, s3, s4, s5, tableTypeModel1, v5, v6, offsetDateTime2, tableClosedTypeModel1, offsetDateTime3, z1, tableRestrictionStatusModel0) : joinedTableModel0.copy(v4, s3, s4, s5, tableTypeModel1, v5, v6, offsetDateTime2, tableClosedTypeModel1, offsetDateTime3, z1, joinedTableModel0.restrictionStatus);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof JoinedTableModel)) {
            return false;
        }
        if(this.tableId != ((JoinedTableModel)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.name, ((JoinedTableModel)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.description, ((JoinedTableModel)object0).description)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((JoinedTableModel)object0).imageUrl)) {
            return false;
        }
        if(this.tableType != ((JoinedTableModel)object0).tableType) {
            return false;
        }
        if(this.totalPostCount != ((JoinedTableModel)object0).totalPostCount) {
            return false;
        }
        if(this.favoriteCount != ((JoinedTableModel)object0).favoriteCount) {
            return false;
        }
        if(!A.areEqual(this.createdAt, ((JoinedTableModel)object0).createdAt)) {
            return false;
        }
        if(this.closedType != ((JoinedTableModel)object0).closedType) {
            return false;
        }
        if(!A.areEqual(this.newPostAt, ((JoinedTableModel)object0).newPostAt)) {
            return false;
        }
        return this.existNewPost == ((JoinedTableModel)object0).existNewPost ? A.areEqual(this.restrictionStatus, ((JoinedTableModel)object0).restrictionStatus) : false;
    }

    public final TableClosedTypeModel getClosedType() {
        return this.closedType;
    }

    public final OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    public final String getDescription() {
        return this.description;
    }

    public final boolean getExistNewPost() {
        return this.existNewPost;
    }

    public final int getFavoriteCount() {
        return this.favoriteCount;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final OffsetDateTime getNewPostAt() {
        return this.newPostAt;
    }

    public final TableRestrictionStatusModel getRestrictionStatus() {
        return this.restrictionStatus;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final TableTypeModel getTableType() {
        return this.tableType;
    }

    public final long getTotalPostCount() {
        return this.totalPostCount;
    }

    @Override
    public int hashCode() {
        int v = z.c(this.createdAt, j0.c(this.favoriteCount, androidx.compose.ui.contentcapture.a.c((this.tableType.hashCode() + j0.e(j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.name), 0x1F, this.description), 0x1F, this.imageUrl)) * 0x1F, 0x1F, this.totalPostCount), 0x1F), 0x1F);
        int v1 = 0;
        int v2 = this.closedType == null ? 0 : this.closedType.hashCode();
        OffsetDateTime offsetDateTime0 = this.newPostAt;
        if(offsetDateTime0 != null) {
            v1 = offsetDateTime0.hashCode();
        }
        return this.restrictionStatus.hashCode() + j0.f(((v + v2) * 0x1F + v1) * 0x1F, 0x1F, this.existNewPost);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("JoinedTableModel(tableId=", this.tableId, ", name=", this.name);
        z.z(stringBuilder0, ", description=", this.description, ", imageUrl=", this.imageUrl);
        stringBuilder0.append(", tableType=");
        stringBuilder0.append(this.tableType);
        stringBuilder0.append(", totalPostCount=");
        stringBuilder0.append(this.totalPostCount);
        stringBuilder0.append(", favoriteCount=");
        stringBuilder0.append(this.favoriteCount);
        stringBuilder0.append(", createdAt=");
        stringBuilder0.append(this.createdAt);
        stringBuilder0.append(", closedType=");
        stringBuilder0.append(this.closedType);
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

