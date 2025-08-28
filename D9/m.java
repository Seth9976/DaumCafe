package D9;

import net.daum.android.cafe.model.openchat.list.OpenChatRoom;

public interface m {
    void checkRoom(OpenChatRoom arg1);

    void hideChatRoom(int arg1, OpenChatRoom arg2);

    void loadChatDisplay();

    void loadChatList();

    void loadLastestMoreList();

    void setOrderby(int arg1);
}

