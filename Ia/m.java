package ia;

import android.widget.TextView;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;

public final class m implements Runnable {
    public final int b;
    public final o c;
    public final boolean d;

    public m(o o0, boolean z, int v) {
        this.b = v;
        this.c = o0;
        this.d = z;
        super();
    }

    @Override
    public final void run() {
        if(this.b != 0) {
            o o0 = this.c;
            o0.b();
            if(this.d) {
                TextView textView0 = o0.b;
                if(textView0 != null) {
                    textView0.setText(Z0.LockScreenActivity_change_retry_title);
                }
            }
            else {
                TextView textView1 = o0.b;
                if(textView1 != null) {
                    textView1.setText(Z0.LockScreenActivity_retry_title);
                }
            }
            String s = o0.a.getResources().getString(Z0.LockScreenActivity_incorrect_pw_error);
            A.checkNotNullExpressionValue(s, "getString(...)");
            o0.h(s);
            int v = Z0.LockScreenActivity_incorrect_pw_error;
            TextView textView2 = o0.g;
            if(textView2 != null) {
                textView2.setText(v);
            }
            return;
        }
        o o1 = this.c;
        o1.b();
        if(this.d) {
            TextView textView3 = o1.b;
            if(textView3 != null) {
                textView3.setText(Z0.LockScreenActivity_change_retry_title);
            }
        }
        else {
            TextView textView4 = o1.b;
            if(textView4 != null) {
                textView4.setText(Z0.LockScreenActivity_retry_title);
            }
        }
        o1.g();
        int v1 = Z0.LockScreenActivity_retry_desc;
        TextView textView5 = o1.g;
        if(textView5 != null) {
            textView5.setText(v1);
        }
    }
}

