package Q9;

import android.view.View.OnClickListener;
import android.view.View;
import net.daum.android.cafe.model.Comment;

public final class e implements View.OnClickListener {
    public final int b;
    public final k c;
    public final Comment d;

    public e(k k0, Comment comment0, int v) {
        this.b = v;
        this.c = k0;
        this.d = comment0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                this.c.c.onClickProfile(this.d);
                return;
            }
            case 1: {
                this.c.c.onClickMenu(this.d);
                return;
            }
            case 2: {
                this.c.c.onClickAttachImage(this.d);
                return;
            }
            default: {
                this.c.c.onClickAttachMovie(this.d);
            }
        }
    }
}

