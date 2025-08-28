package net.daum.android.cafe.activity.comment;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.SpamReportInfo;

public final class d0 extends k0 {
    public static final int $stable = 8;
    public final Comment a;
    public final SpamReportInfo b;

    public d0(Comment comment0, SpamReportInfo spamReportInfo0) {
        A.checkNotNullParameter(comment0, "comment");
        A.checkNotNullParameter(spamReportInfo0, "spamReportInfo");
        super(null);
        this.a = comment0;
        this.b = spamReportInfo0;
    }

    public final Comment component1() {
        return this.a;
    }

    public final SpamReportInfo component2() {
        return this.b;
    }

    public final d0 copy(Comment comment0, SpamReportInfo spamReportInfo0) {
        A.checkNotNullParameter(comment0, "comment");
        A.checkNotNullParameter(spamReportInfo0, "spamReportInfo");
        return new d0(comment0, spamReportInfo0);
    }

    public static d0 copy$default(d0 d00, Comment comment0, SpamReportInfo spamReportInfo0, int v, Object object0) {
        if((v & 1) != 0) {
            comment0 = d00.a;
        }
        if((v & 2) != 0) {
            spamReportInfo0 = d00.b;
        }
        return d00.copy(comment0, spamReportInfo0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof d0)) {
            return false;
        }
        return A.areEqual(this.a, ((d0)object0).a) ? A.areEqual(this.b, ((d0)object0).b) : false;
    }

    public final Comment getComment() {
        return this.a;
    }

    public final SpamReportInfo getSpamReportInfo() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "ShowSpamReport(comment=" + this.a + ", spamReportInfo=" + this.b + ")";
    }
}

