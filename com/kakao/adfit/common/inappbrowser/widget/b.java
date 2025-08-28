package com.kakao.adfit.common.inappbrowser.widget;

import android.view.View.OnClickListener;
import android.view.View;

public final class b implements View.OnClickListener {
    public final int b;
    public final IABNavigationBar c;

    public b(IABNavigationBar iABNavigationBar0, int v) {
        this.b = v;
        this.c = iABNavigationBar0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                IABNavigationBar.e(this.c, view0);
                return;
            }
            case 1: {
                IABNavigationBar.f(this.c, view0);
                return;
            }
            case 2: {
                IABNavigationBar.g(this.c, view0);
                return;
            }
            case 3: {
                IABNavigationBar.h(this.c, view0);
                return;
            }
            case 4: {
                IABNavigationBar.a(this.c, view0);
                return;
            }
            case 5: {
                IABNavigationBar.b(this.c, view0);
                return;
            }
            case 6: {
                IABNavigationBar.c(this.c, view0);
                return;
            }
            default: {
                IABNavigationBar.d(this.c, view0);
            }
        }
    }
}

