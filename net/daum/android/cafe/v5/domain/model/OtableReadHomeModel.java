package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n¢\u0006\u0004\b\u000B\u0010\fJ\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0005HÆ\u0003J\u000B\u0010\u0019\u001A\u0004\u0018\u00010\bHÆ\u0003J\u000B\u0010\u001A\u001A\u0004\u0018\u00010\nHÆ\u0003J?\u0010\u001B\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001C\u001A\u00020\u001D2\b\u0010\u001E\u001A\u0004\u0018\u00010\u001FHÖ\u0003J\t\u0010 \u001A\u00020!HÖ\u0001J\t\u0010\"\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001A\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001A\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtableReadHomeModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "tableType", "Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "tableName", "", "tableDescription", "tableHome", "Lnet/daum/android/cafe/v5/domain/model/OtableHomeModel;", "tableEntranceCondition", "Lnet/daum/android/cafe/v5/domain/model/TableEntranceConditionModel;", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/OtableHomeModel;Lnet/daum/android/cafe/v5/domain/model/TableEntranceConditionModel;)V", "getTableType", "()Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "getTableName", "()Ljava/lang/String;", "getTableDescription", "getTableHome", "()Lnet/daum/android/cafe/v5/domain/model/OtableHomeModel;", "getTableEntranceCondition", "()Lnet/daum/android/cafe/v5/domain/model/TableEntranceConditionModel;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableReadHomeModel implements a {
    public static final int $stable;
    private final String tableDescription;
    private final TableEntranceConditionModel tableEntranceCondition;
    private final OtableHomeModel tableHome;
    private final String tableName;
    private final TableTypeModel tableType;

    public OtableReadHomeModel(TableTypeModel tableTypeModel0, String s, String s1, OtableHomeModel otableHomeModel0, TableEntranceConditionModel tableEntranceConditionModel0) {
        A.checkNotNullParameter(tableTypeModel0, "tableType");
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(s1, "tableDescription");
        super();
        this.tableType = tableTypeModel0;
        this.tableName = s;
        this.tableDescription = s1;
        this.tableHome = otableHomeModel0;
        this.tableEntranceCondition = tableEntranceConditionModel0;
    }

    public final TableTypeModel component1() {
        return this.tableType;
    }

    public final String component2() {
        return this.tableName;
    }

    public final String component3() {
        return this.tableDescription;
    }

    public final OtableHomeModel component4() {
        return this.tableHome;
    }

    public final TableEntranceConditionModel component5() {
        return this.tableEntranceCondition;
    }

    public final OtableReadHomeModel copy(TableTypeModel tableTypeModel0, String s, String s1, OtableHomeModel otableHomeModel0, TableEntranceConditionModel tableEntranceConditionModel0) {
        A.checkNotNullParameter(tableTypeModel0, "tableType");
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(s1, "tableDescription");
        return new OtableReadHomeModel(tableTypeModel0, s, s1, otableHomeModel0, tableEntranceConditionModel0);
    }

    public static OtableReadHomeModel copy$default(OtableReadHomeModel otableReadHomeModel0, TableTypeModel tableTypeModel0, String s, String s1, OtableHomeModel otableHomeModel0, TableEntranceConditionModel tableEntranceConditionModel0, int v, Object object0) {
        if((v & 1) != 0) {
            tableTypeModel0 = otableReadHomeModel0.tableType;
        }
        if((v & 2) != 0) {
            s = otableReadHomeModel0.tableName;
        }
        if((v & 4) != 0) {
            s1 = otableReadHomeModel0.tableDescription;
        }
        if((v & 8) != 0) {
            otableHomeModel0 = otableReadHomeModel0.tableHome;
        }
        if((v & 16) != 0) {
            tableEntranceConditionModel0 = otableReadHomeModel0.tableEntranceCondition;
        }
        return otableReadHomeModel0.copy(tableTypeModel0, s, s1, otableHomeModel0, tableEntranceConditionModel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableReadHomeModel)) {
            return false;
        }
        if(this.tableType != ((OtableReadHomeModel)object0).tableType) {
            return false;
        }
        if(!A.areEqual(this.tableName, ((OtableReadHomeModel)object0).tableName)) {
            return false;
        }
        if(!A.areEqual(this.tableDescription, ((OtableReadHomeModel)object0).tableDescription)) {
            return false;
        }
        return A.areEqual(this.tableHome, ((OtableReadHomeModel)object0).tableHome) ? A.areEqual(this.tableEntranceCondition, ((OtableReadHomeModel)object0).tableEntranceCondition) : false;
    }

    public final String getTableDescription() {
        return this.tableDescription;
    }

    public final TableEntranceConditionModel getTableEntranceCondition() {
        return this.tableEntranceCondition;
    }

    public final OtableHomeModel getTableHome() {
        return this.tableHome;
    }

    public final String getTableName() {
        return this.tableName;
    }

    public final TableTypeModel getTableType() {
        return this.tableType;
    }

    @Override
    public int hashCode() {
        int v = j0.e(j0.e(this.tableType.hashCode() * 0x1F, 0x1F, this.tableName), 0x1F, this.tableDescription);
        int v1 = 0;
        int v2 = this.tableHome == null ? 0 : this.tableHome.hashCode();
        TableEntranceConditionModel tableEntranceConditionModel0 = this.tableEntranceCondition;
        if(tableEntranceConditionModel0 != null) {
            v1 = tableEntranceConditionModel0.hashCode();
        }
        return (v + v2) * 0x1F + v1;
    }

    @Override
    public String toString() {
        return "OtableReadHomeModel(tableType=" + this.tableType + ", tableName=" + this.tableName + ", tableDescription=" + this.tableDescription + ", tableHome=" + this.tableHome + ", tableEntranceCondition=" + this.tableEntranceCondition + ")";
    }
}

