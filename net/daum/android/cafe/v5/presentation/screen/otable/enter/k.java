package net.daum.android.cafe.v5.presentation.screen.otable.enter;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.presentation.model.OtableHome;
import net.daum.android.cafe.v5.presentation.model.OtableReadHome;
import net.daum.android.cafe.v5.presentation.model.TableEntranceCondition;

public final class k {
    public k(s s0) {
        super();
    }

    public final n validate(OtableReadHome otableReadHome0) {
        A.checkNotNullParameter(otableReadHome0, "otableReadHome");
        switch(j.$EnumSwitchMapping$0[otableReadHome0.getTableType().ordinal()]) {
            case 1: 
            case 2: {
                OtableHome otableHome0 = otableReadHome0.getTableHome();
                A.checkNotNull(otableHome0);
                return new l(otableHome0);
            }
            case 3: {
                TableEntranceCondition tableEntranceCondition0 = otableReadHome0.getTableEntranceCondition();
                A.checkNotNull(tableEntranceCondition0);
                if(tableEntranceCondition0.isJoinedTable()) {
                    OtableHome otableHome1 = otableReadHome0.getTableHome();
                    A.checkNotNull(otableHome1);
                    return new l(otableHome1);
                }
                if(tableEntranceCondition0.getTableJoinConditionOfUser().isGenderBirthdayCertified() && !tableEntranceCondition0.getTableJoinConditionOfUser().isGenderBirthdayMatchedAndUniversityNotCertified()) {
                    if(!tableEntranceCondition0.getCanEnter()) {
                        return new i(otableReadHome0.getTableName(), otableReadHome0.getTableDescription(), tableEntranceCondition0.getTableJoinConditionOfUser());
                    }
                    OtableHome otableHome2 = otableReadHome0.getTableHome();
                    A.checkNotNull(otableHome2);
                    return new h(tableEntranceCondition0.getTableId(), otableReadHome0.getTableName(), otableReadHome0.getTableDescription(), otableHome2, tableEntranceCondition0.getTableJoinConditionOfUser());
                }
                return new m(otableReadHome0.getTableName(), otableReadHome0.getTableDescription(), tableEntranceCondition0.getTableJoinConditionOfUser());
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

