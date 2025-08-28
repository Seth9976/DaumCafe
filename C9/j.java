package C9;

import A7.g;
import net.daum.android.cafe.model.openchat.create.OpenChatCreateResult;

public final class j implements g {
    public final int b;
    public final k c;

    public j(k k0, int v) {
        this.b = v;
        this.c = k0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        if(this.b != 0) {
            this.c.d.failCreate(((Throwable)object0));
            return;
        }
        this.c.getClass();
        int v = ((OpenChatCreateResult)object0).getOpenChat().getLinkId();
        this.c.d.successCreate(this.c.a, v);
    }
}

