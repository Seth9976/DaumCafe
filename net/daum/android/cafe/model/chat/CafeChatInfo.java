package net.daum.android.cafe.model.chat;

import java.io.Serializable;

public class CafeChatInfo extends ChatInfo implements Serializable {
    public CafeChatInfo() {
        super();
        this.type = ChatInfoType.CafeChat;
    }
}

