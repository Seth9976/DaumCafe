package net.daum.android.cafe.model;

import B.e;
import android.text.Html;
import android.text.Spanned;
import java.io.Serializable;
import net.daum.android.cafe.util.z;

public class Cafe implements Serializable {
    private int dispord;
    private boolean fancafe;
    private boolean favorite;
    private String grpcode;
    private String grpid;
    private String grpname;
    private String iconImage;
    private String memberRole;
    private boolean newflag;
    private String node;
    private Notice notice;
    private String onChatCnt;
    private String regdttm;
    private boolean sleepFlag;
    private boolean visible;

    public Cafe() {
        super();
        this.node = "";
        this.grpid = "";
        this.grpname = "";
        this.onChatCnt = "";
        this.grpcode = "";
        this.regdttm = "";
        this.notice = null;
        this.iconImage = "";
        this.favorite = false;
        this.fancafe = false;
        this.dispord = 0;
        this.memberRole = "";
        this.newflag = false;
        this.sleepFlag = false;
        this.visible = true;
    }

    public int getDispord() {
        return this.dispord;
    }

    public Spanned getEscapedGrpname() {
        return Html.fromHtml(z.escapeHtmlForOnlyLTGT(this.grpname));
    }

    public String getGrpcode() {
        return this.grpcode;
    }

    public String getGrpid() {
        return this.grpid;
    }

    public String getGrpname() {
        return this.grpname;
    }

    public String getIconImage() {
        return this.iconImage;
    }

    public String getMemberRole() {
        return this.memberRole.toUpperCase();
    }

    public String getNode() {
        return this.node;
    }

    public Notice getNotice() {
        return this.notice;
    }

    public String getRegdttm() {
        return this.regdttm;
    }

    public boolean hasCheckPlan() {
        return this.notice != null && "P".equals(this.notice.getStatus());
    }

    public boolean isChatting() {
        return !"".equals(this.onChatCnt) && ((int)Integer.valueOf(this.onChatCnt)) > 0;
    }

    public boolean isChecking() {
        return this.notice != null && "I".equals(this.notice.getStatus());
    }

    public boolean isFancafe() {
        return this.fancafe;
    }

    public boolean isFavorite() {
        return this.favorite;
    }

    public boolean isNewflag() {
        return this.newflag;
    }

    public boolean isSleeping() {
        return this.sleepFlag;
    }

    public boolean isVisible() {
        return this.visible;
    }

    public void setFavorite(boolean z) {
        this.favorite = z;
    }

    public void setGrpcode(String s) {
        this.grpcode = s;
    }

    public void setGrpid(String s) {
        this.grpid = s;
    }

    public void setGrpname(String s) {
        this.grpname = s;
    }

    public void setIconImage(String s) {
        this.iconImage = s;
    }

    public void setNode(String s) {
        this.node = s;
    }

    public void setNotice(Notice notice0) {
        this.notice = notice0;
    }

    public void setRegdttm(String s) {
        this.regdttm = s;
    }

    public void setVisible(boolean z) {
        this.visible = z;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Cafe{node=\'");
        stringBuilder0.append(this.node);
        stringBuilder0.append("\', grpid=\'");
        stringBuilder0.append(this.grpid);
        stringBuilder0.append("\', grpname=\'");
        stringBuilder0.append(this.grpname);
        stringBuilder0.append("\', onChatCnt=\'");
        stringBuilder0.append(this.onChatCnt);
        stringBuilder0.append("\', grpcode=\'");
        stringBuilder0.append(this.grpcode);
        stringBuilder0.append("\', regdttm=\'");
        stringBuilder0.append(this.regdttm);
        stringBuilder0.append("\', notice=");
        stringBuilder0.append(this.notice);
        stringBuilder0.append(", iconImage=\'");
        stringBuilder0.append(this.iconImage);
        stringBuilder0.append("\', favorite=");
        stringBuilder0.append(this.favorite);
        stringBuilder0.append(", fancafe=");
        stringBuilder0.append(this.fancafe);
        stringBuilder0.append(", dispord=");
        stringBuilder0.append(this.dispord);
        stringBuilder0.append(", memberRole=\'");
        stringBuilder0.append(this.memberRole);
        stringBuilder0.append("\', newflag=");
        stringBuilder0.append(this.newflag);
        stringBuilder0.append(", sleepFlag=");
        stringBuilder0.append(this.sleepFlag);
        stringBuilder0.append(", visible=");
        return e.s(stringBuilder0, this.visible, '}');
    }
}

