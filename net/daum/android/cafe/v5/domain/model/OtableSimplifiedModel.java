package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b#\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u0005\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\u0006\u0010\u000F\u001A\u00020\u000E\u0012\u0006\u0010\u0010\u001A\u00020\u0003\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0012\u001A\u00020\u0013\u00A2\u0006\u0004\b\u0014\u0010\u0015J\t\u0010(\u001A\u00020\u0003H\u00C6\u0003J\t\u0010)\u001A\u00020\u0005H\u00C6\u0003J\t\u0010*\u001A\u00020\u0005H\u00C6\u0003J\t\u0010+\u001A\u00020\u0005H\u00C6\u0003J\t\u0010,\u001A\u00020\tH\u00C6\u0003J\t\u0010-\u001A\u00020\u0005H\u00C6\u0003J\t\u0010.\u001A\u00020\fH\u00C6\u0003J\t\u0010/\u001A\u00020\u000EH\u00C6\u0003J\t\u00100\u001A\u00020\u000EH\u00C6\u0003J\t\u00101\u001A\u00020\u0003H\u00C6\u0003J\u000B\u00102\u001A\u0004\u0018\u00010\u0005H\u00C6\u0003J\t\u00103\u001A\u00020\u0013H\u00C6\u0003J\u0083\u0001\u00104\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\u00052\b\b\u0002\u0010\u000B\u001A\u00020\f2\b\b\u0002\u0010\r\u001A\u00020\u000E2\b\b\u0002\u0010\u000F\u001A\u00020\u000E2\b\b\u0002\u0010\u0010\u001A\u00020\u00032\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0012\u001A\u00020\u0013H\u00C6\u0001J\u0013\u00105\u001A\u00020\u00132\b\u00106\u001A\u0004\u0018\u000107H\u00D6\u0003J\t\u00108\u001A\u00020\u000EH\u00D6\u0001J\t\u00109\u001A\u00020\u0005H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0019R\u0011\u0010\u0007\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u0019R\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001DR\u0011\u0010\n\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u0019R\u0011\u0010\u000B\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010 R\u0011\u0010\r\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\"R\u0011\u0010\u000F\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\"R\u0011\u0010\u0010\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010\u0017R\u0013\u0010\u0011\u001A\u0004\u0018\u00010\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010\u0019R\u0011\u0010\u0012\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\'\u00A8\u0006:"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtableSimplifiedModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "tableId", "", "name", "", "description", "imageUrl", "tableType", "Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "tableOptionType", "restrictionStatus", "Lnet/daum/android/cafe/v5/domain/model/TableRestrictionStatusModel;", "favoriteUserCount", "", "guestCount", "postCount", "noticePostId", "defaultImage", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/TableRestrictionStatusModel;IIJLjava/lang/String;Z)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getDescription", "getImageUrl", "getTableType", "()Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "getTableOptionType", "getRestrictionStatus", "()Lnet/daum/android/cafe/v5/domain/model/TableRestrictionStatusModel;", "getFavoriteUserCount", "()I", "getGuestCount", "getPostCount", "getNoticePostId", "getDefaultImage", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableSimplifiedModel implements a {
    public static final int $stable;
    private final boolean defaultImage;
    private final String description;
    private final int favoriteUserCount;
    private final int guestCount;
    private final String imageUrl;
    private final String name;
    private final String noticePostId;
    private final long postCount;
    private final TableRestrictionStatusModel restrictionStatus;
    private final long tableId;
    private final String tableOptionType;
    private final TableTypeModel tableType;

    public OtableSimplifiedModel(long v, String s, String s1, String s2, TableTypeModel tableTypeModel0, String s3, TableRestrictionStatusModel tableRestrictionStatusModel0, int v1, int v2, long v3, String s4, boolean z) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "imageUrl");
        A.checkNotNullParameter(tableTypeModel0, "tableType");
        A.checkNotNullParameter(s3, "tableOptionType");
        A.checkNotNullParameter(tableRestrictionStatusModel0, "restrictionStatus");
        super();
        this.tableId = v;
        this.name = s;
        this.description = s1;
        this.imageUrl = s2;
        this.tableType = tableTypeModel0;
        this.tableOptionType = s3;
        this.restrictionStatus = tableRestrictionStatusModel0;
        this.favoriteUserCount = v1;
        this.guestCount = v2;
        this.postCount = v3;
        this.noticePostId = s4;
        this.defaultImage = z;
    }

    public final long component1() {
        return this.tableId;
    }

    public final long component10() {
        return this.postCount;
    }

    public final String component11() {
        return this.noticePostId;
    }

    public final boolean component12() {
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

    public final TableRestrictionStatusModel component7() {
        return this.restrictionStatus;
    }

    public final int component8() {
        return this.favoriteUserCount;
    }

    public final int component9() {
        return this.guestCount;
    }

    public final OtableSimplifiedModel copy(long v, String s, String s1, String s2, TableTypeModel tableTypeModel0, String s3, TableRestrictionStatusModel tableRestrictionStatusModel0, int v1, int v2, long v3, String s4, boolean z) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "imageUrl");
        A.checkNotNullParameter(tableTypeModel0, "tableType");
        A.checkNotNullParameter(s3, "tableOptionType");
        A.checkNotNullParameter(tableRestrictionStatusModel0, "restrictionStatus");
        return new OtableSimplifiedModel(v, s, s1, s2, tableTypeModel0, s3, tableRestrictionStatusModel0, v1, v2, v3, s4, z);
    }

    public static OtableSimplifiedModel copy$default(OtableSimplifiedModel otableSimplifiedModel0, long v, String s, String s1, String s2, TableTypeModel tableTypeModel0, String s3, TableRestrictionStatusModel tableRestrictionStatusModel0, int v1, int v2, long v3, String s4, boolean z, int v4, Object object0) {
        long v5 = (v4 & 1) == 0 ? v : otableSimplifiedModel0.tableId;
        String s5 = (v4 & 2) == 0 ? s : otableSimplifiedModel0.name;
        String s6 = (v4 & 4) == 0 ? s1 : otableSimplifiedModel0.description;
        String s7 = (v4 & 8) == 0 ? s2 : otableSimplifiedModel0.imageUrl;
        TableTypeModel tableTypeModel1 = (v4 & 16) == 0 ? tableTypeModel0 : otableSimplifiedModel0.tableType;
        String s8 = (v4 & 0x20) == 0 ? s3 : otableSimplifiedModel0.tableOptionType;
        TableRestrictionStatusModel tableRestrictionStatusModel1 = (v4 & 0x40) == 0 ? tableRestrictionStatusModel0 : otableSimplifiedModel0.restrictionStatus;
        int v6 = (v4 & 0x80) == 0 ? v1 : otableSimplifiedModel0.favoriteUserCount;
        int v7 = (v4 & 0x100) == 0 ? v2 : otableSimplifiedModel0.guestCount;
        long v8 = (v4 & 0x200) == 0 ? v3 : otableSimplifiedModel0.postCount;
        String s9 = (v4 & 0x400) == 0 ? s4 : otableSimplifiedModel0.noticePostId;
        return (v4 & 0x800) == 0 ? otableSimplifiedModel0.copy(v5, s5, s6, s7, tableTypeModel1, s8, tableRestrictionStatusModel1, v6, v7, v8, s9, z) : otableSimplifiedModel0.copy(v5, s5, s6, s7, tableTypeModel1, s8, tableRestrictionStatusModel1, v6, v7, v8, s9, otableSimplifiedModel0.defaultImage);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableSimplifiedModel)) {
            return false;
        }
        if(this.tableId != ((OtableSimplifiedModel)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.name, ((OtableSimplifiedModel)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.description, ((OtableSimplifiedModel)object0).description)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((OtableSimplifiedModel)object0).imageUrl)) {
            return false;
        }
        if(this.tableType != ((OtableSimplifiedModel)object0).tableType) {
            return false;
        }
        if(!A.areEqual(this.tableOptionType, ((OtableSimplifiedModel)object0).tableOptionType)) {
            return false;
        }
        if(!A.areEqual(this.restrictionStatus, ((OtableSimplifiedModel)object0).restrictionStatus)) {
            return false;
        }
        if(this.favoriteUserCount != ((OtableSimplifiedModel)object0).favoriteUserCount) {
            return false;
        }
        if(this.guestCount != ((OtableSimplifiedModel)object0).guestCount) {
            return false;
        }
        if(this.postCount != ((OtableSimplifiedModel)object0).postCount) {
            return false;
        }
        return A.areEqual(this.noticePostId, ((OtableSimplifiedModel)object0).noticePostId) ? this.defaultImage == ((OtableSimplifiedModel)object0).defaultImage : false;
    }

    public final boolean getDefaultImage() {
        return this.defaultImage;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getFavoriteUserCount() {
        return this.favoriteUserCount;
    }

    public final int getGuestCount() {
        return this.guestCount;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNoticePostId() {
        return this.noticePostId;
    }

    public final long getPostCount() {
        return this.postCount;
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

    @Override
    public int hashCode() {
        int v = androidx.compose.ui.contentcapture.a.c(j0.c(this.guestCount, j0.c(this.favoriteUserCount, (this.restrictionStatus.hashCode() + j0.e((this.tableType.hashCode() + j0.e(j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.name), 0x1F, this.description), 0x1F, this.imageUrl)) * 0x1F, 0x1F, this.tableOptionType)) * 0x1F, 0x1F), 0x1F), 0x1F, this.postCount);
        return this.noticePostId == null ? Boolean.hashCode(this.defaultImage) + v * 0x1F : Boolean.hashCode(this.defaultImage) + (v + this.noticePostId.hashCode()) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("OtableSimplifiedModel(tableId=", this.tableId, ", name=", this.name);
        z.z(stringBuilder0, ", description=", this.description, ", imageUrl=", this.imageUrl);
        stringBuilder0.append(", tableType=");
        stringBuilder0.append(this.tableType);
        stringBuilder0.append(", tableOptionType=");
        stringBuilder0.append(this.tableOptionType);
        stringBuilder0.append(", restrictionStatus=");
        stringBuilder0.append(this.restrictionStatus);
        stringBuilder0.append(", favoriteUserCount=");
        stringBuilder0.append(this.favoriteUserCount);
        stringBuilder0.append(", guestCount=");
        stringBuilder0.append(this.guestCount);
        stringBuilder0.append(", postCount=");
        stringBuilder0.append(this.postCount);
        stringBuilder0.append(", noticePostId=");
        stringBuilder0.append(this.noticePostId);
        stringBuilder0.append(", defaultImage=");
        stringBuilder0.append(this.defaultImage);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

