package Q4;

import android.view.View;
import androidx.core.util.f;
import androidx.core.view.G0;
import androidx.core.view.K1;
import androidx.core.view.b0;
import com.google.android.material.appbar.AppBarLayout;

public final class c implements b0 {
    public final AppBarLayout b;

    public c(AppBarLayout appBarLayout0) {
        super();
        this.b = appBarLayout0;
    }

    @Override  // androidx.core.view.b0
    public K1 onApplyWindowInsets(View view0, K1 k10) {
        AppBarLayout appBarLayout0 = this.b;
        appBarLayout0.getClass();
        K1 k11 = G0.getFitsSystemWindows(appBarLayout0) ? k10 : null;
        if(!f.equals(appBarLayout0.h, k11)) {
            appBarLayout0.h = k11;
            appBarLayout0.setWillNotDraw(((boolean)((appBarLayout0.w == null || appBarLayout0.getTopInset() <= 0 ? 0 : 1) ^ 1)));
            appBarLayout0.requestLayout();
        }
        return k10;
    }
}

