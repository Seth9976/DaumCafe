package ia;

import android.content.res.Resources;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.P0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.lock.LockScreenActivity;
import net.daum.android.cafe.util.z;

public class g {
    public static final int $stable = 8;
    public final LockScreenActivity a;
    public TextView b;
    public EditText c;
    public EditText d;
    public EditText e;
    public EditText f;
    public TextView g;
    public final String[] h;
    public final String[] i;
    public final Handler j;

    public g(LockScreenActivity lockScreenActivity0, TextWatcher textWatcher0) {
        A.checkNotNullParameter(lockScreenActivity0, "activity");
        super();
        this.a = lockScreenActivity0;
        this.h = new String[4];
        this.i = new String[4];
        this.j = new Handler();
        Resources resources0 = lockScreenActivity0.getResources();
        String[] arr_s = resources0.getStringArray(P0.RestMember_desc_inputbox);
        A.checkNotNullExpressionValue(arr_s, "getStringArray(...)");
        this.h = arr_s;
        String[] arr_s1 = resources0.getStringArray(P0.RestMember_desc_filled_input);
        A.checkNotNullExpressionValue(arr_s1, "getStringArray(...)");
        this.i = arr_s1;
        this.e();
        EditText editText0 = this.c;
        if(editText0 != null) {
            editText0.setTransformationMethod(new f(this));
        }
        EditText editText1 = this.d;
        if(editText1 != null) {
            editText1.setTransformationMethod(new f(this));
        }
        EditText editText2 = this.e;
        if(editText2 != null) {
            editText2.setTransformationMethod(new f(this));
        }
        EditText editText3 = this.f;
        if(editText3 != null) {
            editText3.setTransformationMethod(new f(this));
        }
        EditText editText4 = this.c;
        if(editText4 != null) {
            editText4.requestFocus();
        }
        EditText editText5 = this.f;
        if(editText5 != null) {
            editText5.addTextChangedListener(textWatcher0);
        }
    }

    public final void a(String s) {
        String s3;
        String s2;
        A.checkNotNullParameter(s, "key");
        EditText editText0 = this.c;
        String s1 = null;
        if(editText0 == null) {
            s2 = null;
        }
        else {
            Editable editable0 = editText0.getText();
            s2 = editable0 == null ? null : editable0.toString();
        }
        EditText editText1 = this.d;
        if(editText1 == null) {
            s3 = null;
        }
        else {
            Editable editable1 = editText1.getText();
            s3 = editable1 == null ? null : editable1.toString();
        }
        EditText editText2 = this.e;
        if(editText2 != null) {
            Editable editable2 = editText2.getText();
            if(editable2 != null) {
                s1 = editable2.toString();
            }
        }
        if(z.isNotEmpty(s2)) {
            if(z.isNotEmpty(s3)) {
                if(z.isNotEmpty(s1)) {
                    this.f(this.f, s, true);
                    return;
                }
                this.f(this.e, s, true);
                return;
            }
            this.f(this.d, s, true);
            return;
        }
        this.f(this.c, s, true);
    }

    public final void b() {
        this.f(this.c, "", false);
        this.f(this.d, "", false);
        this.f(this.e, "", false);
        this.f(this.f, "", false);
    }

    public final void c() {
        String s2;
        String s1;
        String s;
        EditText editText0 = this.c;
        CharSequence charSequence0 = null;
        if(editText0 == null) {
            s = null;
        }
        else {
            Editable editable0 = editText0.getText();
            s = editable0 == null ? null : editable0.toString();
        }
        EditText editText1 = this.d;
        if(editText1 == null) {
            s1 = null;
        }
        else {
            Editable editable1 = editText1.getText();
            s1 = editable1 == null ? null : editable1.toString();
        }
        EditText editText2 = this.e;
        if(editText2 == null) {
            s2 = null;
        }
        else {
            Editable editable2 = editText2.getText();
            s2 = editable2 == null ? null : editable2.toString();
        }
        EditText editText3 = this.f;
        if(editText3 != null) {
            Editable editable3 = editText3.getText();
            if(editable3 != null) {
                charSequence0 = editable3.toString();
            }
        }
        if(z.isNotEmpty(charSequence0)) {
            this.f(this.f, "", false);
            return;
        }
        if(z.isNotEmpty(s2)) {
            this.f(this.e, "", false);
            return;
        }
        if(z.isNotEmpty(s1)) {
            this.f(this.d, "", false);
            return;
        }
        if(z.isNotEmpty(s)) {
            this.f(this.c, "", false);
        }
    }

    public final String d() {
        String s3;
        String s2;
        String s1;
        EditText editText0 = this.c;
        String s = "";
        if(editText0 == null) {
            s1 = "";
        }
        else {
            Editable editable0 = editText0.getText();
            if(editable0 == null) {
                s1 = "";
            }
            else {
                s1 = editable0.toString();
                if(s1 == null) {
                    s1 = "";
                }
            }
        }
        EditText editText1 = this.d;
        if(editText1 == null) {
            s2 = "";
        }
        else {
            Editable editable1 = editText1.getText();
            if(editable1 == null) {
                s2 = "";
            }
            else {
                s2 = editable1.toString();
                if(s2 == null) {
                    s2 = "";
                }
            }
        }
        EditText editText2 = this.e;
        if(editText2 == null) {
            s3 = "";
        }
        else {
            Editable editable2 = editText2.getText();
            if(editable2 == null) {
                s3 = "";
            }
            else {
                s3 = editable2.toString();
                if(s3 == null) {
                    s3 = "";
                }
            }
        }
        EditText editText3 = this.f;
        if(editText3 != null) {
            Editable editable3 = editText3.getText();
            if(editable3 != null) {
                String s4 = editable3.toString();
                if(s4 != null) {
                    s = s4;
                }
            }
        }
        return s1 + s2 + s3 + s;
    }

    public void e() {
        View view0 = this.a.findViewById(T0.activity_lock_screen_text_title);
        A.checkNotNull(view0, "null cannot be cast to non-null type android.widget.TextView");
        this.b = (TextView)view0;
        View view1 = this.a.findViewById(T0.activity_lock_screen_text_desc);
        A.checkNotNull(view1, "null cannot be cast to non-null type android.widget.TextView");
        this.g = (TextView)view1;
        View view2 = this.a.findViewById(T0.activity_lock_screen_edit_pw_first);
        A.checkNotNull(view2, "null cannot be cast to non-null type android.widget.EditText");
        this.c = (EditText)view2;
        View view3 = this.a.findViewById(T0.activity_lock_screen_edit_pw_second);
        A.checkNotNull(view3, "null cannot be cast to non-null type android.widget.EditText");
        this.d = (EditText)view3;
        View view4 = this.a.findViewById(T0.activity_lock_screen_edit_pw_three);
        A.checkNotNull(view4, "null cannot be cast to non-null type android.widget.EditText");
        this.e = (EditText)view4;
        View view5 = this.a.findViewById(T0.activity_lock_screen_edit_pw_fourth);
        A.checkNotNull(view5, "null cannot be cast to non-null type android.widget.EditText");
        this.f = (EditText)view5;
        this.b();
    }

    public final void f(EditText editText0, String s, boolean z) {
        String s1;
        int v;
        if(editText0 == null) {
            return;
        }
        if(A.areEqual(editText0, this.c)) {
            v = 0;
            s1 = z ? this.i[v] : this.h[v];
            editText0.setText(s);
            editText0.setContentDescription(s1);
            return;
        }
        else if(A.areEqual(editText0, this.d)) {
            v = 1;
            s1 = z ? this.i[v] : this.h[v];
            editText0.setText(s);
            editText0.setContentDescription(s1);
            return;
        }
        else if(A.areEqual(editText0, this.e)) {
            v = 2;
            s1 = z ? this.i[v] : this.h[v];
            editText0.setText(s);
            editText0.setContentDescription(s1);
            return;
        }
        else if(A.areEqual(editText0, this.f)) {
            v = 3;
            s1 = z ? this.i[v] : this.h[v];
        }
        else {
            s1 = "";
        }
        editText0.setText(s);
        editText0.setContentDescription(s1);
    }
}

