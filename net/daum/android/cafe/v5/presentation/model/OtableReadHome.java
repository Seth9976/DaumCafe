package net.daum.android.cafe.v5.presentation.model;

import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.OtableHomeModel;
import net.daum.android.cafe.v5.domain.model.OtableReadHomeModel;
import net.daum.android.cafe.v5.domain.model.TableEntranceConditionModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B3\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n¢\u0006\u0004\b\u000B\u0010\fJ\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0005HÆ\u0003J\u000B\u0010\u0019\u001A\u0004\u0018\u00010\bHÆ\u0003J\u000B\u0010\u001A\u001A\u0004\u0018\u00010\nHÆ\u0003J?\u0010\u001B\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001C\u001A\u00020\u001D2\b\u0010\u001E\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001F\u001A\u00020 HÖ\u0001J\t\u0010!\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001A\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001A\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableReadHome;", "", "tableType", "Lnet/daum/android/cafe/v5/presentation/model/TableType;", "tableName", "", "tableDescription", "tableHome", "Lnet/daum/android/cafe/v5/presentation/model/OtableHome;", "tableEntranceCondition", "Lnet/daum/android/cafe/v5/presentation/model/TableEntranceCondition;", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/TableType;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/OtableHome;Lnet/daum/android/cafe/v5/presentation/model/TableEntranceCondition;)V", "getTableType", "()Lnet/daum/android/cafe/v5/presentation/model/TableType;", "getTableName", "()Ljava/lang/String;", "getTableDescription", "getTableHome", "()Lnet/daum/android/cafe/v5/presentation/model/OtableHome;", "getTableEntranceCondition", "()Lnet/daum/android/cafe/v5/presentation/model/TableEntranceCondition;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableReadHome {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableReadHome$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/OtableReadHomeModel;", "Lnet/daum/android/cafe/v5/presentation/model/OtableReadHome;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((OtableReadHomeModel)a0));
        }

        public OtableReadHome from(OtableReadHomeModel otableReadHomeModel0) {
            A.checkNotNullParameter(otableReadHomeModel0, "model");
            TableType tableType0 = TableType.Companion.from(otableReadHomeModel0.getTableType());
            String s = otableReadHomeModel0.getTableName();
            String s1 = otableReadHomeModel0.getTableDescription();
            OtableHomeModel otableHomeModel0 = otableReadHomeModel0.getTableHome();
            OtableHome otableHome0 = otableHomeModel0 == null ? null : OtableHome.Companion.from(otableHomeModel0);
            TableEntranceConditionModel tableEntranceConditionModel0 = otableReadHomeModel0.getTableEntranceCondition();
            return tableEntranceConditionModel0 == null ? new OtableReadHome(tableType0, s, s1, otableHome0, null) : new OtableReadHome(tableType0, s, s1, otableHome0, TableEntranceCondition.Companion.from(tableEntranceConditionModel0));
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final String tableDescription;
    private final TableEntranceCondition tableEntranceCondition;
    private final OtableHome tableHome;
    private final String tableName;
    private final TableType tableType;

    static {
        OtableReadHome.Companion = new Companion(null);
        OtableReadHome.$stable = 8;
    }

    public OtableReadHome(TableType tableType0, String s, String s1, OtableHome otableHome0, TableEntranceCondition tableEntranceCondition0) {
        A.checkNotNullParameter(tableType0, "tableType");
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(s1, "tableDescription");
        super();
        this.tableType = tableType0;
        this.tableName = s;
        this.tableDescription = s1;
        this.tableHome = otableHome0;
        this.tableEntranceCondition = tableEntranceCondition0;
    }

    public final TableType component1() {
        return this.tableType;
    }

    public final String component2() {
        return this.tableName;
    }

    public final String component3() {
        return this.tableDescription;
    }

    public final OtableHome component4() {
        return this.tableHome;
    }

    public final TableEntranceCondition component5() {
        return this.tableEntranceCondition;
    }

    public final OtableReadHome copy(TableType tableType0, String s, String s1, OtableHome otableHome0, TableEntranceCondition tableEntranceCondition0) {
        A.checkNotNullParameter(tableType0, "tableType");
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(s1, "tableDescription");
        return new OtableReadHome(tableType0, s, s1, otableHome0, tableEntranceCondition0);
    }

    public static OtableReadHome copy$default(OtableReadHome otableReadHome0, TableType tableType0, String s, String s1, OtableHome otableHome0, TableEntranceCondition tableEntranceCondition0, int v, Object object0) {
        if((v & 1) != 0) {
            tableType0 = otableReadHome0.tableType;
        }
        if((v & 2) != 0) {
            s = otableReadHome0.tableName;
        }
        if((v & 4) != 0) {
            s1 = otableReadHome0.tableDescription;
        }
        if((v & 8) != 0) {
            otableHome0 = otableReadHome0.tableHome;
        }
        if((v & 16) != 0) {
            tableEntranceCondition0 = otableReadHome0.tableEntranceCondition;
        }
        return otableReadHome0.copy(tableType0, s, s1, otableHome0, tableEntranceCondition0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableReadHome)) {
            return false;
        }
        if(this.tableType != ((OtableReadHome)object0).tableType) {
            return false;
        }
        if(!A.areEqual(this.tableName, ((OtableReadHome)object0).tableName)) {
            return false;
        }
        if(!A.areEqual(this.tableDescription, ((OtableReadHome)object0).tableDescription)) {
            return false;
        }
        return A.areEqual(this.tableHome, ((OtableReadHome)object0).tableHome) ? A.areEqual(this.tableEntranceCondition, ((OtableReadHome)object0).tableEntranceCondition) : false;
    }

    public final String getTableDescription() {
        return this.tableDescription;
    }

    public final TableEntranceCondition getTableEntranceCondition() {
        return this.tableEntranceCondition;
    }

    public final OtableHome getTableHome() {
        return this.tableHome;
    }

    public final String getTableName() {
        return this.tableName;
    }

    public final TableType getTableType() {
        return this.tableType;
    }

    @Override
    public int hashCode() {
        int v = j0.e(j0.e(this.tableType.hashCode() * 0x1F, 0x1F, this.tableName), 0x1F, this.tableDescription);
        int v1 = 0;
        int v2 = this.tableHome == null ? 0 : this.tableHome.hashCode();
        TableEntranceCondition tableEntranceCondition0 = this.tableEntranceCondition;
        if(tableEntranceCondition0 != null) {
            v1 = tableEntranceCondition0.hashCode();
        }
        return (v + v2) * 0x1F + v1;
    }

    @Override
    public String toString() {
        return "OtableReadHome(tableType=" + this.tableType + ", tableName=" + this.tableName + ", tableDescription=" + this.tableDescription + ", tableHome=" + this.tableHome + ", tableEntranceCondition=" + this.tableEntranceCondition + ")";
    }
}

