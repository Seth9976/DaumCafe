package net.daum.android.cafe.model.openchat.list;

import net.daum.android.cafe.model.RequestResult;

public class OpenChatListRequestResult extends RequestResult {
    private OpenChatRoomList openChat;

    public OpenChatListRequestResult() {
        super();
    }

    public OpenChatRoomList getOpenChat() {
        return this.openChat;
    }
}

