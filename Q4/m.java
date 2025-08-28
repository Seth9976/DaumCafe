package Q4;

import B0.a;
import android.view.View;
import androidx.core.view.G0;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;

public final class m implements i {
    public final CollapsingToolbarLayout a;

    public m(CollapsingToolbarLayout collapsingToolbarLayout0) {
        super();
        this.a = collapsingToolbarLayout0;
    }

    @Override  // Q4.i
    public void onOffsetChanged(AppBarLayout appBarLayout0, int v) {
        CollapsingToolbarLayout collapsingToolbarLayout0 = this.a;
        collapsingToolbarLayout0.z = v;
        int v1 = collapsingToolbarLayout0.B == null ? 0 : collapsingToolbarLayout0.B.getSystemWindowInsetTop();
        int v2 = collapsingToolbarLayout0.getChildCount();
        for(int v3 = 0; v3 < v2; ++v3) {
            View view0 = collapsingToolbarLayout0.getChildAt(v3);
            l l0 = (l)view0.getLayoutParams();
            s s0 = CollapsingToolbarLayout.b(view0);
            switch(l0.a) {
                case 1: {
                    s s1 = CollapsingToolbarLayout.b(view0);
                    l l1 = (l)view0.getLayoutParams();
                    s0.setTopAndBottomOffset(a.clamp(-v, 0, collapsingToolbarLayout0.getHeight() - s1.getLayoutTop() - view0.getHeight() - l1.bottomMargin));
                    break;
                }
                case 2: {
                    s0.setTopAndBottomOffset(Math.round(((float)(-v)) * l0.b));
                }
            }
        }
        collapsingToolbarLayout0.d();
        if(collapsingToolbarLayout0.q != null && v1 > 0) {
            G0.postInvalidateOnAnimation(collapsingToolbarLayout0);
        }
        int v4 = collapsingToolbarLayout0.getHeight();
        int v5 = v4 - G0.getMinimumHeight(collapsingToolbarLayout0) - v1;
        float f = Math.min(1.0f, ((float)(v4 - collapsingToolbarLayout0.getScrimVisibleHeightTrigger())) / ((float)v5));
        collapsingToolbarLayout0.l.setFadeModeStartFraction(f);
        collapsingToolbarLayout0.l.setCurrentOffsetY(collapsingToolbarLayout0.z + v5);
        collapsingToolbarLayout0.l.setExpansionFraction(((float)Math.abs(v)) / ((float)v5));
    }
}

