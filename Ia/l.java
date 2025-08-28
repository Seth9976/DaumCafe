package ia;

import android.widget.TextView;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;

public final class l implements Runnable {
    public final int b;
    public final o c;

    public l(o o0, int v) {
        this.b = v;
        this.c = o0;
        super();
    }

    @Override
    public final void run() {
        switch(this.b) {
            case 0: {
                o o1 = this.c;
                o1.b();
                TextView textView2 = o1.b;
                if(textView2 != null) {
                    textView2.setText(Z0.LockScreenActivity_title);
                }
                TextView textView3 = o1.g;
                if(textView3 != null) {
                    textView3.setText(Z0.LockScreenActivity_desc);
                }
                o1.g();
                return;
            }
            case 1: {
                this.c.b();
                String s = this.c.a.getResources().getString(Z0.LockScreenActivity_change_same_pw_error);
                A.checkNotNullExpressionValue(s, "getString(...)");
                this.c.h(s);
                int v = Z0.LockScreenActivity_change_same_pw_error_desc;
                TextView textView4 = this.c.g;
                if(textView4 != null) {
                    textView4.setText(v);
                }
                return;
            }
            default: {
                o o0 = this.c;
                o0.b();
                TextView textView0 = o0.b;
                if(textView0 != null) {
                    textView0.setText(Z0.LockScreenActivity_change_title);
                }
                TextView textView1 = o0.g;
                if(textView1 != null) {
                    textView1.setText(Z0.LockScreenActivity_change_desc);
                }
                o0.g();
            }
        }
    }
}

