package net.daum.android.cafe.model.chat;

import android.content.Context;
import java.io.Serializable;
import java.util.Date;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.z;

public class CafeMessage extends Message implements Serializable {
    private String grpid;
    private String senderUserid;

    public CafeMessage() {
        super();
        this.grpid = "";
        this.senderUserid = "";
        this.chatMessageType = ChatMessageType.CafeText;
    }

    @Override  // net.daum.android.cafe.model.chat.Message
    public String getChatRegdt(Context context0) {
        if(z.isEmpty(this.chatRegdt)) {
            this.chatRegdt = K.defaultFullDate(new Date(this.regdt));
        }
        return this.chatRegdt;
    }

    public String getSenderUserid() {
        return this.senderUserid;
    }
}

