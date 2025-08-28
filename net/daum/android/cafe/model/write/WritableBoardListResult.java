package net.daum.android.cafe.model.write;

import java.util.List;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.model.RequestResult;

public class WritableBoardListResult extends RequestResult {
    private List board;
    private CafeInfo cafeInfo;
    private Member member;

    public WritableBoardListResult() {
        super();
    }

    public WritableBoardListResult(List list0, Member member0, CafeInfo cafeInfo0) {
        super();
        this.board = list0;
        this.member = member0;
        this.cafeInfo = cafeInfo0;
    }

    public List getBoard() {
        return this.board;
    }

    public CafeInfo getCafeInfo() {
        return this.cafeInfo;
    }

    public Member getMember() {
        return this.member;
    }

    public void setBoard(List list0) {
        this.board = list0;
    }

    public void setMember(Member member0) {
        this.member = member0;
    }
}

