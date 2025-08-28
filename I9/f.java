package I9;

import net.daum.android.cafe.activity.chat.ChatProfileActivity;
import net.daum.android.cafe.util.O;

public final class f implements O {
    public final ChatProfileActivity b;

    public f(ChatProfileActivity chatProfileActivity0) {
        super();
        this.b = chatProfileActivity0;
    }

    @Override  // net.daum.android.cafe.util.O
    public void onPositiveButtonClick() {
        this.b.finish();
    }
}

