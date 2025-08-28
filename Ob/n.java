package ob;

import android.view.View.OnClickListener;
import android.view.View;
import net.daum.android.cafe.activity.setting.keyword.state.NotificationState;

public final class n implements View.OnClickListener {
    public final int b;
    public final q c;

    public n(q q0, int v) {
        this.b = v;
        this.c = q0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            q q0 = this.c;
            p p0 = q0.c;
            if(p0 != null) {
                ((l)p0).onClickUnsubscribe();
            }
            q0.dismiss();
            return;
        }
        q q1 = this.c;
        NotificationState notificationState0 = q1.b.toggle();
        p p1 = q1.c;
        if(p1 != null) {
            ((l)p1).onClickNotification(notificationState0);
        }
        q1.dismiss();
    }
}

