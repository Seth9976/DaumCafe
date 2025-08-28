package net.daum.android.cafe.widget.errorlayout;

import U7.a;
import android.view.View.OnClickListener;
import android.widget.TextView;
import kotlin.L;

public final class b implements a {
    public final int b;
    public final View.OnClickListener c;
    public final TextView d;

    public b(View.OnClickListener view$OnClickListener0, TextView textView0, int v) {
        this.b = v;
        this.c = view$OnClickListener0;
        this.d = textView0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            View.OnClickListener view$OnClickListener0 = this.c;
            if(view$OnClickListener0 != null) {
                view$OnClickListener0.onClick(this.d);
            }
            return L.INSTANCE;
        }
        View.OnClickListener view$OnClickListener1 = this.c;
        if(view$OnClickListener1 != null) {
            view$OnClickListener1.onClick(this.d);
        }
        return L.INSTANCE;
    }
}

