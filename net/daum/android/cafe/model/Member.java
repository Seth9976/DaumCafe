package net.daum.android.cafe.model;

import com.google.common.base.z;
import java.io.Serializable;

public class Member implements Serializable {
    private boolean admin;
    private String daumid;
    private String followyn;
    private boolean isGroupMailReceivable;
    private MasterMember masterMember;
    private String name;
    private String nickname;
    private String rolecode;
    private String rolename;
    private static final long serialVersionUID = 0xBB7781939DF9F486L;
    private String userProfileImg;
    private String userid;

    public Member() {
        super();
        this.userid = "";
        this.name = "";
        this.rolecode = "";
        this.rolename = "";
        this.daumid = "";
        this.followyn = "";
        this.userProfileImg = "";
    }

    public void allowFollowing() {
        this.followyn = "Y";
    }

    public String getDaumid() {
        return this.daumid;
    }

    public MasterMember getMasterMember() {
        return this.masterMember;
    }

    public String getName() {
        return this.name;
    }

    public String getNickname() {
        return this.nickname;
    }

    public String getRolecode() {
        return this.rolecode;
    }

    public String getRolename() {
        return this.rolename;
    }

    public String getUserProfileImg() {
        return this.userProfileImg;
    }

    public String getUserid() {
        return this.userid;
    }

    public boolean isAdmin() {
        return this.admin && this.masterMember == null;
    }

    public boolean isAllowFollowing() {
        return "Y".equals(this.followyn);
    }

    public boolean isBoardManager() {
        return "31".equals(this.rolecode);
    }

    public boolean isDisallowFollowing() {
        return !this.isAllowFollowing();
    }

    public boolean isGroupMailReceivable() {
        return this.isGroupMailReceivable;
    }

    public boolean isGuest() {
        return "05".equals(this.rolecode);
    }

    public void setAdmin(boolean z) {
        this.admin = z;
    }

    public void setDaumid(String s) {
        this.daumid = s;
    }

    public void setName(String s) {
        this.name = s;
    }

    public void setNickname(String s) {
        this.nickname = s;
    }

    public void setRolecode(String s) {
        this.rolecode = s;
    }

    public void setRolename(String s) {
        this.rolename = s;
    }

    public void setUserProfileImg(String s) {
        this.userProfileImg = s;
    }

    public void setUserid(String s) {
        this.userid = s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Member{userid=\'");
        stringBuilder0.append(this.userid);
        stringBuilder0.append("\', name=\'");
        stringBuilder0.append(this.name);
        stringBuilder0.append("\', rolecode=\'");
        stringBuilder0.append(this.rolecode);
        stringBuilder0.append("\', rolename=\'");
        stringBuilder0.append(this.rolename);
        stringBuilder0.append("\', admin=");
        stringBuilder0.append(this.admin);
        stringBuilder0.append(", daumid=\'");
        stringBuilder0.append(this.daumid);
        stringBuilder0.append("\', followyn=\'");
        stringBuilder0.append(this.followyn);
        stringBuilder0.append("\', userProfileImg=\'");
        stringBuilder0.append(this.userProfileImg);
        stringBuilder0.append("\', nickname=\'");
        stringBuilder0.append(this.nickname);
        stringBuilder0.append("\', isGroupMailReceivable=\'");
        return z.l(stringBuilder0, this.isGroupMailReceivable, "\'}");
    }
}

