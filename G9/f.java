package g9;

import android.view.View;
import net.daum.android.cafe.activity.cafe.apply.ApplyDetailFragment;
import net.daum.android.cafe.activity.cafe.s;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class f implements e {
    public final ApplyDetailFragment a;

    public f(ApplyDetailFragment applyDetailFragment0) {
        super();
        this.a = applyDetailFragment0;
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        ApplyDetailFragment applyDetailFragment0 = this.a;
        switch(g.a[navigationButtonType0.ordinal()]) {
            case 1: {
                applyDetailFragment0.j();
                return;
            }
            case 2: {
                applyDetailFragment0.q.cafeAction(s.INSTANCE);
            }
        }
    }
}

