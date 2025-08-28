package Q4;

import android.view.View;
import androidx.core.util.f;
import androidx.core.view.G0;
import androidx.core.view.K1;
import androidx.core.view.b0;
import com.google.android.material.appbar.CollapsingToolbarLayout;

public final class j implements b0 {
    public final CollapsingToolbarLayout b;

    public j(CollapsingToolbarLayout collapsingToolbarLayout0) {
        super();
        this.b = collapsingToolbarLayout0;
    }

    @Override  // androidx.core.view.b0
    public K1 onApplyWindowInsets(View view0, K1 k10) {
        CollapsingToolbarLayout collapsingToolbarLayout0 = this.b;
        collapsingToolbarLayout0.getClass();
        K1 k11 = G0.getFitsSystemWindows(collapsingToolbarLayout0) ? k10 : null;
        if(!f.equals(collapsingToolbarLayout0.B, k11)) {
            collapsingToolbarLayout0.B = k11;
            collapsingToolbarLayout0.requestLayout();
        }
        return k10.consumeSystemWindowInsets();
    }
}

