package yd;

import Q4.i;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;

public final class b implements i {
    public final CafeLayout a;
    public final Runnable b;
    public final Runnable c;

    public b(CafeLayout cafeLayout0, Runnable runnable0, Runnable runnable1) {
        super();
        this.a = cafeLayout0;
        this.b = runnable0;
        this.c = runnable1;
    }

    public final boolean a(int v) {
        CollapsingToolbarLayout collapsingToolbarLayout0 = this.a.A;
        A.checkNotNull(collapsingToolbarLayout0);
        int v1 = collapsingToolbarLayout0.getHeight();
        Toolbar toolbar0 = this.a.E;
        A.checkNotNull(toolbar0);
        return v == toolbar0.getHeight() - v1;
    }

    @Override  // Q4.i
    public void onOffsetChanged(AppBarLayout appBarLayout0, int v) {
        A.checkNotNullParameter(appBarLayout0, "appBarLayout");
        boolean z = this.a(v);
        CafeLayout cafeLayout0 = this.a;
        if(z && !cafeLayout0.isCollapsed()) {
            cafeLayout0.Q = true;
            this.b.run();
            return;
        }
        if(!this.a(v) && cafeLayout0.isCollapsed()) {
            cafeLayout0.Q = false;
            this.c.run();
        }
    }
}

