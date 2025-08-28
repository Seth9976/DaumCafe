package net.daum.android.cafe.model.chat;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.model.RequestResult;

public class CafeChatInfoList extends RequestResult implements Serializable {
    private List chatList;

    public CafeChatInfoList() {
        super();
        this.chatList = new ArrayList();
    }

    public List getCafeChatInfoList() {
        return this.chatList;
    }
}

