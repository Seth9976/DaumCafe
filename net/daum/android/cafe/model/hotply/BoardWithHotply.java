package net.daum.android.cafe.model.hotply;

import net.daum.android.cafe.model.Board;

public class BoardWithHotply extends Board {
    protected int hotplyCount;
    protected int hotplyId;

    public BoardWithHotply(Board board0) {
        super();
        this.hotplyCount = 0;
        this.hotplyId = 0;
        this.fldid = board0.getFldid();
        this.name = board0.getName();
        this.hasNewChild = board0.isHasNewChild();
        this.boardType = board0.getBoardType();
        this.display = board0.isDisplay();
        this.readPerm = board0.getReadPerm();
        this.writePerm = board0.getWritePerm();
        this.shrtcmtwPerm = board0.getShrtcmtwPerm();
        this.userid = board0.getUserid();
        this.notiyn = board0.getNotiyn();
        String s = "N";
        this.groupFoldYn = board0.isGroupFold() ? "Y" : "N";
        if(board0.hasIndent()) {
            s = "Y";
        }
        this.indentYn = s;
        this.anonymous = board0.isAnonymous();
        this.searchOpen = board0.isSearchOpen();
        this.isFavoriteFolder = board0.isFavoriteFolder();
        this.headConts = board0.getHeadConts();
        this.useArticleSearchConf = board0.isUseArticleSearchConf();
        this.fldDesc = board0.getFldDesc();
        this.status = board0.getStatus();
    }

    public int getHotplyCount() {
        return this.hotplyCount;
    }

    public int getHotplyId() {
        return this.hotplyId;
    }

    public void setHotplyCount(int v) {
        this.hotplyCount = v;
    }

    public void setHotplyId(int v) {
        this.hotplyId = v;
    }
}

