package net.daum.android.cafe.model.chat;

import android.text.Html;
import android.text.Spanned;
import java.io.Serializable;

public class ChatInfo implements Serializable {
    private boolean blockCafe;
    private boolean blockUser;
    private String cafeProfileImg;
    private boolean checked;
    private boolean editCheckBoxVisible;
    private String grpcode;
    private String grpid;
    private String grpname;
    private Spanned htmlTargetNickname;
    private String imgurl;
    private Message lastMsg;
    private long lastMsgid;
    private long lastReadMsgid;
    private String leaveyn;
    private String msgUnavailableReason;
    private String nickname;
    private String pushyn;
    private long startMsgid;
    private boolean targetBlockCafe;
    private String targetImgurl;
    private long targetLastReadMsgid;
    private String targetNickname;
    private String targetUserid;
    protected ChatInfoType type;
    private int unreadMsgCnt;
    private String userid;

    public ChatInfo() {
        super();
        this.userid = "";
        this.grpid = "";
        this.grpname = "";
        this.imgurl = "";
        this.nickname = "";
        this.cafeProfileImg = "";
        this.targetUserid = "";
        this.targetImgurl = "";
        this.targetNickname = "";
        this.pushyn = "";
        this.leaveyn = "";
        this.msgUnavailableReason = "";
        this.grpcode = "";
        this.checked = false;
        this.editCheckBoxVisible = false;
        this.type = ChatInfoType.UserChat;
    }

    public String getCafeProfileImg() {
        return this.cafeProfileImg;
    }

    public boolean getChecked() {
        return this.checked;
    }

    public Boolean getEditCheckBoxVisible() {
        return Boolean.valueOf(this.editCheckBoxVisible);
    }

    public String getGrpcode() {
        return this.grpcode;
    }

    public String getGrpid() {
        return this.grpid;
    }

    public String getGrpname() {
        return this.grpname == null ? "" : this.grpname;
    }

    public Spanned getHtmlTargetNickname() {
        if(this.htmlTargetNickname == null) {
            this.htmlTargetNickname = Html.fromHtml(this.targetNickname);
        }
        return this.htmlTargetNickname;
    }

    public Message getLastMsg() {
        return this.lastMsg;
    }

    public long getLastMsgid() {
        return this.lastMsgid;
    }

    public long getLastReadMsgid() {
        return this.lastReadMsgid;
    }

    public String getMsgUnavailableReason() {
        return this.msgUnavailableReason;
    }

    public long getStartMsgid() {
        return this.startMsgid;
    }

    public String getTargetImgurl() {
        return this.targetImgurl;
    }

    public long getTargetLastReadMsgid() {
        return this.targetLastReadMsgid;
    }

    public String getTargetNickname() {
        return this.targetNickname;
    }

    public String getTargetUserid() {
        return this.targetUserid;
    }

    public ChatInfoType getType() {
        return this.type;
    }

    public int getUnreadMsgCnt() {
        return this.unreadMsgCnt;
    }

    public boolean isBlockCafe() {
        return this.blockCafe;
    }

    public boolean isBlockUser() {
        return this.blockUser;
    }

    public boolean isCafeChat() {
        return this.type == ChatInfoType.CafeChat;
    }

    public boolean isPushOff() {
        return "N".equals(this.pushyn);
    }

    public boolean isTargetBlockCafe() {
        return this.targetBlockCafe;
    }

    public void resetChecked() {
        this.setChecked(Boolean.FALSE);
    }

    public void setBlockUser(boolean z) {
        this.blockUser = z;
    }

    public void setChecked(Boolean boolean0) {
        this.checked = boolean0.booleanValue();
    }

    public void setEditCheckBoxVisible(Boolean boolean0) {
        this.editCheckBoxVisible = boolean0.booleanValue();
        this.resetChecked();
    }

    public void setGrpid(String s) {
        this.grpid = s;
    }

    public void setPushyn(boolean z) {
        this.pushyn = z ? "N" : "Y";
    }

    public void setTargetUserid(String s) {
        this.targetUserid = s;
    }

    public void setUnreadMsgCnt(int v) {
        this.unreadMsgCnt = v;
    }

    public void togglePushyn() {
        if(this.isPushOff()) {
            this.pushyn = "Y";
            return;
        }
        this.pushyn = "N";
    }

    public void updateLastMsg(Message message0) {
        this.lastMsg = message0;
    }

    public void updateLastMsgid(long v) {
        this.lastMsgid = v;
    }

    public void updateLastReadMsgid(long v) {
        this.lastReadMsgid = v;
    }

    public void updateTargetLastReadMsgid(long v) {
        this.targetLastReadMsgid = v;
    }
}

