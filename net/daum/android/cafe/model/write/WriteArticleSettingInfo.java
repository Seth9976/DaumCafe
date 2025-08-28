package net.daum.android.cafe.model.write;

import java.io.Serializable;
import net.daum.android.cafe.model.ArticleForUpdate;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.util.d0;
import net.daum.android.cafe.util.p0;
import net.daum.android.cafe.util.setting.SettingManager;

public class WriteArticleSettingInfo implements Serializable {
    private Board board;
    private boolean disableNotice;
    private boolean dragpermyn;
    private boolean guestOpen;
    private boolean hiddenyn;
    private boolean isPublicCafe;
    private boolean isUpdate;
    private Member member;
    private boolean mustreadnoti;
    private boolean nickpermyn;
    private boolean notice;
    private boolean notitype;
    private boolean scrappermyn;
    private boolean searchOpen;

    public WriteArticleSettingInfo(Board board0, Member member0) {
        super();
        this.updateSettingInfo(board0, member0);
        this.scrappermyn = SettingManager.isWriteScrapSetting();
        this.dragpermyn = SettingManager.isWriteCopySetting();
    }

    public void disableNotice() {
        this.disableNotice = true;
    }

    public Board getBoard() {
        return this.board;
    }

    public Member getMember() {
        return this.member;
    }

    // 去混淆评级： 低(30)
    private boolean isAdminOrManger() {
        return this.member.isAdmin() || this.member.getUserid().equals(this.board.getUserid()) || d0.INSTANCE.hasModifyOrDeletePerm(this.member);
    }

    public boolean isDisableNotice() {
        return this.disableNotice;
    }

    public boolean isDragpermyn() {
        return this.dragpermyn;
    }

    public boolean isGuestOpen() {
        return this.guestOpen;
    }

    public boolean isHiddenyn() {
        return this.hiddenyn;
    }

    public boolean isMustreadnoti() {
        return this.mustreadnoti;
    }

    public boolean isNickpermyn() {
        return this.nickpermyn;
    }

    // 去混淆评级： 低(20)
    public boolean isNotice() {
        return this.disableNotice ? false : this.notice;
    }

    // 去混淆评级： 低(20)
    public boolean isNotitype() {
        return this.disableNotice ? false : this.notitype;
    }

    public boolean isPublicCafe() {
        return this.isPublicCafe;
    }

    public boolean isScrappermyn() {
        return this.scrappermyn;
    }

    public boolean isSearchOpen() {
        return this.searchOpen;
    }

    public void setDragpermyn(boolean z) {
        this.dragpermyn = z;
    }

    public void setGuestOpen(boolean z) {
        this.guestOpen = z;
    }

    public void setHiddenyn(boolean z) {
        this.hiddenyn = z;
    }

    public void setIsPublicCafe(boolean z) {
        this.isPublicCafe = z;
    }

    public void setMustreadnoti(boolean z) {
        this.mustreadnoti = z;
    }

    public void setNickpermyn(boolean z) {
        this.nickpermyn = z;
    }

    public void setNotice(boolean z) {
        this.notice = z;
    }

    public void setNotitype(boolean z) {
        this.notitype = z;
    }

    public void setScrappermyn(boolean z) {
        this.scrappermyn = z;
    }

    public void setSearchOpen(boolean z) {
        this.searchOpen = z;
    }

    public void updateSettingInfo(ArticleForUpdate articleForUpdate0) {
        this.isUpdate = true;
        this.notice = articleForUpdate0.getNotice();
        this.notitype = articleForUpdate0.isNotitype();
        this.mustreadnoti = articleForUpdate0.isMustreadnoti();
        this.scrappermyn = articleForUpdate0.getScrap();
        this.dragpermyn = articleForUpdate0.getCopy();
        this.searchOpen = articleForUpdate0.isSearchopenyn();
        this.guestOpen = articleForUpdate0.isGuestopenyn();
        this.hiddenyn = articleForUpdate0.getHidden();
    }

    public void updateSettingInfo(Board board0) {
        this.board = board0;
        if(this.isUpdate) {
            return;
        }
        this.notice = false;
        this.notitype = false;
        this.mustreadnoti = false;
        this.hiddenyn = false;
        if(board0.isUseArticleSearchConf()) {
            boolean z = p0.checkReadPermissionLevel(board0, 5);
            boolean z1 = p0.checkReadPermissionLevel(board0, 22, 0x1F);
            boolean z2 = p0.checkReadPermissionLevel(board0, 0x20);
            if(z) {
                this.searchOpen = true;
                this.guestOpen = true;
                return;
            }
            if(z1) {
                this.searchOpen = true;
                this.guestOpen = false;
                return;
            }
            if(z2) {
                this.searchOpen = false;
                this.guestOpen = false;
            }
        }
        else {
            this.searchOpen = board0.isSearchOpen();
            this.guestOpen = false;
        }
    }

    public void updateSettingInfo(Board board0, Member member0) {
        this.updateSettingInfo(board0);
        this.member = member0;
    }

    public void updateSettingInfo(WriteArticleEntity writeArticleEntity0) {
        boolean z = false;
        this.notice = writeArticleEntity0.isNotice() && this.isAdminOrManger();
        this.notitype = writeArticleEntity0.isNotitype() && this.isAdminOrManger();
        if(writeArticleEntity0.isMustreadnoti() && this.isAdminOrManger()) {
            z = true;
        }
        this.mustreadnoti = z;
        this.scrappermyn = writeArticleEntity0.isScrappermyn();
        this.dragpermyn = writeArticleEntity0.isDragpermyn();
        this.searchOpen = writeArticleEntity0.isSearchOpen();
        this.guestOpen = writeArticleEntity0.isGuestOpen();
        this.hiddenyn = writeArticleEntity0.isHiddenyn();
    }
}

