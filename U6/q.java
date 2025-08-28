package U6;

import S6.d;
import android.view.View.OnClickListener;
import android.view.View;
import com.kakao.emoticon.util.ActionTracker;

public final class q implements View.OnClickListener {
    public final r b;

    public q(r r0) {
        super();
        this.b = r0;
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        ActionTracker.pushLog$default("A001", "08", null, 4, null);
        d d0 = r.access$getLoginClickListener$p(this.b);
        if(d0 != null) {
            d0.onLoginClick();
        }
    }
}

