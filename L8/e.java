package L8;

import android.view.View;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

public final class e implements net.daum.android.cafe.widget.cafelayout.navigationbar.e {
    public final f a;

    public e(f f0) {
        super();
        this.a = f0;
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        if(navigationButtonType0 == NavigationButtonType.BACK) {
            this.a.a.finish();
        }
    }
}

