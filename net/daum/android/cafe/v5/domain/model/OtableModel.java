package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u0005\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001A\u00020\u0003\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\u0006\u0010\u0010\u001A\u00020\u000F\u0012\u0006\u0010\u0011\u001A\u00020\u0012\u0012\u0006\u0010\u0013\u001A\u00020\u0014\u0012\u0006\u0010\u0015\u001A\u00020\u0016\u0012\u0006\u0010\u0017\u001A\u00020\u0016\u0012\u0006\u0010\u0018\u001A\u00020\u0019\u0012\u0006\u0010\u001A\u001A\u00020\u0016\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\t\u00106\u001A\u00020\u0003H\u00C6\u0003J\t\u00107\u001A\u00020\u0005H\u00C6\u0003J\t\u00108\u001A\u00020\u0005H\u00C6\u0003J\t\u00109\u001A\u00020\u0005H\u00C6\u0003J\t\u0010:\u001A\u00020\tH\u00C6\u0003J\t\u0010;\u001A\u00020\u0005H\u00C6\u0003J\u000B\u0010<\u001A\u0004\u0018\u00010\fH\u00C6\u0003J\t\u0010=\u001A\u00020\u0003H\u00C6\u0003J\t\u0010>\u001A\u00020\u000FH\u00C6\u0003J\t\u0010?\u001A\u00020\u000FH\u00C6\u0003J\t\u0010@\u001A\u00020\u0012H\u00C6\u0003J\t\u0010A\u001A\u00020\u0014H\u00C6\u0003J\t\u0010B\u001A\u00020\u0016H\u00C6\u0003J\t\u0010C\u001A\u00020\u0016H\u00C6\u0003J\t\u0010D\u001A\u00020\u0019H\u00C6\u0003J\t\u0010E\u001A\u00020\u0016H\u00C6\u0003J\u00AB\u0001\u0010F\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\u00052\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001A\u00020\u00032\b\b\u0002\u0010\u000E\u001A\u00020\u000F2\b\b\u0002\u0010\u0010\u001A\u00020\u000F2\b\b\u0002\u0010\u0011\u001A\u00020\u00122\b\b\u0002\u0010\u0013\u001A\u00020\u00142\b\b\u0002\u0010\u0015\u001A\u00020\u00162\b\b\u0002\u0010\u0017\u001A\u00020\u00162\b\b\u0002\u0010\u0018\u001A\u00020\u00192\b\b\u0002\u0010\u001A\u001A\u00020\u0016H\u00C6\u0001J\u0013\u0010G\u001A\u00020\u00162\b\u0010H\u001A\u0004\u0018\u00010IH\u00D6\u0003J\t\u0010J\u001A\u00020\u000FH\u00D6\u0001J\t\u0010K\u001A\u00020\u0005H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001ER\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010 R\u0011\u0010\u0006\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010 R\u0011\u0010\u0007\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010 R\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010$R\u0011\u0010\n\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010 R\u0013\u0010\u000B\u001A\u0004\u0018\u00010\f\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\'R\u0011\u0010\r\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010\u001ER\u0011\u0010\u000E\u001A\u00020\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010*R\u0011\u0010\u0010\u001A\u00020\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b+\u0010*R\u0011\u0010\u0011\u001A\u00020\u0012\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010-R\u0011\u0010\u0013\u001A\u00020\u0014\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010/R\u0011\u0010\u0015\u001A\u00020\u0016\u00A2\u0006\b\n\u0000\u001A\u0004\b0\u00101R\u0011\u0010\u0017\u001A\u00020\u0016\u00A2\u0006\b\n\u0000\u001A\u0004\b2\u00101R\u0011\u0010\u0018\u001A\u00020\u0019\u00A2\u0006\b\n\u0000\u001A\u0004\b3\u00104R\u0011\u0010\u001A\u001A\u00020\u0016\u00A2\u0006\b\n\u0000\u001A\u0004\b5\u00101\u00A8\u0006L"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtableModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "tableId", "", "name", "", "description", "imageUrl", "tableType", "Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "tableOptionType", "joinCondition", "Lnet/daum/android/cafe/v5/domain/model/JoinConditionModel;", "totalPostCount", "favoriteCount", "", "guestCount", "creator", "Lnet/daum/android/cafe/v5/domain/model/OtableCreatorModel;", "createdAt", "Ljava/time/OffsetDateTime;", "closeable", "", "modifiable", "restrictionStatus", "Lnet/daum/android/cafe/v5/domain/model/TableRestrictionStatusModel;", "defaultImage", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/JoinConditionModel;JIILnet/daum/android/cafe/v5/domain/model/OtableCreatorModel;Ljava/time/OffsetDateTime;ZZLnet/daum/android/cafe/v5/domain/model/TableRestrictionStatusModel;Z)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getDescription", "getImageUrl", "getTableType", "()Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "getTableOptionType", "getJoinCondition", "()Lnet/daum/android/cafe/v5/domain/model/JoinConditionModel;", "getTotalPostCount", "getFavoriteCount", "()I", "getGuestCount", "getCreator", "()Lnet/daum/android/cafe/v5/domain/model/OtableCreatorModel;", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getCloseable", "()Z", "getModifiable", "getRestrictionStatus", "()Lnet/daum/android/cafe/v5/domain/model/TableRestrictionStatusModel;", "getDefaultImage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableModel implements a {
    public static final int $stable = 8;
    private final boolean closeable;
    private final OffsetDateTime createdAt;
    private final OtableCreatorModel creator;
    private final boolean defaultImage;
    private final String description;
    private final int favoriteCount;
    private final int guestCount;
    private final String imageUrl;
    private final JoinConditionModel joinCondition;
    private final boolean modifiable;
    private final String name;
    private final TableRestrictionStatusModel restrictionStatus;
    private final long tableId;
    private final String tableOptionType;
    private final TableTypeModel tableType;
    private final long totalPostCount;

    public OtableModel(long v, String s, String s1, String s2, TableTypeModel tableTypeModel0, String s3, JoinConditionModel joinConditionModel0, long v1, int v2, int v3, OtableCreatorModel otableCreatorModel0, OffsetDateTime offsetDateTime0, boolean z, boolean z1, TableRestrictionStatusModel tableRestrictionStatusModel0, boolean z2) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "imageUrl");
        A.checkNotNullParameter(tableTypeModel0, "tableType");
        A.checkNotNullParameter(s3, "tableOptionType");
        A.checkNotNullParameter(otableCreatorModel0, "creator");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(tableRestrictionStatusModel0, "restrictionStatus");
        super();
        this.tableId = v;
        this.name = s;
        this.description = s1;
        this.imageUrl = s2;
        this.tableType = tableTypeModel0;
        this.tableOptionType = s3;
        this.joinCondition = joinConditionModel0;
        this.totalPostCount = v1;
        this.favoriteCount = v2;
        this.guestCount = v3;
        this.creator = otableCreatorModel0;
        this.createdAt = offsetDateTime0;
        this.closeable = z;
        this.modifiable = z1;
        this.restrictionStatus = tableRestrictionStatusModel0;
        this.defaultImage = z2;
    }

    public final long component1() {
        return this.tableId;
    }

    public final int component10() {
        return this.guestCount;
    }

    public final OtableCreatorModel component11() {
        return this.creator;
    }

    public final OffsetDateTime component12() {
        return this.createdAt;
    }

    public final boolean component13() {
        return this.closeable;
    }

    public final boolean component14() {
        return this.modifiable;
    }

    public final TableRestrictionStatusModel component15() {
        return this.restrictionStatus;
    }

    public final boolean component16() {
        return this.defaultImage;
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

    public final String component6() {
        return this.tableOptionType;
    }

    public final JoinConditionModel component7() {
        return this.joinCondition;
    }

    public final long component8() {
        return this.totalPostCount;
    }

    public final int component9() {
        return this.favoriteCount;
    }

    public final OtableModel copy(long v, String s, String s1, String s2, TableTypeModel tableTypeModel0, String s3, JoinConditionModel joinConditionModel0, long v1, int v2, int v3, OtableCreatorModel otableCreatorModel0, OffsetDateTime offsetDateTime0, boolean z, boolean z1, TableRestrictionStatusModel tableRestrictionStatusModel0, boolean z2) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "imageUrl");
        A.checkNotNullParameter(tableTypeModel0, "tableType");
        A.checkNotNullParameter(s3, "tableOptionType");
        A.checkNotNullParameter(otableCreatorModel0, "creator");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(tableRestrictionStatusModel0, "restrictionStatus");
        return new OtableModel(v, s, s1, s2, tableTypeModel0, s3, joinConditionModel0, v1, v2, v3, otableCreatorModel0, offsetDateTime0, z, z1, tableRestrictionStatusModel0, z2);
    }

    public static OtableModel copy$default(OtableModel otableModel0, long v, String s, String s1, String s2, TableTypeModel tableTypeModel0, String s3, JoinConditionModel joinConditionModel0, long v1, int v2, int v3, OtableCreatorModel otableCreatorModel0, OffsetDateTime offsetDateTime0, boolean z, boolean z1, TableRestrictionStatusModel tableRestrictionStatusModel0, boolean z2, int v4, Object object0) {
        long v5 = (v4 & 1) == 0 ? v : otableModel0.tableId;
        String s4 = (v4 & 2) == 0 ? s : otableModel0.name;
        String s5 = (v4 & 4) == 0 ? s1 : otableModel0.description;
        String s6 = (v4 & 8) == 0 ? s2 : otableModel0.imageUrl;
        TableTypeModel tableTypeModel1 = (v4 & 16) == 0 ? tableTypeModel0 : otableModel0.tableType;
        String s7 = (v4 & 0x20) == 0 ? s3 : otableModel0.tableOptionType;
        JoinConditionModel joinConditionModel1 = (v4 & 0x40) == 0 ? joinConditionModel0 : otableModel0.joinCondition;
        long v6 = (v4 & 0x80) == 0 ? v1 : otableModel0.totalPostCount;
        int v7 = (v4 & 0x100) == 0 ? v2 : otableModel0.favoriteCount;
        int v8 = (v4 & 0x200) == 0 ? v3 : otableModel0.guestCount;
        OtableCreatorModel otableCreatorModel1 = (v4 & 0x400) == 0 ? otableCreatorModel0 : otableModel0.creator;
        OffsetDateTime offsetDateTime1 = (v4 & 0x800) == 0 ? offsetDateTime0 : otableModel0.createdAt;
        boolean z3 = (v4 & 0x1000) == 0 ? z : otableModel0.closeable;
        boolean z4 = (v4 & 0x2000) == 0 ? z1 : otableModel0.modifiable;
        TableRestrictionStatusModel tableRestrictionStatusModel1 = (v4 & 0x4000) == 0 ? tableRestrictionStatusModel0 : otableModel0.restrictionStatus;
        return (v4 & 0x8000) == 0 ? otableModel0.copy(v5, s4, s5, s6, tableTypeModel1, s7, joinConditionModel1, v6, v7, v8, otableCreatorModel1, offsetDateTime1, z3, z4, tableRestrictionStatusModel1, z2) : otableModel0.copy(v5, s4, s5, s6, tableTypeModel1, s7, joinConditionModel1, v6, v7, v8, otableCreatorModel1, offsetDateTime1, z3, z4, tableRestrictionStatusModel1, otableModel0.defaultImage);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableModel)) {
            return false;
        }
        if(this.tableId != ((OtableModel)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.name, ((OtableModel)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.description, ((OtableModel)object0).description)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((OtableModel)object0).imageUrl)) {
            return false;
        }
        if(this.tableType != ((OtableModel)object0).tableType) {
            return false;
        }
        if(!A.areEqual(this.tableOptionType, ((OtableModel)object0).tableOptionType)) {
            return false;
        }
        if(!A.areEqual(this.joinCondition, ((OtableModel)object0).joinCondition)) {
            return false;
        }
        if(this.totalPostCount != ((OtableModel)object0).totalPostCount) {
            return false;
        }
        if(this.favoriteCount != ((OtableModel)object0).favoriteCount) {
            return false;
        }
        if(this.guestCount != ((OtableModel)object0).guestCount) {
            return false;
        }
        if(!A.areEqual(this.creator, ((OtableModel)object0).creator)) {
            return false;
        }
        if(!A.areEqual(this.createdAt, ((OtableModel)object0).createdAt)) {
            return false;
        }
        if(this.closeable != ((OtableModel)object0).closeable) {
            return false;
        }
        if(this.modifiable != ((OtableModel)object0).modifiable) {
            return false;
        }
        return A.areEqual(this.restrictionStatus, ((OtableModel)object0).restrictionStatus) ? this.defaultImage == ((OtableModel)object0).defaultImage : false;
    }

    public final boolean getCloseable() {
        return this.closeable;
    }

    public final OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    public final OtableCreatorModel getCreator() {
        return this.creator;
    }

    public final boolean getDefaultImage() {
        return this.defaultImage;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getFavoriteCount() {
        return this.favoriteCount;
    }

    public final int getGuestCount() {
        return this.guestCount;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final JoinConditionModel getJoinCondition() {
        return this.joinCondition;
    }

    public final boolean getModifiable() {
        return this.modifiable;
    }

    public final String getName() {
        return this.name;
    }

    public final TableRestrictionStatusModel getRestrictionStatus() {
        return this.restrictionStatus;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getTableOptionType() {
        return this.tableOptionType;
    }

    public final TableTypeModel getTableType() {
        return this.tableType;
    }

    public final long getTotalPostCount() {
        return this.totalPostCount;
    }

    @Override
    public int hashCode() {
        int v = j0.e((this.tableType.hashCode() + j0.e(j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.name), 0x1F, this.description), 0x1F, this.imageUrl)) * 0x1F, 0x1F, this.tableOptionType);
        return this.joinCondition == null ? Boolean.hashCode(this.defaultImage) + (this.restrictionStatus.hashCode() + j0.f(j0.f(z.c(this.createdAt, (this.creator.hashCode() + j0.c(this.guestCount, j0.c(this.favoriteCount, androidx.compose.ui.contentcapture.a.c(v * 0x1F, 0x1F, this.totalPostCount), 0x1F), 0x1F)) * 0x1F, 0x1F), 0x1F, this.closeable), 0x1F, this.modifiable)) * 0x1F : Boolean.hashCode(this.defaultImage) + (this.restrictionStatus.hashCode() + j0.f(j0.f(z.c(this.createdAt, (this.creator.hashCode() + j0.c(this.guestCount, j0.c(this.favoriteCount, androidx.compose.ui.contentcapture.a.c((v + this.joinCondition.hashCode()) * 0x1F, 0x1F, this.totalPostCount), 0x1F), 0x1F)) * 0x1F, 0x1F), 0x1F, this.closeable), 0x1F, this.modifiable)) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("OtableModel(tableId=", this.tableId, ", name=", this.name);
        z.z(stringBuilder0, ", description=", this.description, ", imageUrl=", this.imageUrl);
        stringBuilder0.append(", tableType=");
        stringBuilder0.append(this.tableType);
        stringBuilder0.append(", tableOptionType=");
        stringBuilder0.append(this.tableOptionType);
        stringBuilder0.append(", joinCondition=");
        stringBuilder0.append(this.joinCondition);
        stringBuilder0.append(", totalPostCount=");
        stringBuilder0.append(this.totalPostCount);
        stringBuilder0.append(", favoriteCount=");
        stringBuilder0.append(this.favoriteCount);
        stringBuilder0.append(", guestCount=");
        stringBuilder0.append(this.guestCount);
        stringBuilder0.append(", creator=");
        stringBuilder0.append(this.creator);
        stringBuilder0.append(", createdAt=");
        stringBuilder0.append(this.createdAt);
        stringBuilder0.append(", closeable=");
        stringBuilder0.append(this.closeable);
        stringBuilder0.append(", modifiable=");
        stringBuilder0.append(this.modifiable);
        stringBuilder0.append(", restrictionStatus=");
        stringBuilder0.append(this.restrictionStatus);
        stringBuilder0.append(", defaultImage=");
        stringBuilder0.append(this.defaultImage);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

