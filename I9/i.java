package I9;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.activity.chat.ChatRoomActivity;

public final class i implements b {
    public final e b;

    public i(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new i(e0);
    }

    public static void injectChatEventBus(ChatRoomActivity chatRoomActivity0, I9.e e0) {
        chatRoomActivity0.x = e0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((ChatRoomActivity)object0));
    }

    public void injectMembers(ChatRoomActivity chatRoomActivity0) {
        i.injectChatEventBus(chatRoomActivity0, ((I9.e)this.b.get()));
    }
}

