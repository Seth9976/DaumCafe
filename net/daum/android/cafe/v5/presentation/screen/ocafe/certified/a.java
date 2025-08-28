package net.daum.android.cafe.v5.presentation.screen.ocafe.certified;

import U7.l;
import androidx.core.os.f;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.t;
import net.daum.android.cafe.v5.presentation.model.TableJoinConditionOfUser;

public final class a {
    public a(s s0) {
        super();
    }

    public final CertifiedTableCertifyFragment create(String s, String s1, TableJoinConditionOfUser tableJoinConditionOfUser0, l l0, U7.a a0) {
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(s1, "tableDescription");
        A.checkNotNullParameter(tableJoinConditionOfUser0, "tableJoinConditionOfUser");
        A.checkNotNullParameter(l0, "onCertify");
        A.checkNotNullParameter(a0, "onCancel");
        CertifiedTableCertifyFragment certifiedTableCertifyFragment0 = new CertifiedTableCertifyFragment(l0, a0);
        certifiedTableCertifyFragment0.setArguments(f.bundleOf(new Pair[]{t.to("TABLE_NAME", s), t.to("TABLE_DESCRIPTION", s1), t.to("TABLE_JOIN_CONDITION_OF_USER", tableJoinConditionOfUser0)}));
        return certifiedTableCertifyFragment0;
    }

    public final String getTAG() {
        return CertifiedTableCertifyFragment.l;
    }
}

