package net.daum.android.cafe.activity.write.article.data.dto;

import net.daum.android.cafe.model.Addfiles;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.model.ScrapSource;
import net.daum.android.cafe.util.d0;

public class ArticleForModify extends RequestResult {
    public Addfiles addfiles;
    public String bbsdepth;
    public Board board;
    public CafeInfo cafeInfo;
    public boolean copy;
    public int dataid;
    public String editorCdm;
    public String fldid;
    public String fldname;
    public boolean guest;
    public boolean guestopenyn;
    public String headCont;
    public boolean hidden;
    public Member member;
    public boolean mustreadnoti;
    public Boolean nameBold;
    public String nameColor;
    public boolean notice;
    public String notitype;
    public int parid;
    public String plainTextOfName;
    public boolean scrap;
    private ScrapSource scrapSource;
    public boolean searchopenyn;
    public String userid;
    public String username;

    public ArticleForModify() {
        super();
    }

    public boolean isAdmin() {
        return this.member.isAdmin();
    }

    public boolean isHomeNotice() {
        return "H".equals(this.notitype);
    }

    // 去混淆评级： 低(20)
    public boolean isManagerOrAdmin() {
        return this.isManger() || this.isAdmin();
    }

    public boolean isManger() {
        return this.member.getUserid().equals(this.board.getUserid());
    }

    // 去混淆评级： 低(20)
    public boolean isMine() {
        return this.member == null ? false : this.member.getUserid().equals(this.userid);
    }

    // 去混淆评级： 低(30)
    public boolean isNotMineButManagerOrAdmin() {
        return !this.isMine() && (this.isAdmin() || this.isManger());
    }

    // 去混淆评级： 低(20)
    public boolean isNotMineButMasterMemberHasModifyPermmision() {
        return !this.isMine() && d0.INSTANCE.hasModifyPerm(this.member);
    }

    public Boolean isReply() {
        return this.parid <= 0 ? false : true;
    }

    public boolean isScrapped() {
        return this.scrapSource != null;
    }
}

