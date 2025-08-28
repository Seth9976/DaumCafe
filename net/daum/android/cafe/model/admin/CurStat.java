package net.daum.android.cafe.model.admin;

import net.daum.android.cafe.util.z;

public class CurStat {
    private long newArticleCnt;
    private long newCommentCnt;
    private long newMemberCnt;
    String updateDt;
    private long visitMemberCnt;

    public CurStat() {
        super();
    }

    public String getNewArticleCntString() {
        return z.separateLargeNumberByComma(this.newArticleCnt);
    }

    public String getNewCommentCntString() {
        return z.separateLargeNumberByComma(this.newCommentCnt);
    }

    public String getNewMemberCntString() {
        return z.separateLargeNumberByComma(this.newMemberCnt);
    }

    public String getVisitMemberCntString() {
        return z.separateLargeNumberByComma(this.visitMemberCnt);
    }
}

