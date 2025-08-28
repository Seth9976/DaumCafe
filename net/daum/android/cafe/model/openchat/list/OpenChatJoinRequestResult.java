package net.daum.android.cafe.model.openchat.list;

import net.daum.android.cafe.model.BasicInfoRequestResult;

public class OpenChatJoinRequestResult extends BasicInfoRequestResult {
    private OpenChatJoin openChatJoin;

    public OpenChatJoinRequestResult() {
        super();
    }

    public OpenChatJoin getOpenChatJoin() {
        return this.openChatJoin;
    }
}

