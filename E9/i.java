package e9;

import android.view.View.OnClickListener;
import android.view.View;

public final class i implements View.OnClickListener {
    public final int b;
    public final l c;

    public i(l l0, int v) {
        this.b = v;
        this.c = l0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                this.c.x.goPendingJoin();
                return;
            }
            case 1: {
                this.c.c(view0);
                this.c.d("");
                this.c.j.setTitleText(this.c.t);
                this.c.b(1);
                return;
            }
            case 2: {
                this.c.c(view0);
                this.c.d(this.c.q);
                this.c.j.setTitleText(this.c.u);
                this.c.b(2);
                return;
            }
            case 3: {
                this.c.c(view0);
                this.c.d(this.c.r);
                this.c.j.setTitleText(this.c.v);
                this.c.b(3);
                return;
            }
            case 4: {
                this.c.c(view0);
                this.c.d(this.c.p);
                this.c.j.setTitleText(this.c.s);
                this.c.b(0);
                return;
            }
            default: {
                this.c.x.goManageArticle();
            }
        }
    }
}

