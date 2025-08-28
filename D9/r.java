package D9;

import A7.g;
import net.daum.android.cafe.model.openchat.create.OpenChatDisplay;

public final class r implements g {
    public final int b;
    public final e c;

    public r(e e0, int v) {
        this.b = v;
        this.c = e0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        if(this.b != 0) {
            this.c.showErrorDialog(((Throwable)object0));
            return;
        }
        this.c.chatDisplaySuccess(((OpenChatDisplay)object0));
    }
}

