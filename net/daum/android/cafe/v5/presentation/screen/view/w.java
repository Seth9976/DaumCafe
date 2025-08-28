package net.daum.android.cafe.v5.presentation.screen.view;

import U7.a;
import android.view.View.OnClickListener;
import android.view.View;
import kotlin.jvm.internal.A;

public final class w implements View.OnClickListener {
    public final int b;
    public final a c;

    public w(a a0, int v) {
        this.b = v;
        this.c = a0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        a a0 = this.c;
        if(this.b != 0) {
            A.checkNotNullParameter(a0, "$callback");
            a0.invoke();
            return;
        }
        a0.invoke();
    }
}

