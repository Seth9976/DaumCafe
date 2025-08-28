package net.daum.android.cafe.model.chat;

public class ChatRoomPushInfo {
    private final String grpid;
    private final boolean isBlock;
    private final boolean isPushOff;
    private final String targetUserid;
    private final ChatInfoType type;

    public ChatRoomPushInfo(ChatInfoType chatInfoType0, String s, String s1, boolean z, boolean z1) {
        super();
        this.type = chatInfoType0;
        this.grpid = s;
        this.targetUserid = s1;
        this.isPushOff = z;
        this.isBlock = z1;
    }

    public String getGrpid() {
        return this.grpid;
    }

    public String getTargetUserid() {
        return this.targetUserid;
    }

    public ChatInfoType getType() {
        return this.type;
    }

    public boolean isBlock() {
        return this.isBlock;
    }

    public boolean isPushOff() {
        return this.isPushOff;
    }
}

