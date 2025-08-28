package net.daum.android.cafe.v5.presentation.screen.ocafe.certified;

import U7.a;
import U7.l;
import androidx.core.os.f;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.t;
import net.daum.android.cafe.v5.presentation.model.TableJoinConditionOfUser;

public final class g {
    public g(s s0) {
        super();
    }

    public final CertifiedTableEnterFragment create(String s, String s1, TableJoinConditionOfUser tableJoinConditionOfUser0, boolean z, l l0, a a0) {
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(s1, "tableDescription");
        A.checkNotNullParameter(tableJoinConditionOfUser0, "tableJoinConditionOfUser");
        A.checkNotNullParameter(l0, "onEnter");
        A.checkNotNullParameter(a0, "onCancel");
        CertifiedTableEnterFragment certifiedTableEnterFragment0 = new CertifiedTableEnterFragment(l0, a0);
        certifiedTableEnterFragment0.setArguments(f.bundleOf(new Pair[]{t.to("TABLE_NAME", s), t.to("TABLE_DESCRIPTION", s1), t.to("TABLE_JOIN_CONDITION_OF_USER", tableJoinConditionOfUser0), t.to("CAN_ENTER", Boolean.valueOf(z))}));
        return certifiedTableEnterFragment0;
    }

    public final String getTAG() {
        return CertifiedTableEnterFragment.l;
    }
}

