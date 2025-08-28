package net.daum.android.cafe.v5.presentation.screen.otable.enter;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OtableHome;
import net.daum.android.cafe.v5.presentation.model.TableJoinConditionOfUser;

public final class h extends n {
    public static final int $stable = 8;
    public final long a;
    public final String b;
    public final String c;
    public final OtableHome d;
    public final TableJoinConditionOfUser e;

    public h(long v, String s, String s1, OtableHome otableHome0, TableJoinConditionOfUser tableJoinConditionOfUser0) {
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

    public final h copy(long v, String s, String s1, OtableHome otableHome0, TableJoinConditionOfUser tableJoinConditionOfUser0) {
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(s1, "tableDescription");
        A.checkNotNullParameter(otableHome0, "otableHome");
        A.checkNotNullParameter(tableJoinConditionOfUser0, "tableJoinConditionOfUser");
        return new h(v, s, s1, otableHome0, tableJoinConditionOfUser0);
    }

    public static h copy$default(h h0, long v, String s, String s1, OtableHome otableHome0, TableJoinConditionOfUser tableJoinConditionOfUser0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = h0.a;
        }
        if((v1 & 2) != 0) {
            s = h0.b;
        }
        if((v1 & 4) != 0) {
            s1 = h0.c;
        }
        if((v1 & 8) != 0) {
            otableHome0 = h0.d;
        }
        if((v1 & 16) != 0) {
            tableJoinConditionOfUser0 = h0.e;
        }
        return h0.copy(v, s, s1, otableHome0, tableJoinConditionOfUser0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof h)) {
            return false;
        }
        if(this.a != ((h)object0).a) {
            return false;
        }
        if(!A.areEqual(this.b, ((h)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((h)object0).c)) {
            return false;
        }
        return A.areEqual(this.d, ((h)object0).d) ? A.areEqual(this.e, ((h)object0).e) : false;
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

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.enter.n
    public g toAction() {
        return new d(this.a, this.b, this.c, this.d, this.e);
    }

    @Override
    public String toString() {
        return "CanEnter(tableId=" + this.a + ", tableName=" + this.b + ", tableDescription=" + this.c + ", otableHome=" + this.d + ", tableJoinConditionOfUser=" + this.e + ")";
    }
}

