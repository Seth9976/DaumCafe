package la;

import U7.a;
import com.daimajia.swipe.SwipeLayout.Status;
import kotlin.L;

public final class b implements a {
    public final int b;
    public final c c;

    public b(c c0, int v) {
        this.b = v;
        this.c = c0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                this.c.b.itemMyBookmarkSwipeLayout.close();
                int v1 = this.c.getBindingAdapterPosition();
                this.c.c.onClickBtnPin(v1);
                return L.INSTANCE;
            }
            case 1: {
                this.c.b.itemMyBookmarkSwipeLayout.close();
                int v2 = this.c.getBindingAdapterPosition();
                this.c.c.onClickBtnEditTag(v2);
                return L.INSTANCE;
            }
            case 2: {
                this.c.b.itemMyBookmarkSwipeLayout.close();
                int v3 = this.c.getBindingAdapterPosition();
                this.c.c.onClickBtnDelete(v3);
                return L.INSTANCE;
            }
            default: {
                c c0 = this.c;
                if(c0.b.itemMyBookmarkSwipeLayout.getOpenStatus() == Status.Close) {
                    int v = c0.getBindingAdapterPosition();
                    c0.c.onClickItem(v);
                    return L.INSTANCE;
                }
                c0.b.itemMyBookmarkSwipeLayout.close();
                return L.INSTANCE;
            }
        }
    }
}

