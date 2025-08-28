package ia;

import android.text.Spanned;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import androidx.compose.animation.j0;
import java.util.Random;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.P0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.lock.LockScreenActivity;
import net.daum.android.cafe.util.z;

public final class q extends g implements a {
    public static final int $stable = 8;
    public final String k;
    public final String l;
    public TextView m;
    public TextView n;
    public TextView o;
    public TextView p;

    public q(LockScreenActivity lockScreenActivity0, TextWatcher textWatcher0) {
        A.checkNotNullParameter(lockScreenActivity0, "activity");
        String s6;
        String s4;
        String s2;
        super(lockScreenActivity0, textWatcher0);
        String[] arr_s = this.a.getResources().getStringArray(P0.RestMember_desc_inputbox);
        A.checkNotNullExpressionValue(arr_s, "getStringArray(...)");
        this.k = String.valueOf(new Random().nextInt(8999) + 1000);
        String s = this.getGeneratedPw();
        String s1 = null;
        if(s == null) {
            s2 = null;
        }
        else {
            s2 = s.substring(0, 1);
            A.checkNotNullExpressionValue(s2, "substring(...)");
        }
        String s3 = this.getGeneratedPw();
        if(s3 == null) {
            s4 = null;
        }
        else {
            s4 = s3.substring(1, 2);
            A.checkNotNullExpressionValue(s4, "substring(...)");
        }
        String s5 = this.getGeneratedPw();
        if(s5 == null) {
            s6 = null;
        }
        else {
            s6 = s5.substring(2, 3);
            A.checkNotNullExpressionValue(s6, "substring(...)");
        }
        String s7 = this.getGeneratedPw();
        if(s7 != null) {
            s1 = s7.substring(3, 4);
            A.checkNotNullExpressionValue(s1, "substring(...)");
        }
        this.l = j0.n(4, "%s, %s, %s, %s.", "format(...)", new Object[]{s2, s4, s6, s1});
        TextView textView0 = this.m;
        if(textView0 != null) {
            textView0.setText(s2);
        }
        TextView textView1 = this.m;
        if(textView1 != null) {
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append(arr_s[0]);
            stringBuilder0.append(" ");
            stringBuilder0.append(s2);
            textView1.setContentDescription(stringBuilder0);
        }
        TextView textView2 = this.n;
        if(textView2 != null) {
            textView2.setText(s4);
        }
        TextView textView3 = this.n;
        if(textView3 != null) {
            StringBuilder stringBuilder1 = new StringBuilder();
            stringBuilder1.append(arr_s[1]);
            stringBuilder1.append(" ");
            stringBuilder1.append(s4);
            textView3.setContentDescription(stringBuilder1);
        }
        TextView textView4 = this.o;
        if(textView4 != null) {
            textView4.setText(s6);
        }
        TextView textView5 = this.o;
        if(textView5 != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(arr_s[2]);
            stringBuilder2.append(" ");
            stringBuilder2.append(s6);
            textView5.setContentDescription(stringBuilder2);
        }
        TextView textView6 = this.p;
        if(textView6 != null) {
            textView6.setText(s1);
        }
        TextView textView7 = this.p;
        if(textView7 != null) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(arr_s[3]);
            stringBuilder3.append(" ");
            stringBuilder3.append(s1);
            textView7.setContentDescription(stringBuilder3);
        }
    }

    @Override  // ia.a
    public void addKeyAction(String s) {
        A.checkNotNullParameter(s, "key");
        this.a(s);
    }

    @Override  // ia.a
    public void clear() {
        p p0 = new p(this, 1);
        this.j.post(p0);
    }

    @Override  // ia.a
    public void clearByIncorrectPw() {
        p p0 = new p(this, 0);
        this.j.post(p0);
    }

    @Override  // ia.a
    public void clearForChangePw() {
    }

    @Override  // ia.a
    public void clearForConfirmPw(boolean z) {
    }

    @Override  // ia.a
    public void clearForErrorChangePw() {
    }

    @Override  // ia.a
    public void clearForErrorConfirmPw(boolean z) {
    }

    @Override  // ia.a
    public void deleteKeyAction() {
        this.c();
    }

    @Override  // ia.g
    public final void e() {
        super.e();
        View view0 = this.a.findViewById(T0.activity_lock_screen_text_generated_password);
        A.checkNotNull(view0, "null cannot be cast to non-null type android.widget.TextView");
        this.m = (TextView)view0;
        View view1 = this.a.findViewById(T0.activity_lock_screen_text_generated_password2);
        A.checkNotNull(view1, "null cannot be cast to non-null type android.widget.TextView");
        this.n = (TextView)view1;
        View view2 = this.a.findViewById(T0.activity_lock_screen_text_generated_password3);
        A.checkNotNull(view2, "null cannot be cast to non-null type android.widget.TextView");
        this.o = (TextView)view2;
        View view3 = this.a.findViewById(T0.activity_lock_screen_text_generated_password4);
        A.checkNotNull(view3, "null cannot be cast to non-null type android.widget.TextView");
        this.p = (TextView)view3;
    }

    @Override  // ia.a
    public String getGeneratedPw() {
        return this.k;
    }

    @Override  // ia.a
    public String getInputPw() {
        return this.d();
    }

    @Override  // ia.a
    public void initViewDescription(boolean z, boolean z1) {
        TextView textView0 = this.g;
        if(textView0 != null) {
            textView0.setText(Z0.RestMemberActivity_desc);
        }
        Spanned spanned0 = z.getTemplateMessage(this.a, Z0.RestMember_desc_unlock_guide, new String[]{this.l});
        TextView textView1 = this.g;
        if(textView1 != null) {
            textView1.setContentDescription(spanned0);
        }
        TextView textView2 = this.g;
        if(textView2 != null) {
            textView2.post(new com.kakao.keditor.widget.extention.a(4, this, spanned0));
        }
    }
}

