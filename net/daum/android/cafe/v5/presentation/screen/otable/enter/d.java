package net.daum.android.cafe.v5.presentation.screen.otable.enter;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OtableHome;
import net.daum.android.cafe.v5.presentation.model.TableJoinConditionOfUser;

public final class d extends g {
    public static final int $stable = 8;
    public final long a;
    public final String b;
    public final String c;
    public final OtableHome d;
    public final TableJoinConditionOfUser e;

    public d(long v, String s, String s1, OtableHome otableHome0, TableJoinConditionOfUser tableJoinConditionOfUser0) {
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(s1, "tableDescription");
        A.checkNotNullParameter(otableHome0, "otableHome");
        A.checkNotNullParameter(tableJoinConditionOfUser0, "tableJoinConditionOfUser");
        super(null);
        this.a = v;
        this.b = s;
        this.c = s1;
        this.d = otableHome0;
        this.e = tableJoinConditionOfUser0;
    }

    public final long component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final String component3() {
        return this.c;
    }

    public final OtableHome component4() {
        return this.d;
    }

    public final TableJoinConditionOfUser component5() {
        return this.e;
    }

    public final d copy(long v, String s, String s1, OtableHome otableHome0, TableJoinConditionOfUser tableJoinConditionOfUser0) {
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(s1, "tableDescription");
        A.checkNotNullParameter(otableHome0, "otableHome");
        A.checkNotNullParameter(tableJoinConditionOfUser0, "tableJoinConditionOfUser");
        return new d(v, s, s1, otableHome0, tableJoinConditionOfUser0);
    }

    public static d copy$default(d d0, long v, String s, String s1, OtableHome otableHome0, TableJoinConditionOfUser tableJoinConditionOfUser0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = d0.a;
        }
        if((v1 & 2) != 0) {
            s = d0.b;
        }
        if((v1 & 4) != 0) {
            s1 = d0.c;
        }
        if((v1 & 8) != 0) {
            otableHome0 = d0.d;
        }
        if((v1 & 16) != 0) {
            tableJoinConditionOfUser0 = d0.e;
        }
        return d0.copy(v, s, s1, otableHome0, tableJoinConditionOfUser0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof d)) {
            return false;
        }
        if(this.a != ((d)object0).a) {
            return false;
        }
        if(!A.areEqual(this.b, ((d)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((d)object0).c)) {
            return false;
        }
        return A.areEqual(this.d, ((d)object0).d) ? A.areEqual(this.e, ((d)object0).e) : false;
    }

    public final OtableHome getOtableHome() {
        return this.d;
    }

    public final String getTableDescription() {
        return this.c;
    }

    public final long getTableId() {
        return this.a;
    }

    public final TableJoinConditionOfUser getTableJoinConditionOfUser() {
        return this.e;
    }

    public final String getTableName() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.e.hashCode() + (this.d.hashCode() + j0.e(j0.e(Long.hashCode(this.a) * 0x1F, 0x1F, this.b), 0x1F, this.c)) * 0x1F;
    }

    @Override
    public String toString() {
        return "ShowCanEnterDialog(tableId=" + this.a + ", tableName=" + this.b + ", tableDescription=" + this.c + ", otableHome=" + this.d + ", tableJoinConditionOfUser=" + this.e + ")";
    }
}

