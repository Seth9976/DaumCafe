package net.daum.android.cafe.model.openchat.create;

public class OpenChatCreate {
    private String chatName;
    private String description;
    private int maximumMemberCount;
    private String nickname;
    private String passCode;
    private String roleCode;

    public OpenChatCreate() {
        super();
    }

    public void setChatName(String s) {
        this.chatName = s;
    }

    public void setDescription(String s) {
        this.description = s;
    }

    public void setMaximumMemberCount(int v) {
        this.maximumMemberCount = v;
    }

    public void setNickname(String s) {
        this.nickname = s;
    }

    public void setPassCode(String s) {
        this.passCode = s;
    }

    public void setRoleCode(String s) {
        this.roleCode = s;
    }
}

