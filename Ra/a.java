package ra;

import A7.g;
import U7.l;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.myfeed.NewFeedCountResult;

public final class a implements g {
    public final int b;
    public final l c;
    public final c d;

    public a(l l0, c c0, int v) {
        this.b = v;
        this.c = l0;
        this.d = c0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        switch(this.b) {
            case 0: {
                boolean z = ((NewFeedCountResult)object0).getNewFeedCount() > 0;
                this.c.invoke(Boolean.valueOf(z));
                this.d.d = null;
                return;
            }
            case 1: {
                A.checkNotNull(((Throwable)object0));
                this.c.invoke(((Throwable)object0));
                this.d.d = null;
                return;
            }
            default: {
                A.checkNotNull(((Throwable)object0));
                this.c.invoke(((Throwable)object0));
                this.d.c.set(true);
            }
        }
    }
}

