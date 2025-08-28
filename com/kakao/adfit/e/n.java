package com.kakao.adfit.e;

import android.view.View.OnClickListener;
import android.view.View;
import com.kakao.adfit.d.z.a;

public final class n implements View.OnClickListener {
    public final int b;
    public final Object c;

    public n(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            f.a(((f)this.c), view0);
            return;
        }
        b.a(((a)this.c), view0);
    }
}

