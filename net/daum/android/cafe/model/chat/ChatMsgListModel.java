package net.daum.android.cafe.model.chat;

import java.util.List;
import net.daum.android.cafe.model.RequestResult;

public abstract class ChatMsgListModel extends RequestResult {
    public ChatMsgListModel() {
        super();
    }

    public abstract ChatInfo getChatInfo();

    public abstract List getMsgList();
}

