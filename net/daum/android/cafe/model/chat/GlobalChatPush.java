package net.daum.android.cafe.model.chat;

import java.io.Serializable;
import net.daum.android.cafe.model.RequestResult;

public class GlobalChatPush extends RequestResult implements Serializable {
    private String pushyn;

    public GlobalChatPush() {
        super();
    }

    public boolean isPushYn() {
        return "Y".equals(this.pushyn);
    }
}

