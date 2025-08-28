package net.daum.android.cafe.model;

public class BasicInfoRequestResult extends RequestResult {
    protected Board board;
    protected CafeInfo cafeInfo;
    protected Member member;

    public BasicInfoRequestResult() {
        super();
    }

    public Board getBoard() {
        return this.board;
    }

    public CafeInfo getCafeInfo() {
        return this.cafeInfo;
    }

    public Member getMember() {
        return this.member;
    }

    public void setBoard(Board board0) {
        this.board = board0;
    }

    public void setCafeInfo(CafeInfo cafeInfo0) {
        this.cafeInfo = cafeInfo0;
    }

    public void setMember(Member member0) {
        this.member = member0;
    }
}

