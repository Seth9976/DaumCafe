package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001A\u00020\u000B¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0005HÆ\u0003J\t\u0010\u001A\u001A\u00020\u0005HÆ\u0003J\t\u0010\u001B\u001A\u00020\bHÆ\u0003J\u000B\u0010\u001C\u001A\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001D\u001A\u00020\u000BHÆ\u0003JG\u0010\u001E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\b2\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001A\u00020\u000BHÆ\u0001J\u0013\u0010\u001F\u001A\u00020 2\b\u0010!\u001A\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001A\u00020$HÖ\u0001J\t\u0010%\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001A\u00020\u000B¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/TableSummaryModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "tableId", "", "name", "", "imageUrl", "tableType", "Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "noticePostId", "restrictionStatus", "Lnet/daum/android/cafe/v5/domain/model/TableRestrictionStatusModel;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/TableRestrictionStatusModel;)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getImageUrl", "getTableType", "()Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "getNoticePostId", "getRestrictionStatus", "()Lnet/daum/android/cafe/v5/domain/model/TableRestrictionStatusModel;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TableSummaryModel implements a {
    public static final int $stable;
    private final String imageUrl;
    private final String name;
    private final String noticePostId;
    private final TableRestrictionStatusModel restrictionStatus;
    private final long tableId;
    private final TableTypeModel tableType;

    public TableSummaryModel(long v, String s, String s1, TableTypeModel tableTypeModel0, String s2, TableRestrictionStatusModel tableRestrictionStatusModel0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "imageUrl");
        A.checkNotNullParameter(tableTypeModel0, "tableType");
        A.checkNotNullParameter(tableRestrictionStatusModel0, "restrictionStatus");
        super();
        this.tableId = v;
        this.name = s;
        this.imageUrl = s1;
        this.tableType = tableTypeModel0;
        this.noticePostId = s2;
        this.restrictionStatus = tableRestrictionStatusModel0;
    }

    public final long component1() {
        return this.tableId;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.imageUrl;
    }

    public final TableTypeModel component4() {
        return this.tableType;
    }

    public final String component5() {
        return this.noticePostId;
    }

    public final TableRestrictionStatusModel component6() {
        return this.restrictionStatus;
    }

    public final TableSummaryModel copy(long v, String s, String s1, TableTypeModel tableTypeModel0, String s2, TableRestrictionStatusModel tableRestrictionStatusModel0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "imageUrl");
        A.checkNotNullParameter(tableTypeModel0, "tableType");
        A.checkNotNullParameter(tableRestrictionStatusModel0, "restrictionStatus");
        return new TableSummaryModel(v, s, s1, tableTypeModel0, s2, tableRestrictionStatusModel0);
    }

    public static TableSummaryModel copy$default(TableSummaryModel tableSummaryModel0, long v, String s, String s1, TableTypeModel tableTypeModel0, String s2, TableRestrictionStatusModel tableRestrictionStatusModel0, int v1, Object object0) {
        long v2 = (v1 & 1) == 0 ? v : tableSummaryModel0.tableId;
        String s3 = (v1 & 2) == 0 ? s : tableSummaryModel0.name;
        String s4 = (v1 & 4) == 0 ? s1 : tableSummaryModel0.imageUrl;
        TableTypeModel tableTypeModel1 = (v1 & 8) == 0 ? tableTypeModel0 : tableSummaryModel0.tableType;
        String s5 = (v1 & 16) == 0 ? s2 : tableSummaryModel0.noticePostId;
        return (v1 & 0x20) == 0 ? tableSummaryModel0.copy(v2, s3, s4, tableTypeModel1, s5, tableRestrictionStatusModel0) : tableSummaryModel0.copy(v2, s3, s4, tableTypeModel1, s5, tableSummaryModel0.restrictionStatus);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof TableSummaryModel)) {
            return false;
        }
        if(this.tableId != ((TableSummaryModel)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.name, ((TableSummaryModel)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((TableSummaryModel)object0).imageUrl)) {
            return false;
        }
        if(this.tableType != ((TableSummaryModel)object0).tableType) {
            return false;
        }
        return A.areEqual(this.noticePostId, ((TableSummaryModel)object0).noticePostId) ? A.areEqual(this.restrictionStatus, ((TableSummaryModel)object0).restrictionStatus) : false;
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

    public final TableRestrictionStatusModel getRestrictionStatus() {
        return this.restrictionStatus;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final TableTypeModel getTableType() {
        return this.tableType;
    }

    @Override
    public int hashCode() {
        int v = j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.name), 0x1F, this.imageUrl);
        int v1 = this.tableType.hashCode();
        return this.noticePostId == null ? this.restrictionStatus.hashCode() + (v1 + v) * 961 : this.restrictionStatus.hashCode() + ((v1 + v) * 0x1F + this.noticePostId.hashCode()) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("TableSummaryModel(tableId=", this.tableId, ", name=", this.name);
        stringBuilder0.append(", imageUrl=");
        stringBuilder0.append(this.imageUrl);
        stringBuilder0.append(", tableType=");
        stringBuilder0.append(this.tableType);
        stringBuilder0.append(", noticePostId=");
        stringBuilder0.append(this.noticePostId);
        stringBuilder0.append(", restrictionStatus=");
        stringBuilder0.append(this.restrictionStatus);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

