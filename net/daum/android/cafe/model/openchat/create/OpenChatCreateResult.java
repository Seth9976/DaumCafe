package net.daum.android.cafe.model.openchat.create;

import net.daum.android.cafe.model.RequestResult;

public class OpenChatCreateResult extends RequestResult {
    private OpenChat openChat;

    public OpenChatCreateResult() {
        super();
    }

    public OpenChat getOpenChat() {
        return this.openChat;
    }
}

