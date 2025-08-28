package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n¢\u0006\u0004\b\u000B\u0010\fJ\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001A\u00020\bHÆ\u0003J\t\u0010\u001A\u001A\u00020\nHÆ\u0003J;\u0010\u001B\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\nHÆ\u0001J\u0013\u0010\u001C\u001A\u00020\u001D2\b\u0010\u001E\u001A\u0004\u0018\u00010\u001FHÖ\u0003J\t\u0010 \u001A\u00020!HÖ\u0001J\t\u0010\"\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/SideMenuTableModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "tableId", "", "name", "", "imageUrl", "tableType", "Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "restrictionStatusModel", "Lnet/daum/android/cafe/v5/domain/model/TableRestrictionStatusModel;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;Lnet/daum/android/cafe/v5/domain/model/TableRestrictionStatusModel;)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getImageUrl", "getTableType", "()Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "getRestrictionStatusModel", "()Lnet/daum/android/cafe/v5/domain/model/TableRestrictionStatusModel;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SideMenuTableModel implements a {
    public static final int $stable;
    private final String imageUrl;
    private final String name;
    private final TableRestrictionStatusModel restrictionStatusModel;
    private final long tableId;
    private final TableTypeModel tableType;

    public SideMenuTableModel(long v, String s, String s1, TableTypeModel tableTypeModel0, TableRestrictionStatusModel tableRestrictionStatusModel0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "imageUrl");
        A.checkNotNullParameter(tableTypeModel0, "tableType");
        A.checkNotNullParameter(tableRestrictionStatusModel0, "restrictionStatusModel");
        super();
        this.tableId = v;
        this.name = s;
        this.imageUrl = s1;
        this.tableType = tableTypeModel0;
        this.restrictionStatusModel = tableRestrictionStatusModel0;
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

    public final TableRestrictionStatusModel component5() {
        return this.restrictionStatusModel;
    }

    public final SideMenuTableModel copy(long v, String s, String s1, TableTypeModel tableTypeModel0, TableRestrictionStatusModel tableRestrictionStatusModel0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "imageUrl");
        A.checkNotNullParameter(tableTypeModel0, "tableType");
        A.checkNotNullParameter(tableRestrictionStatusModel0, "restrictionStatusModel");
        return new SideMenuTableModel(v, s, s1, tableTypeModel0, tableRestrictionStatusModel0);
    }

    public static SideMenuTableModel copy$default(SideMenuTableModel sideMenuTableModel0, long v, String s, String s1, TableTypeModel tableTypeModel0, TableRestrictionStatusModel tableRestrictionStatusModel0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = sideMenuTableModel0.tableId;
        }
        if((v1 & 2) != 0) {
            s = sideMenuTableModel0.name;
        }
        if((v1 & 4) != 0) {
            s1 = sideMenuTableModel0.imageUrl;
        }
        if((v1 & 8) != 0) {
            tableTypeModel0 = sideMenuTableModel0.tableType;
        }
        if((v1 & 16) != 0) {
            tableRestrictionStatusModel0 = sideMenuTableModel0.restrictionStatusModel;
        }
        return sideMenuTableModel0.copy(v, s, s1, tableTypeModel0, tableRestrictionStatusModel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof SideMenuTableModel)) {
            return false;
        }
        if(this.tableId != ((SideMenuTableModel)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.name, ((SideMenuTableModel)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((SideMenuTableModel)object0).imageUrl)) {
            return false;
        }
        return this.tableType == ((SideMenuTableModel)object0).tableType ? A.areEqual(this.restrictionStatusModel, ((SideMenuTableModel)object0).restrictionStatusModel) : false;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final TableRestrictionStatusModel getRestrictionStatusModel() {
        return this.restrictionStatusModel;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final TableTypeModel getTableType() {
        return this.tableType;
    }

    @Override
    public int hashCode() {
        return this.restrictionStatusModel.hashCode() + (this.tableType.hashCode() + j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.name), 0x1F, this.imageUrl)) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("SideMenuTableModel(tableId=", this.tableId, ", name=", this.name);
        stringBuilder0.append(", imageUrl=");
        stringBuilder0.append(this.imageUrl);
        stringBuilder0.append(", tableType=");
        stringBuilder0.append(this.tableType);
        stringBuilder0.append(", restrictionStatusModel=");
        stringBuilder0.append(this.restrictionStatusModel);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

