package l;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.core.view.G0;
import androidx.core.view.c1;
import p.b;

public final class p0 extends c1 {
    public final u0 a;

    public p0(u0 u00) {
        this.a = u00;
        super();
    }

    @Override  // androidx.core.view.c1
    public void onAnimationEnd(View view0) {
        u0 u00 = this.a;
        if(u00.u) {
            View view1 = u00.h;
            if(view1 != null) {
                view1.setTranslationY(0.0f);
                u00.e.setTranslationY(0.0f);
            }
        }
        u00.e.setVisibility(8);
        u00.e.setTransitioning(false);
        u00.z = null;
        b b0 = u00.p;
        if(b0 != null) {
            b0.onDestroyActionMode(u00.o);
            u00.o = null;
            u00.p = null;
        }
        ActionBarOverlayLayout actionBarOverlayLayout0 = u00.d;
        if(actionBarOverlayLayout0 != null) {
            G0.requestApplyInsets(actionBarOverlayLayout0);
        }
    }
}

