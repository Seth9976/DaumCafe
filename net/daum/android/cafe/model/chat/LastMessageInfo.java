package net.daum.android.cafe.model.chat;

public class LastMessageInfo {
    private final String grpid;
    private final Message lastMessage;
    private final String targetUserid;
    private final ChatInfoType type;

    public LastMessageInfo(ChatInfoType chatInfoType0, String s, String s1, Message message0) {
        super();
        this.type = chatInfoType0;
        this.grpid = s;
        this.targetUserid = s1;
        this.lastMessage = message0;
    }

    public String getGrpid() {
        return this.grpid;
    }

    public Message getLastMessage() {
        return this.lastMessage;
    }

    public long getLastMsgid() {
        return this.lastMessage.getMsgid();
    }

    public String getTargetUserid() {
        return this.targetUserid;
    }

    public ChatInfoType getType() {
        return this.type;
    }
}

