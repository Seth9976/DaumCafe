package C9;

import java.util.function.Consumer;
import net.daum.android.cafe.model.openchat.create.OpenChatDisplayInfo;

public final class h implements Consumer {
    public final int b;
    public final i c;
    public final OpenChatDisplayInfo d;

    public h(i i0, OpenChatDisplayInfo openChatDisplayInfo0, int v) {
        this.b = v;
        this.c = i0;
        this.d = openChatDisplayInfo0;
        super();
    }

    @Override
    public final void accept(Object object0) {
        switch(this.b) {
            case 0: {
                this.c.n(this.c.l, ((int)(((Integer)object0))), this.d.getMaxNickname());
                this.c.j.setSelected(false);
                this.c.k.setVisibility(8);
                return;
            }
            case 1: {
                this.c.n(this.c.o, ((int)(((Integer)object0))), this.d.getMaxChatName());
                this.c.m.setSelected(false);
                this.c.n.setVisibility(8);
                return;
            }
            default: {
                this.c.n(this.c.r, ((int)(((Integer)object0))), this.d.getMaxDescription());
                this.c.p.setSelected(false);
                this.c.q.setVisibility(8);
            }
        }
    }
}

