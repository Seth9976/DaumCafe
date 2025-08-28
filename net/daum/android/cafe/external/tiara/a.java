package net.daum.android.cafe.external.tiara;

import java.util.Map;
import kotlin.jvm.internal.A;

public final class a {
    public static final int $stable = 8;
    public final c a;

    public a() {
        super();
        this.a = new c(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFFFFF, null);
    }

    public final Map build() {
        return this.a.toMap();
    }

    public final a dataId(String s) {
        A.checkNotNullParameter(s, "dataId");
        c.access$setDataId$p(this.a, s);
        return this;
    }

    public final a fldId(String s) {
        A.checkNotNullParameter(s, "fldId");
        c.access$setFldId$p(this.a, s);
        return this;
    }

    public final a grpCode(String s) {
        A.checkNotNullParameter(s, "grpCode");
        c.access$setGrpCode$p(this.a, s);
        return this;
    }

    public final a popularRank(String s) {
        A.checkNotNullParameter(s, "popularRank");
        c.access$setPopularRank$p(this.a, s);
        return this;
    }

    public final a popularViewType(String s) {
        A.checkNotNullParameter(s, "popularViewType");
        c.access$setPopularViewType$p(this.a, s);
        return this;
    }

    public final a postId(String s) {
        A.checkNotNullParameter(s, "postid");
        c.access$setPostId$p(this.a, s);
        return this;
    }

    public final a receiverId(String s) {
        A.checkNotNullParameter(s, "receiverId");
        c.access$setReceiverId$p(this.a, s);
        return this;
    }

    public final a scheduleId(String s) {
        A.checkNotNullParameter(s, "scheduleId");
        c.access$setScheduleId$p(this.a, s);
        return this;
    }

    public final a senderId(String s) {
        A.checkNotNullParameter(s, "senderId");
        c.access$setSenderId$p(this.a, s);
        return this;
    }

    public final a tableId(String s) {
        A.checkNotNullParameter(s, "tableId");
        c.access$setTableId$p(this.a, s);
        return this;
    }
}

