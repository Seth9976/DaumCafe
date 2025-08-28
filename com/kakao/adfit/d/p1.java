package com.kakao.adfit.d;

import android.widget.TextView;
import kotlin.jvm.internal.A;

public final class p1 extends t1 {
    public p1(TextView textView0, e x0$e0) {
        A.checkNotNullParameter(textView0, "view");
        String s;
        super();
        if(x0$e0 == null) {
            s = "";
        }
        else {
            s = x0$e0.b();
            if(s == null) {
                s = "";
            }
        }
        textView0.setText(s);
    }

    @Override  // com.kakao.adfit.d.t1
    public void b() {
    }
}

