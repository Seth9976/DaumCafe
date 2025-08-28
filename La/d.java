package la;

import android.view.View.OnClickListener;
import android.view.View;
import net.daum.android.cafe.activity.myfeed.bookmark.p;

public final class d implements View.OnClickListener {
    public final int b;
    public final f c;

    public d(f f0, int v) {
        this.b = v;
        this.c = f0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            ((p)this.c.c).onClickBtnTagClear();
            return;
        }
        ((p)this.c.c).onClickBtnTag();
    }
}

