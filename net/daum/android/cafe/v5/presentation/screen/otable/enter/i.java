package net.daum.android.cafe.v5.presentation.screen.otable.enter;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.TableJoinConditionOfUser;

public final class i extends n {
    public static final int $stable;
    public final String a;
    public final String b;
    public final TableJoinConditionOfUser c;

    public i(String s, String s1, TableJoinConditionOfUser tableJoinConditionOfUser0) {
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(s1, "tableDescription");
        A.checkNotNullParameter(tableJoinConditionOfUser0, "tableJoinConditionOfUser");
        super(null);
        this.a = s;
        this.b = s1;
        this.c = tableJoinConditionOfUser0;
    }

    public final String component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final TableJoinConditionOfUser component3() {
        return this.c;
    }

    public final i copy(String s, String s1, TableJoinConditionOfUser tableJoinConditionOfUser0) {
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(s1, "tableDescription");
        A.checkNotNullParameter(tableJoinConditionOfUser0, "tableJoinConditionOfUser");
        return new i(s, s1, tableJoinConditionOfUser0);
    }

    public static i copy$default(i i0, String s, String s1, TableJoinConditionOfUser tableJoinConditionOfUser0, int v, Object object0) {
        if((v & 1) != 0) {
            s = i0.a;
        }
        if((v & 2) != 0) {
            s1 = i0.b;
        }
        if((v & 4) != 0) {
            tableJoinConditionOfUser0 = i0.c;
        }
        return i0.copy(s, s1, tableJoinConditionOfUser0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof i)) {
            return false;
        }
        if(!A.areEqual(this.a, ((i)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((i)object0).b) ? A.areEqual(this.c, ((i)object0).c) : false;
    }

    public final String getTableDescription() {
        return this.b;
    }

    public final TableJoinConditionOfUser getTableJoinConditionOfUser() {
        return this.c;
    }

    public final String getTableName() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + j0.e(this.a.hashCode() * 0x1F, 0x1F, this.b);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.enter.n
    public g toAction() {
        return new e(this.a, this.b, this.c);
    }

    @Override
    public String toString() {
        return "CanNotEnter(tableName=" + this.a + ", tableDescription=" + this.b + ", tableJoinConditionOfUser=" + this.c + ")";
    }
}

