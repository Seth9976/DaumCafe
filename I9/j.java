package I9;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.activity.chat.ChatRoomActivity;
import net.daum.android.cafe.k;

public final class j implements d {
    public final ChatRoomActivity a;

    public j(ChatRoomActivity chatRoomActivity0) {
        super();
        this.a = chatRoomActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        ChatRoomActivity chatRoomActivity0 = this.a;
        if(!chatRoomActivity0.w) {
            chatRoomActivity0.w = true;
            ((k)(((h)chatRoomActivity0.generatedComponent()))).injectChatRoomActivity(chatRoomActivity0);
        }
    }
}

