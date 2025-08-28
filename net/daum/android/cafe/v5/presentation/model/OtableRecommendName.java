package net.daum.android.cafe.v5.presentation.model;

import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.OtableRecommendNameModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0001$B5\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007\u0012\b\b\u0002\u0010\b\u001A\u00020\t\u0012\b\b\u0002\u0010\n\u001A\u00020\t¢\u0006\u0004\b\u000B\u0010\fJ\t\u0010\u0019\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001A\u001A\u00020\u0005HÆ\u0003J\t\u0010\u001B\u001A\u00020\u0007HÆ\u0003J\t\u0010\u001C\u001A\u00020\tHÆ\u0003J\t\u0010\u001D\u001A\u00020\tHÆ\u0003J;\u0010\u001E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\tHÆ\u0001J\u0013\u0010\u001F\u001A\u00020\t2\b\u0010 \u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001A\u00020\"HÖ\u0001J\t\u0010#\u001A\u00020\u0003HÖ\u0001R\u001A\u0010\u0002\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u001A\u0010\b\u001A\u00020\tX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\b\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001A\u0010\n\u001A\u00020\tX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\n\u0010\u0015\"\u0004\b\u0018\u0010\u0017¨\u0006%"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableRecommendName;", "", "name", "", "tableType", "Lnet/daum/android/cafe/v5/presentation/model/TableType;", "tableId", "", "isDuplicateTable", "", "isFirstOfRecommendTables", "<init>", "(Ljava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/TableType;JZZ)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getTableType", "()Lnet/daum/android/cafe/v5/presentation/model/TableType;", "getTableId", "()J", "()Z", "setDuplicateTable", "(Z)V", "setFirstOfRecommendTables", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableRecommendName {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableRecommendName$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/OtableRecommendNameModel;", "Lnet/daum/android/cafe/v5/presentation/model/OtableRecommendName;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((OtableRecommendNameModel)a0));
        }

        public OtableRecommendName from(OtableRecommendNameModel otableRecommendNameModel0) {
            A.checkNotNullParameter(otableRecommendNameModel0, "model");
            return new OtableRecommendName(otableRecommendNameModel0.getName(), TableType.Companion.from(otableRecommendNameModel0.getTableType()), otableRecommendNameModel0.getTableId(), false, false, 24, null);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private boolean isDuplicateTable;
    private boolean isFirstOfRecommendTables;
    private String name;
    private final long tableId;
    private final TableType tableType;

    static {
        OtableRecommendName.Companion = new Companion(null);
        OtableRecommendName.$stable = 8;
    }

    public OtableRecommendName(String s, TableType tableType0, long v, boolean z, boolean z1) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(tableType0, "tableType");
        super();
        this.name = s;
        this.tableType = tableType0;
        this.tableId = v;
        this.isDuplicateTable = z;
        this.isFirstOfRecommendTables = z1;
    }

    public OtableRecommendName(String s, TableType tableType0, long v, boolean z, boolean z1, int v1, s s1) {
        if((v1 & 4) != 0) {
            v = 0L;
        }
        this(s, tableType0, v, ((v1 & 8) == 0 ? z : false), ((v1 & 16) == 0 ? z1 : false));
    }

    public final String component1() {
        return this.name;
    }

    public final TableType component2() {
        return this.tableType;
    }

    public final long component3() {
        return this.tableId;
    }

    public final boolean component4() {
        return this.isDuplicateTable;
    }

    public final boolean component5() {
        return this.isFirstOfRecommendTables;
    }

    public final OtableRecommendName copy(String s, TableType tableType0, long v, boolean z, boolean z1) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(tableType0, "tableType");
        return new OtableRecommendName(s, tableType0, v, z, z1);
    }

    public static OtableRecommendName copy$default(OtableRecommendName otableRecommendName0, String s, TableType tableType0, long v, boolean z, boolean z1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = otableRecommendName0.name;
        }
        if((v1 & 2) != 0) {
            tableType0 = otableRecommendName0.tableType;
        }
        if((v1 & 4) != 0) {
            v = otableRecommendName0.tableId;
        }
        if((v1 & 8) != 0) {
            z = otableRecommendName0.isDuplicateTable;
        }
        if((v1 & 16) != 0) {
            z1 = otableRecommendName0.isFirstOfRecommendTables;
        }
        return otableRecommendName0.copy(s, tableType0, v, z, z1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableRecommendName)) {
            return false;
        }
        if(!A.areEqual(this.name, ((OtableRecommendName)object0).name)) {
            return false;
        }
        if(this.tableType != ((OtableRecommendName)object0).tableType) {
            return false;
        }
        if(this.tableId != ((OtableRecommendName)object0).tableId) {
            return false;
        }
        return this.isDuplicateTable == ((OtableRecommendName)object0).isDuplicateTable ? this.isFirstOfRecommendTables == ((OtableRecommendName)object0).isFirstOfRecommendTables : false;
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
        return Boolean.hashCode(this.isFirstOfRecommendTables) + j0.f(androidx.compose.ui.contentcapture.a.c((this.tableType.hashCode() + this.name.hashCode() * 0x1F) * 0x1F, 0x1F, this.tableId), 0x1F, this.isDuplicateTable);
    }

    public final boolean isDuplicateTable() {
        return this.isDuplicateTable;
    }

    public final boolean isFirstOfRecommendTables() {
        return this.isFirstOfRecommendTables;
    }

    public final void setDuplicateTable(boolean z) {
        this.isDuplicateTable = z;
    }

    public final void setFirstOfRecommendTables(boolean z) {
        this.isFirstOfRecommendTables = z;
    }

    public final void setName(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.name = s;
    }

    @Override
    public String toString() {
        return "OtableRecommendName(name=" + this.name + ", tableType=" + this.tableType + ", tableId=" + this.tableId + ", isDuplicateTable=" + this.isDuplicateTable + ", isFirstOfRecommendTables=" + this.isFirstOfRecommendTables + ")";
    }
}

