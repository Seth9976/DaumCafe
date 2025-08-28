package Jd;

import U7.a;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.Q;

public final class i implements a {
    public final int b;
    public final m c;

    public i(m m0, int v) {
        this.b = v;
        this.c = m0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                ((Q)this.c.c).onClickEdit(this.c.b);
                this.c.dismiss();
                return L.INSTANCE;
            }
            case 1: {
                ((Q)this.c.c).onClickDelete(this.c.b);
                this.c.dismiss();
                return L.INSTANCE;
            }
            case 2: {
                ((Q)this.c.c).onClickReport(this.c.b);
                this.c.dismiss();
                return L.INSTANCE;
            }
            case 3: {
                ((Q)this.c.c).onClickBlock(this.c.b);
                this.c.dismiss();
                return L.INSTANCE;
            }
            case 4: {
                ((Q)this.c.c).onSuspendProfile(this.c.b);
                this.c.dismiss();
                return L.INSTANCE;
            }
            default: {
                ((Q)this.c.c).onUnsuspendProfile(this.c.b);
                this.c.dismiss();
                return L.INSTANCE;
            }
        }
    }
}

