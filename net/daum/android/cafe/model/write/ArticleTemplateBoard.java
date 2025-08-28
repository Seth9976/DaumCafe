package net.daum.android.cafe.model.write;

import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.model.RequestResult;

public class ArticleTemplateBoard extends RequestResult {
    private BoardHasTemplate board;
    private CafeInfo cafeInfo;
    private Member member;

    public ArticleTemplateBoard() {
        super();
    }

    public BoardHasTemplate getBoard() {
        return this.board;
    }

    public CafeInfo getCafeInfo() {
        return this.cafeInfo;
    }

    public Member getMember() {
        return this.member;
    }

    public void setBoard(BoardHasTemplate boardHasTemplate0) {
        this.board = boardHasTemplate0;
    }

    public void setMember(Member member0) {
        this.member = member0;
    }
}

