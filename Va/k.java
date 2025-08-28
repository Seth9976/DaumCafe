package va;

import android.view.View.OnClickListener;
import android.view.View;
import com.daimajia.swipe.SwipeLayout.Status;
import net.daum.android.cafe.activity.myhome.B;
import net.daum.android.cafe.model.FollowingUser;

public final class k implements View.OnClickListener {
    public final int b;
    public final m c;
    public final FollowingUser d;

    public k(m m0, FollowingUser followingUser0, int v) {
        this.b = v;
        this.c = m0;
        this.d = followingUser0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                ((B)this.c.b).onUserIconClick(this.d);
                return;
            }
            case 1: {
                m m1 = this.c;
                if(m1.c.getOpenStatus() == Status.Close) {
                    m1.c.open();
                    ((B)m1.b).onOpenSwipeLayout(this.d);
                    return;
                }
                m1.c.close();
                return;
            }
            default: {
                m m0 = this.c;
                if(m0.c.getOpenStatus() == Status.Close) {
                    ((B)m0.b).onUserLayoutClick(this.d);
                    return;
                }
                m0.c.close();
            }
        }
    }
}

