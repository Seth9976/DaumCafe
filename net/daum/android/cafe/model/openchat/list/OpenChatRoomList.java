package net.daum.android.cafe.model.openchat.list;

import java.util.List;

public class OpenChatRoomList {
    private List chatList;
    private String createRoleName;
    private boolean hasExcludePerm;
    private boolean hasOpenPerm;
    private boolean isEnd;
    private String openRoleName;
    private int totalCount;

    public OpenChatRoomList() {
        super();
    }

    public List getChatList() {
        return this.chatList;
    }

    public String getOpenRoleName() {
        return this.openRoleName;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public boolean isEnd() {
        return this.isEnd;
    }
}

