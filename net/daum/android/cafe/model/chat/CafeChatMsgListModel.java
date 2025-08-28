package net.daum.android.cafe.model.chat;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class CafeChatMsgListModel extends ChatMsgListModel implements Serializable {
    private CafeChatInfo chatInfo;
    private List msgList;

    public CafeChatMsgListModel() {
        super();
        this.msgList = new ArrayList();
    }

    @Override  // net.daum.android.cafe.model.chat.ChatMsgListModel
    public ChatInfo getChatInfo() {
        return this.chatInfo;
    }

    @Override  // net.daum.android.cafe.model.chat.ChatMsgListModel
    public List getMsgList() {
        return new ArrayList(this.msgList);
    }
}

