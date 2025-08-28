package net.daum.android.cafe.activity.write.article.data.dto;

import kotlin.Metadata;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.model.RequestResult;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001C\u0010\u0004\u001A\u0004\u0018\u00010\u0005X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001C\u0010\n\u001A\u0004\u0018\u00010\u000BX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\f\u0010\r\"\u0004\b\u000E\u0010\u000FR\u0013\u0010\u0010\u001A\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/dto/BoardInfoWithTemplate;", "Lnet/daum/android/cafe/model/RequestResult;", "<init>", "()V", "board", "Lnet/daum/android/cafe/activity/write/article/data/dto/BoardHasCDMTemplate;", "getBoard", "()Lnet/daum/android/cafe/activity/write/article/data/dto/BoardHasCDMTemplate;", "setBoard", "(Lnet/daum/android/cafe/activity/write/article/data/dto/BoardHasCDMTemplate;)V", "member", "Lnet/daum/android/cafe/model/Member;", "getMember", "()Lnet/daum/android/cafe/model/Member;", "setMember", "(Lnet/daum/android/cafe/model/Member;)V", "cafeInfo", "Lnet/daum/android/cafe/model/CafeInfo;", "getCafeInfo", "()Lnet/daum/android/cafe/model/CafeInfo;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class BoardInfoWithTemplate extends RequestResult {
    public static final int $stable = 8;
    private BoardHasCDMTemplate board;
    private final CafeInfo cafeInfo;
    private Member member;

    public BoardInfoWithTemplate() {
        super();
    }

    public final BoardHasCDMTemplate getBoard() {
        return this.board;
    }

    public final CafeInfo getCafeInfo() {
        return this.cafeInfo;
    }

    public final Member getMember() {
        return this.member;
    }

    public final void setBoard(BoardHasCDMTemplate boardHasCDMTemplate0) {
        this.board = boardHasCDMTemplate0;
    }

    public final void setMember(Member member0) {
        this.member = member0;
    }
}

