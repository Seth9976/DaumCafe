package la;

import Ib.I1;
import android.view.View.OnClickListener;
import android.view.View;
import com.daimajia.swipe.SwipeLayout.Status;

public final class a implements View.OnClickListener {
    public final int b;
    public final c c;

    public a(c c0, int v) {
        this.b = v;
        this.c = c0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            c c0 = this.c;
            Status swipeLayout$Status0 = c0.b.itemMyBookmarkSwipeLayout.getOpenStatus();
            I1 i10 = c0.b;
            if(swipeLayout$Status0 == Status.Close) {
                int v = c0.getBindingAdapterPosition();
                c0.c.onClickBtnMore(v);
                i10.itemMyBookmarkSwipeLayout.open();
                return;
            }
            i10.itemMyBookmarkSwipeLayout.close();
            return;
        }
        int v1 = this.c.getBindingAdapterPosition();
        this.c.c.onClickItem(v1);
    }
}

