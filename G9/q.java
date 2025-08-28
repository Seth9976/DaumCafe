package g9;

import android.view.View;
import net.daum.android.cafe.activity.cafe.apply.ApplyListFragment;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class q implements e {
    public final ApplyListFragment a;

    public q(ApplyListFragment applyListFragment0) {
        super();
        this.a = applyListFragment0;
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        ApplyListFragment applyListFragment0 = this.a;
        switch(s.a[navigationButtonType0.ordinal()]) {
            case 1: {
                applyListFragment0.j();
                return;
            }
            case 2: {
                applyListFragment0.q.cafeAction(net.daum.android.cafe.activity.cafe.s.INSTANCE);
            }
        }
    }
}

