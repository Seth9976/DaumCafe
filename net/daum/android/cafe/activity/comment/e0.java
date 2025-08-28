package net.daum.android.cafe.activity.comment;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.SpamReportInfo;

public final class e0 extends k0 {
    public static final int $stable = 8;
    public final Comment a;
    public final SpamReportInfo b;

    public e0(Comment comment0, SpamReportInfo spamReportInfo0) {
        A.checkNotNullParameter(comment0, "comment");
        A.checkNotNullParameter(spamReportInfo0, "spamReportInfo");
        super(null);
        this.a = comment0;
        this.b = spamReportInfo0;
    }

    public final Comment getComment() {
        return this.a;
    }

    public final SpamReportInfo getSpamReportInfo() {
        return this.b;
    }
}

