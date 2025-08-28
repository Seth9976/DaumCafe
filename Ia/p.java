package ia;

import android.text.Spanned;
import android.widget.TextView;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.lock.LockScreenActivity;
import net.daum.android.cafe.util.z;

public final class p implements Runnable {
    public final int b;
    public final q c;

    public p(q q0, int v) {
        this.b = v;
        this.c = q0;
        super();
    }

    @Override
    public final void run() {
        if(this.b != 0) {
            this.c.b();
            return;
        }
        q q0 = this.c;
        q0.b();
        TextView textView0 = q0.g;
        LockScreenActivity lockScreenActivity0 = q0.a;
        if(textView0 != null) {
            textView0.setTextColor(lockScreenActivity0.getColor(Q0.type_red));
        }
        TextView textView1 = q0.g;
        if(textView1 != null) {
            textView1.setText(Z0.RestMemberActivity_incorrect_pw_error);
        }
        Spanned spanned0 = z.getTemplateMessage(lockScreenActivity0, Z0.RestMember_desc_incorrect_pw_error_guide, new String[]{q0.l});
        TextView textView2 = q0.g;
        if(textView2 != null) {
            textView2.setContentDescription(spanned0);
        }
        TextView textView3 = q0.g;
        if(textView3 != null) {
            textView3.announceForAccessibility(spanned0);
        }
    }
}

