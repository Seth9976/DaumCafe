package ia;

import android.text.TextWatcher;
import android.widget.TextView;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.lock.LockScreenActivity;
import net.daum.android.cafe.util.z;

public final class o extends g implements a {
    public static final int $stable = 8;
    public final int k;
    public int l;

    public o(LockScreenActivity lockScreenActivity0, TextWatcher textWatcher0) {
        A.checkNotNullParameter(lockScreenActivity0, "activity");
        super(lockScreenActivity0, textWatcher0);
        this.k = 10;
    }

    public static final int access$getIncorrectCount$p(o o0) {
        return o0.l;
    }

    public static final String access$getIncorrectCountDesc(o o0) {
        return z.getTemplateMessage(o0.a, Z0.LockScreenActivity_incorrect_count, new String[]{String.valueOf(o0.l)}).toString();
    }

    public static final int access$getMAX_COUNT$p(o o0) {
        return o0.k;
    }

    public static final void access$hideIncorrectPwTextView(o o0) {
        o0.g();
    }

    public static final void access$setIncorrectCount$p(o o0, int v) {
        o0.l = v;
    }

    public static final void access$showIncorrectPwTextView(o o0, String s) {
        o0.h(s);
    }

    @Override  // ia.a
    public void addKeyAction(String s) {
        A.checkNotNullParameter(s, "key");
        this.a(s);
    }

    @Override  // ia.a
    public void clear() {
        l l0 = new l(this, 0);
        this.j.post(l0);
    }

    @Override  // ia.a
    public void clearByIncorrectPw() {
        n n0 = new n(this);
        this.j.post(n0);
    }

    @Override  // ia.a
    public void clearForChangePw() {
        l l0 = new l(this, 2);
        this.j.post(l0);
    }

    @Override  // ia.a
    public void clearForConfirmPw(boolean z) {
        m m0 = new m(this, z, 0);
        this.j.post(m0);
    }

    @Override  // ia.a
    public void clearForErrorChangePw() {
        l l0 = new l(this, 1);
        this.j.post(l0);
    }

    @Override  // ia.a
    public void clearForErrorConfirmPw(boolean z) {
        m m0 = new m(this, z, 1);
        this.j.post(m0);
    }

    @Override  // ia.a
    public void deleteKeyAction() {
        this.c();
    }

    public final void g() {
        TextView textView0 = this.g;
        if(textView0 != null) {
            textView0.setTextColor(this.a.getColor(Q0.type_3));
        }
    }

    @Override  // ia.a
    public String getGeneratedPw() {
        return null;
    }

    @Override  // ia.a
    public String getInputPw() {
        return this.d();
    }

    public final void h(String s) {
        TextView textView0 = this.g;
        if(textView0 != null) {
            textView0.setTextColor(this.a.getColor(Q0.type_red));
        }
        TextView textView1 = this.g;
        if(textView1 != null) {
            textView1.setText(s);
        }
    }

    @Override  // ia.a
    public void initViewDescription(boolean z, boolean z1) {
        if(z) {
            TextView textView0 = this.g;
            if(textView0 != null) {
                textView0.setText(Z0.LockScreenActivity_reqister_pw_desc);
            }
        }
        else if(z1) {
            TextView textView1 = this.g;
            if(textView1 != null) {
                textView1.setText(Z0.LockScreenActivity_unreqister_pw_desc);
            }
        }
    }
}

