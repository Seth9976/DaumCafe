package I9;

import net.daum.android.cafe.activity.chat.ChatRoomActivity;
import net.daum.android.cafe.util.O;

public final class g implements O {
    public final ChatRoomActivity b;

    public g(ChatRoomActivity chatRoomActivity0) {
        super();
        this.b = chatRoomActivity0;
    }

    @Override  // net.daum.android.cafe.util.O
    public void onPositiveButtonClick() {
        this.b.finish();
    }
}

