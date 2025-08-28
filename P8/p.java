package P8;

import D9.q;
import U8.m;
import android.content.Context;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.SpamReportInfo;
import net.daum.android.cafe.repository.g;
import net.daum.android.cafe.util.x0;

public final class p extends d {
    public static final int $stable;
    public static final o Companion;
    public final g a;

    static {
        p.Companion = new o(null);
        p.$stable = 8;
    }

    public p() {
        super();
        this.a = new g();
    }

    @Override  // P8.d
    public void doAction(Context context0, Comment comment0, m m0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(comment0, "comment");
        A.checkNotNullParameter(m0, "listener");
        SpamReportInfo spamReportInfo0 = m0.getSpamInfo();
        if(spamReportInfo0 == null) {
            return;
        }
        if(comment0.isMine()) {
            x0.showToast(context0, Z0.alert_report_cannot_report_my_comment);
            return;
        }
        String s = String.valueOf(comment0.seq);
        n n0 = new n(this, context0, spamReportInfo0, comment0, 0);
        q q0 = new q(3, context0, this);
        this.a.commentAvailable(spamReportInfo0.getGrpcode(), spamReportInfo0.getFldid(), spamReportInfo0.getDataId(), s, n0, q0);
    }
}

