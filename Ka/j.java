package Ka;

import android.view.View.OnClickListener;
import android.view.View;
import net.daum.android.cafe.model.profile.Follow;

public final class j implements View.OnClickListener {
    public final int b;
    public final l c;
    public final Follow d;

    public j(l l0, Follow follow0, int v) {
        this.b = v;
        this.c = l0;
        this.d = follow0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            this.c.c.invoke(this.d);
            return;
        }
        this.c.d.invoke(this.d);
    }
}

