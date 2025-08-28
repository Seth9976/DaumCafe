package net.daum.android.cafe.model.chat;

import java.util.ArrayList;
import java.util.List;

public class UserChatMsgListModel extends ChatMsgListModel {
    private ChatInfo chatInfo;
    private List msgList;

    public UserChatMsgListModel() {
        super();
        this.msgList = new ArrayList();
    }

    @Override  // net.daum.android.cafe.model.chat.ChatMsgListModel
    public ChatInfo getChatInfo() {
        return this.chatInfo;
    }

    @Override  // net.daum.android.cafe.model.chat.ChatMsgListModel
    public List getMsgList() {
        return this.msgList;
    }
}

