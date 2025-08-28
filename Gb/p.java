package gb;

import android.view.View.OnClickListener;
import android.view.View;
import net.daum.android.cafe.model.HotplyBoard;

public final class p implements View.OnClickListener {
    public final int b;
    public final q c;
    public final HotplyBoard d;

    public p(q q0, HotplyBoard hotplyBoard0, int v) {
        this.b = v;
        this.c = q0;
        this.d = hotplyBoard0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            ((k)this.c.c.c).selectCount(this.d.getId(), this.d.getCount());
            return;
        }
        ((k)this.c.c.c).onUnsubscribePressed(this.d.getGrpid(), this.d.getFldid());
    }
}

